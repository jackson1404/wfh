/***************************************************************
 * Author       :	 
 * Created Date :	
 * Version      : 	
 * History  :	
 * *************************************************************/
package com.dat.api.wfh.mapper;

import com.dat.api.wfh.model.*;
import dto.ApiData;
import org.apache.kafka.shaded.com.google.protobuf.Api;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;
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
public class WfhEntityMapper {

    public Set<PositionEntity> mapPositionEntities(List<ApiData> apiDataList){
        return apiDataList.stream()
                .map(position ->
                             PositionEntity.builder()
                                     .positionName(position.getPosition())
                                     .build()).collect(Collectors.toSet());
    }

    public Set<TeamEntity> mapTeamEntities(List<ApiData> apiDataList, Map<String, DepartmentEntity> savedDepartmentMap) {
        return apiDataList.stream()
                .map(team -> {
                        DepartmentEntity departmentEntity = savedDepartmentMap.get(team.getDeptName());
                         return TeamEntity.builder()
                                 .teamName(team.getTeamName())
                                 .department(departmentEntity)
                                 .build();
                     }).collect(Collectors.toSet());

    }

    public Set<DepartmentEntity> mapDepartmentEntities(List<ApiData> apiDataList, Map<String, DivisionEntity> savedDivisionMap) {
        return apiDataList.stream()
                .map(department -> {
                    DivisionEntity divisionEntity = savedDivisionMap.get(department.getDivName());
                    return DepartmentEntity.builder()
                            .deptName(department.getDeptName())
                            .division(divisionEntity)
                            .build();
                }).collect(Collectors.toSet());

    }

    public Set<DivisionEntity> mapDivisionEntities(List<ApiData> apiDataList) {
        return apiDataList.stream()
                .map(division ->
                             DivisionEntity.builder()
                                     .divName(division.getDivName())
                                     .build()).collect(Collectors.toSet());
    }

    public Set<StaffEntity> mapStaffEntities(List<ApiData> apiDataList) {
         return apiDataList.stream()
                 .map(data ->
                     StaffEntity.builder()
                             .staffNo(data.getStaffNo())
                             .name(data.getName())
                             .email(data.getEmail())
                             .mobile(data.getMobile())
                             .doorLogId(data.getDoorLogId())
                             .build()).collect(Collectors.toSet());

    }

}
