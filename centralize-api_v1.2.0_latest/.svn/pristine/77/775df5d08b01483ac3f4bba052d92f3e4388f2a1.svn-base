/***************************************************************
 * Author       :	 
 * Created Date :	
 * Version      : 	
 * History  :	
 * *************************************************************/
package com.dat.api.csmis.consume;

import com.dat.api.csmis.mapper.CsmisEntityMapper;
import com.dat.api.csmis.model.CsmisStaffEntity;
import com.dat.api.csmis.model.DailyDoorLogEntity;
import com.dat.api.csmis.service.CsmisDoorLogService;
import com.dat.api.csmis.service.CsmisStaffService;
import common.DataConsumer;
import dto.ApiData;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.autoconfigure.condition.ConditionalOnBean;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.interceptor.TransactionAspectSupport;

import java.util.List;
import java.util.concurrent.CompletableFuture;

/**
 * CsmisDataConsume Class.
 * <p>
 * </p>
 *
 * @author Myo Myint Aung, Win Min Thant
 */
@RequiredArgsConstructor
@Slf4j
@Component
@ConditionalOnBean(name = "csmisDataSource")
public class CsmisDataConsume implements DataConsumer {

    private final CsmisEntityMapper mapper;

    private final CsmisStaffService csmisStaffService;

    private final CsmisDoorLogService csmisDoorLogService;

    @Override
    @Async
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public CompletableFuture<Boolean> consume(List<ApiData> apiDataList) {
        try {
            csmisStaffService.saveOrGetStaff(mapper.mapStaffEntities(apiDataList));
            csmisDoorLogService.saveOrGetDailyDoorLog(mapper.mapDailyDoorLogEntities(apiDataList));
            return CompletableFuture.completedFuture(true);
        } catch (Exception e) {
            TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
            return CompletableFuture.completedFuture(false);
        }
    }
}