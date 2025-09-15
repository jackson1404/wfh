/***************************************************************
 * Author       :	 
 * Created Date :	
 * Version      : 	
 * History  :	
 * *************************************************************/
package com.dat.api.log_rotation.service;

import com.dat.api.log_rotation.config.LogRotationProperties;
import com.dat.api.log_rotation.utils.HalfYearFormatter;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

/**
 * LogRotationService Class.
 * <p>
 * </p>
 *
 * @author
 */
@Slf4j
@Service
public class LogRotationService {

    private final LogRotationProperties props;

    public LogRotationService(LogRotationProperties props){
        this.props = props;
    }

    @Scheduled(fixedDelay = 20, timeUnit = TimeUnit.SECONDS, initialDelay = 10)
    public void rotateLogs()  {

        try {
            String period = HalfYearFormatter.getHalfYearRange();
            log.info("Starting log rotation for {} ", period);

            Path projectRoot = Paths.get("").toAbsolutePath();
            Path sourcePath = projectRoot.resolve(props.getSourceDir());
            Path archivePath = projectRoot.resolve(props.getArchiveDir());

            if (!Files.exists(archivePath)){
                Files.createDirectories(archivePath);
            }

            System.out.println("Source path {} " + sourcePath);
            String zipFileName = "logs-" + period + ".zip";
            Path zipPath = archivePath.resolve(zipFileName);

            int counter = 1;
            while (Files.exists(zipPath)){
                zipFileName = "logs-" + period + "_" + counter + ".zip";
                zipPath = archivePath.resolve(zipFileName);
                counter ++;
            }

            List<File> logFiles = Files.list(sourcePath)
                    .map(Path::toFile)
                    .filter(this::isFileInCurrentHalf)
                    .toList();

            if (logFiles.isEmpty()) {
                log.info("No logs found for {}", period);
                return;
            }

            try (ZipOutputStream zos = new ZipOutputStream(new FileOutputStream(zipPath.toFile()))) {
                for (File logFile : logFiles) {
                    log.info("Archiving {}", logFile.getName());
                    zos.putNextEntry(new ZipEntry(logFile.getName()));
                    Files.copy(logFile.toPath(), zos);
                    zos.closeEntry();
                    Files.deleteIfExists(logFile.toPath());
                }
            }

            log.info("Logs archived to {}", zipPath);


        } catch (IOException e){
            log.error("Error in log rotation" , e);
        }
    }

    private boolean isFileInCurrentHalf(File file) {
        String name = file.getName();
        try {
            String[] parts = name.split("-");
            int fileYear = Integer.parseInt(parts[1]);
            int fileMonth = Integer.parseInt(parts[2]);

            int half = (fileMonth - 1) / 6 + 1;
            int currentHalf = (java.time.LocalDate.now().getMonthValue() - 1) / 6 + 1;
            int currentYear = java.time.LocalDate.now().getYear();

            // skip the current day’s log to avoid file lock
            String today = String.format("%02d", java.time.LocalDate.now().getDayOfMonth());
            String fileDay = parts[3].split("\\.")[0]; // "18.0.log" → "18"

            return (fileYear == currentYear) && (half == currentHalf) && !fileDay.equals(today);
        } catch (Exception e) {
            return false;
        }
    }




}
