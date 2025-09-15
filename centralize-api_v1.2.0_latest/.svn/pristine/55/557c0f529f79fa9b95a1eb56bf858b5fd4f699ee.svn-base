/***************************************************************
 * Author       :	 
 * Created Date :	
 * Version      : 	
 * History  :	
 * *************************************************************/
package com.dat.api.csmis.mapper;

import com.dat.api.csmis.model.DailyDoorLogEntity;
import com.dat.api.csmis.model.CsmisStaffEntity;
import dto.ApiData;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * WfhEntityMapper Class.
 * <p>
 * </p>
 *
 * @author Myo Myint Aung, Win Min Thant
 */

@Component
public class CsmisEntityMapper {

    public Set<CsmisStaffEntity> mapStaffEntities(List<ApiData> apiDataList) {
        return apiDataList.stream()
                .map(apiData -> CsmisStaffEntity.builder()
                        .doorLogNo(apiData.getDoorLogId())
                        .staffId(apiData.getStaffNo())
                        .division(apiData.getDivName())
                        .name(apiData.getName())
                        .dept(apiData.getDeptName())
                        .team(apiData.getTeamName())
                        .email(apiData.getEmail())
                        .password(apiData.getPassword())
                        .build()).collect(Collectors.toSet());
    }

    public Set<DailyDoorLogEntity> mapDailyDoorLogEntities(List<ApiData> apiDataList){
        return apiDataList.stream()
                .map(apiData -> DailyDoorLogEntity.builder()
                        .doorLogNo(Integer.valueOf(apiData.getDoorLogId()))
                        .staffId(apiData.getStaffNo())
                        .name(apiData.getName())
                        .division(apiData.getDivName())
                        .department(apiData.getDeptName())
                        .team(apiData.getTeamName())
                        .build()).collect(Collectors.toSet());
    }

}
