/***************************************************************
 * Author       :	 
 * Created Date :	
 * Version      : 	
 * History  :	
 * *************************************************************/
package com.dat.api.event.mapper;

import com.dat.api.event.model.StaffEntity;
import dto.ApiData;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * EcsEntityMapper Class.
 * <p>
 * </p>
 *
 * @author Myo Myint Aung, Win Min Thant
 */
@Component
public class EcsEntityMapper {

    public Set<StaffEntity> mapStaffEntities(List<ApiData> apiDataList) {
        return apiDataList.stream()
                .map(data -> {
                    return StaffEntity.builder()
                            .staffNo(data.getStaffNo())
                            .name(data.getName())
                            .email(data.getEmail())
                            .mobile(data.getMobile())
                            .dob(data.getDob())
                            .doorLogId(data.getDoorLogId())
                            .build();
                })
                .collect(Collectors.toSet());

    }
}
