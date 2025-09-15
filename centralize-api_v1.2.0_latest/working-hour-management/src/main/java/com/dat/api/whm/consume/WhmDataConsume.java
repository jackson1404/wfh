/***************************************************************
 * Author       :	 
 * Created Date :	
 * Version      : 	
 * History  :	
 * *************************************************************/
package com.dat.api.whm.consume;

import com.dat.api.whm.service.CommonUserTeamService;
import com.dat.api.whm.service.TeamService;
import com.dat.api.whm.service.UserService;
import common.DataConsumer;
import dto.ApiData;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.autoconfigure.condition.ConditionalOnBean;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.interceptor.TransactionAspectSupport;

import java.util.List;
import java.util.stream.Collectors;
import java.util.concurrent.CompletableFuture;

/**
 * WhmDataConsume Class.
 * <p>
 * </p>
 *
 * @author Myo Myint Aung, Win Min Thant  
 */

@Component
@RequiredArgsConstructor
@ConditionalOnBean(name = "whmDataSource")
public class WhmDataConsume implements DataConsumer {

    private final UserService userService;
    private final TeamService teamService;
    private final CommonUserTeamService commonUserTeamService;

    @Override
    @Async
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public CompletableFuture<Boolean> consume(List<ApiData> apiDataList) {
        try {
            userService.createUsers(apiDataList);
            teamService.createTeams(apiDataList.stream().map(ApiData::getTeamName).collect(Collectors.toSet()));
            commonUserTeamService.createUserTeam(apiDataList);
            return CompletableFuture.completedFuture(true);
        } catch (Exception e) {
            TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
            return CompletableFuture.completedFuture(false);
        }
    }


}
