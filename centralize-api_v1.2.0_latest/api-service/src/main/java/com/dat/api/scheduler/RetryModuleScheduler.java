package com.dat.api.scheduler;

import com.dat.api.service.ApiService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

/**
 * RetryModuleScheduler Class.
 * <p>
 * </p>
 *
 * @author Myo Myint Aung, Win Min Thant
 */
@Component
@RequiredArgsConstructor
@Slf4j
public class RetryModuleScheduler {

    private final ApiService apiService;

    private int retryCount = 0;
    private static final int maxRetries = 3;

//    @Scheduled(fixedDelay = 10, timeUnit = TimeUnit.SECONDS)
    public void retryFailedModules() {
        if (retryCount >= maxRetries) {
            log.warn("Max retries reached. Stopping further retries.");
            return;
        }
        boolean hasFailedModules = apiService.reRunFailed();
        if (hasFailedModules) {
            retryCount++;
            log.info("Retry attempt {} failed modules. Attempt #{}", hasFailedModules, retryCount);
        } else {
            retryCount = 0;
        }
    }
}
