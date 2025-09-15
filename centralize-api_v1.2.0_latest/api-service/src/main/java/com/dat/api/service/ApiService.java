/***************************************************************
 * Author       :	 
 * Created Date :	
 * Version      : 	
 * History  :	
 * *************************************************************/
package com.dat.api.service;

import com.dat.api.config.ApiRouteProperties;
import common.Constants;
import common.DataConsumer;
import dto.ApiData;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;

/**
 * ApiFetcherService Class.
 * <p>
 * </p>
 *
 * @author Myo Myint Aung, Win Min Thant  
 */

@Slf4j
@Service
@RequiredArgsConstructor
@ComponentScan(basePackages = "com.dat.api.config")
public class ApiService {

    private final ApiRouteProperties apiRoute;
    private final WebClient webClient;
    private final List<DataConsumer> consumers;
    private final JsonFileService jsonFileService;

    private final List<DataConsumer> failedConsumers = new ArrayList<>();
    private final List<DataConsumer> succeedConsumers = new ArrayList<>();

    public List<ApiData> fetchAndPublishData() {
        log.info("Starting API data fetch at {}", System.currentTimeMillis());
        return webClient.get()
                .uri(apiRoute.getEmployeeInfo())
                .retrieve()
                .bodyToFlux(ApiData.class)
                .doOnError(e -> log.error("Error fetching data from API: {}", e.getMessage()))
                .doOnComplete(() -> log.info("Finished API data fetch"))
                .collectList()
                .block();
    }

    @Scheduled(fixedDelay = 12 * 60 , timeUnit = TimeUnit.MINUTES)
    public void syncAll() {
        List<ApiData> apiDataList = fetchAndPublishData();
        jsonFileService.writeJson(apiDataList);

        List<CompletableFuture<ModuleResult>> futures = consumers.stream()
                .map(consumer -> consumer.consume(apiDataList)
                        .thenApply(success -> new ModuleResult(consumer, success)))
                .toList();
        CompletableFuture.allOf(futures.toArray(new CompletableFuture[0])).join();
        processModuleResult(futures);
    }

    private void processModuleResult(List<CompletableFuture<ModuleResult>> futures) {
        Long startTime = System.currentTimeMillis();
        failedConsumers.clear();

        futures.stream()
                .map(CompletableFuture::join)
                .forEach(result -> {
                    String moduleName = extractSimpleName(result.consumer());
                    if (result.success()) {
                        succeedConsumers.add(result.consumer());
                        log.info("SUCCESS MODULE: [{}]", moduleName);
                    } else {
                        failedConsumers.add(result.consumer());
                        log.error("FAILED MODULE: {}", moduleName);
                    }
                });

//        failedConsumers.addAll(futures.stream()
//                                       .map(CompletableFuture::join)
//                                       .filter(result -> !result.success())
//                                       .map(ModuleResult::consumer)
//                                       .toList());
//        succeedConsumers.clear();
//        succeedConsumers.addAll(futures.stream()
//                                        .map(CompletableFuture::join)
//                                        .filter(ModuleResult::success)
//                                        .map(ModuleResult::consumer)
//                                        .toList());
//        if (!succeedConsumers.isEmpty()){
//            succeedConsumers.forEach(consumer -> {
//                String moduleName = extractSimpleName(consumer);
//                log.info("SUCCESS MODULE: [{}]", moduleName);
//            });
//        }
//
//        if (!failedConsumers.isEmpty()) {
//            failedConsumers.forEach(consumers -> {
//                String moduleName = extractSimpleName(consumers);
//                log.error("FAILED MODULE: {}", moduleName);
//            });
//        } else {
//            log.info("ALL MODULES SUCCESS");
//        }


        Long endTime = System.currentTimeMillis();
        log.info("Duration : {}", (endTime - startTime));
    }

    public boolean reRunFailed() {
        if (failedConsumers.isEmpty()) {
            log.info("No failed consumers to retry.");
            return false;
        }
        List<ApiData> apiDataList = jsonFileService.readJson();
        List<DataConsumer> stillFailed = new ArrayList<>();

        for (DataConsumer consumer : failedConsumers) {
            try {
                boolean result = consumer.consume(apiDataList).get();
                if (result) {
                    log.info("Retry triggered for {}", consumer.getClass().getSimpleName());
                } else {
                    log.warn("Retry failed (false) for {}", consumer.getClass().getSimpleName());
                    stillFailed.add(consumer);
                }
            } catch (Exception e) {
                log.error("Retry failed (exception) for {}: {}", consumer.getClass().getSimpleName(), e.getMessage());
                stillFailed.add(consumer);
            }
        }

        failedConsumers.clear();
        failedConsumers.addAll(stillFailed);
        return !failedConsumers.isEmpty();
    }

    public record ModuleResult(DataConsumer consumer, boolean success) {
    }

    private String extractSimpleName(DataConsumer consumer) {
        String fullClassName = consumer.getClass().getSimpleName();
        if (fullClassName.contains("$$")) {
            fullClassName = fullClassName.substring(0, fullClassName.indexOf("$$"));
        }

        if (fullClassName.toLowerCase().contains(Constants.WHM_SERVICE_SHORT_NAME)) return Constants.WHM_MODULE;
        if (fullClassName.toLowerCase().contains(Constants.WFH_SERVICE_SHORT_NAME)) return Constants.WFH_MODULE;
        if (fullClassName.toLowerCase().contains(Constants.CSMIS_SERVICE_SHORT_NAME)) return Constants.CSMIS_MODULE;
        if (fullClassName.toLowerCase().contains(Constants.ECS_SERVICE_SHORT_NAME)) return Constants.ECS_MODULE;

        return fullClassName;
    }
}


