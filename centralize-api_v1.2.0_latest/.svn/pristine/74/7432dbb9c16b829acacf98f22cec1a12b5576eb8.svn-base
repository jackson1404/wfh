/***************************************************************
 * Author       :	 
 * Created Date :	
 * Version      : 	
 * History  :	
 * *************************************************************/
package com.dat.api.csmis.service;


import com.dat.api.csmis.model.CsmisStaffEntity;
import com.dat.api.csmis.repository.CsmisStaffRepository;
import common.Constants;
import common.ServiceLog;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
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
 * EmployeeService Class.
 * <p>
 * </p>
 *
 * @author Myo Myint Aung, Win Min Thant  
 */

@Service
@Slf4j
@RequiredArgsConstructor
@ConditionalOnBean(name = "csmisDataSource")
public class CsmisStaffService {

    private final CsmisStaffRepository staffRepository;

    @Transactional
    @ServiceLog(serviceName = Constants.CSMIS_STAFF_SERVICE)
    public void saveOrGetStaff(Set<CsmisStaffEntity> mapStaffEntities) {

        List<CsmisStaffEntity> staffEntities = staffRepository.findAll();

        Map<String, CsmisStaffEntity> staffEntityMap = staffEntities.stream()
                .collect(Collectors.toMap(CsmisStaffEntity::getStaffId, Function.identity()));

        List<CsmisStaffEntity> toSaveStaffList = mapStaffEntities.stream()
                .map(staff -> {
                    CsmisStaffEntity existingStaff = staffEntityMap.get(staff.getStaffId());
                    if (existingStaff != null){
                        existingStaff.setEmailNoti(existingStaff.getEmailNoti());
                        existingStaff.setRole(existingStaff.getRole());
                        existingStaff.setSuggestionCount(existingStaff.getSuggestionCount());
                        existingStaff.setCreatedDate(existingStaff.getCreatedDate());
                        existingStaff.setCreatedBy(existingStaff.getCreatedBy());
                        existingStaff.setDeletedDate(existingStaff.getDeletedDate());
                        existingStaff.setDeletedBy(existingStaff.getDeletedBy());
                        existingStaff.setModifyDate(existingStaff.getModifyDate());
                        existingStaff.setModifyBy(existingStaff.getModifyBy());
                        existingStaff.setEnabled(existingStaff.getEnabled());
                        existingStaff.setAvoidMeatIds(existingStaff.getAvoidMeatIds());
                        existingStaff.setIsFirstLogin(existingStaff.getIsFirstLogin());
                        existingStaff.setProfileImg(existingStaff.getProfileImg());
                        return existingStaff;
                    } else {
                        staff.setEmailNoti(true);
                        staff.setRole("OPERATOR");
                        staff.setSuggestionCount(0);
                        staff.setCreatedDate(LocalDateTime.now());
                        staff.setCreatedBy("API");
                        staff.setDeletedDate(null);
                        staff.setDeletedBy(null);
                        staff.setModifyDate(LocalDateTime.now());
                        staff.setModifyBy(null);
                        staff.setEnabled(false);
                        staff.setAvoidMeatIds(null);
                        staff.setIsFirstLogin(true);
                        staff.setProfileImg(null);
                        return staff;
                    }
                }).toList();

        staffRepository.saveAll(toSaveStaffList);
        staffRepository.flush();

    }
}