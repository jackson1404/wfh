/***************************************************************
 * Author       :	 
 * Created Date :	
 * Version      : 	
 * History  :	
 * *************************************************************/
package com.dat.api.event.service;

import com.dat.api.event.model.StaffEntity;
import com.dat.api.event.repository.EcsStaffRepository;
import common.Constants;
import common.ServiceLog;
import dto.ApiData;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.autoconfigure.condition.ConditionalOnBean;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * EcsStaffService Class.
 * <p>
 * </p>
 *
 * @author Myo Myint Aung, Win Min Thant
 */
@Service
@RequiredArgsConstructor
@ConditionalOnBean(name = "ecsDataSource")
public class EcsStaffService {

    private final EcsStaffRepository ecsStaffRepository;

    @Transactional
    @ServiceLog(serviceName = Constants.ECS_STAFF_SERVICE)
    public void saveOrGetStaff(Set<StaffEntity> mapStaffEntities){

        List<StaffEntity> staffEntities = ecsStaffRepository.findAll();
        Map<String, StaffEntity> staffEntityMap = staffEntities.stream()
                .collect(Collectors.toMap(StaffEntity::getStaffNo, Function.identity()));

        List<StaffEntity> toSaveStaffList = mapStaffEntities.stream()
                .map(staff -> {
                    StaffEntity existingStaff = staffEntityMap.get(staff.getStaffNo());
                    if (existingStaff != null ){
                        return StaffEntity
                                .builder()
                                .staffId(existingStaff.getStaffId())
                                .name(staff.getName())
                                .staffNo(staff.getStaffNo())
                                .doorLogId(staff.getDoorLogId())
                                .email(staff.getEmail())
                                .mobile(staff.getMobile())
                                .dob(existingStaff.getDob())
                                .createdBy(existingStaff.getCreatedBy())
                                .createdAt(LocalDateTime.now())
                                .adminFlag(existingStaff.getAdminFlag())
                                .delFlag(existingStaff.isDelFlag())
                                .build();
                    } else {
                        staff.setDelFlag(false);
                        staff.setCreatedBy("API");
                        staff.setCreatedAt(LocalDateTime.now());
                        staff.setAdminFlag(false);
                        return staff;
                    }
                }).toList();

        ecsStaffRepository.saveAll(toSaveStaffList);
        ecsStaffRepository.flush();

    }

    public void handleExistingStaffNo(List<ApiData> apiDataList) {

        Set<String> incomingStaffNos = apiDataList.stream()
                .map(ApiData::getStaffNo)
                .collect(Collectors.toSet());

        List<StaffEntity> existingStaffs = ecsStaffRepository.findAll();
        for (StaffEntity staff : existingStaffs) {
            if (!incomingStaffNos.contains(staff.getStaffNo())) {
                staff.setDelFlag(true);
                ecsStaffRepository.save(staff);
            }
        }

    }


}
