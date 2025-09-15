/***************************************************************
 * Author       :	 
 * Created Date :	
 * Version      : 	
 * History  :	
 * *************************************************************/
package com.dat.api.event.consume;

import com.dat.api.event.mapper.EcsEntityMapper;
import com.dat.api.event.service.EcsStaffService;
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
 * EcsDataConsume Class.
 * <p>
 * </p>
 *
 * @author Myo Myint Aung, Win Min Thant
 */
@Slf4j
@RequiredArgsConstructor
@Component
@ConditionalOnBean(name = "ecsDataSource")
public class EcsDataConsume implements DataConsumer {

    private final EcsStaffService ecsStaffService;

    private final EcsEntityMapper mapper;

    @Async
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public CompletableFuture<Boolean> consume(List<ApiData> apiDataList) {
        try{
            savedStaffInfos(apiDataList);
            return CompletableFuture.completedFuture(true);
        } catch (Exception e){
            TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();;
            return CompletableFuture.completedFuture(false);

        }
    }

    public void savedStaffInfos(List<ApiData> apiDataList){

        ecsStaffService.handleExistingStaffNo(apiDataList);
        ecsStaffService.saveOrGetStaff(mapper.mapStaffEntities(apiDataList));

    }


}
