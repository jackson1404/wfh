package com.dat.api.service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import dto.ApiData;
import exception.JsonFileException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.io.*;
import java.util.List;
/**
 * JsonFileService Class.
 * <p>
 * </p>
 *
 * @author Myo Myint Aung, Win Min Thant
 */
@Slf4j
@Service
public class JsonFileService {

    @Value("${file.fileName}")
    private String fileName;

    private final ObjectMapper objectMapper;

    public JsonFileService(){
        this.objectMapper = new ObjectMapper();
        this.objectMapper.registerModule(new JavaTimeModule());
    }

    public void writeJson(List<ApiData> apiDataList) {
        File file = new File(fileName);
        try {
            File parentFile = file.getParentFile();
            if (parentFile != null && !parentFile.exists()){
                boolean createdParentFile = parentFile.mkdir();
                if (createdParentFile){
                    log.info("Created missing directories: {}", parentFile.getAbsolutePath());
                }
            }

            if (!file.exists()){
                boolean createdFile = file.createNewFile();
                if (createdFile){
                    log.info("Created new JSON file: {}", file.getAbsolutePath());
                }
            }

            objectMapper.writerWithDefaultPrettyPrinter().writeValue(file, apiDataList);
            log.info("Write Data Into JSON File Successfully.");
        } catch (IOException e) {
            throw new JsonFileException("Failed to write data to JSON " + e.getMessage());
        }
    }

    public List<ApiData> readJson() {
        File file = new File(fileName);
        if (!file.exists()) {
            throw new JsonFileException("File is not found. " + fileName);
        }
        try {
            var data = objectMapper.readValue(file, new TypeReference<List<ApiData>>() {});
            log.info("Read Data From JSON File Successfully.");
            return  data;
        } catch (IOException e) {
            throw new JsonFileException("Failed to read data from JSON " + e.getMessage());
        }
    }
}
