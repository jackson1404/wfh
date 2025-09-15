/***************************************************************
 * Author       :	 
 * Created Date :	
 * Version      : 	
 * History  :	
 * *************************************************************/
package com.dat.api.aop;

import com.dat.api.config.ServiceLoggerProperties;
import common.ServiceLog;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
/**
 * CommonLoggingAspect Class.
 * <p>
 * </p>
 *
 * @author Myo Myint Aung, Win Min Thant
 */
@Aspect
@Slf4j
@Component
@RequiredArgsConstructor
public class CommonLoggingAspect {

    private final ServiceLoggerProperties serviceLoggerConfig;

    @Around("@annotation(serviceLog)")
    public Object logWithCustomServiceName(ProceedingJoinPoint joinPoint, ServiceLog serviceLog) throws Throwable {
        String serviceName = serviceLog.serviceName();
        Logger logger = getLoggerForService(serviceName);
        String method = joinPoint.getSignature().getName();

        String paddedServiceName = String.format("%-20s", serviceName);
        String actionStart = String.format("%-8s", "START");
        String actionSuccess = String.format("%-8s", "SUCCESS");
        String actionFailed = String.format("%-8s", "FAILED");

        logger.info("[{}] - {} {}", paddedServiceName, actionStart, method);
        try {
            Object result = joinPoint.proceed();
            logger.info("[{}] - {} {}", paddedServiceName, actionSuccess, method);
            return result;
        } catch (Throwable ex) {
            logger.error("[{}] - {} {} - {}", paddedServiceName, actionFailed, method, ex.getMessage());
            throw ex;
        }
    }

    private Logger getLoggerForService(String serviceName){
        return serviceLoggerConfig.getServiceLoggers().entrySet().stream()
                .filter(entry -> serviceName.toLowerCase().contains(entry.getKey().toLowerCase()))
                .map(entry -> LoggerFactory.getLogger(entry.getValue()))
                .findFirst()
                .orElse(LoggerFactory.getLogger(Logger.ROOT_LOGGER_NAME));
    }
}