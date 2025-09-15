/***************************************************************
 * Author       :	 
 * Created Date :	
 * Version      : 	
 * History  :	
 * *************************************************************/
package com.dat.api.wfh.service;


import com.dat.api.wfh.model.StaffEntity;
import com.dat.api.wfh.repository.StaffRepository;
import common.Constants;
import common.ServiceLog;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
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
 * WfhStaffService Class.
 * <p>
 * </p>
 *
 * @author Myo Myint Aung, Win Min Thant  
 */

@Service
@Slf4j
@RequiredArgsConstructor
@ConditionalOnBean(name = "wfhDataSource")
public class WfhStaffService {

    private final StaffRepository staffRepository;

    @ServiceLog(serviceName = Constants.WFH_STAFF_SERVICE)
    @Transactional
    public Map<String, StaffEntity> saveOrGetStaff(Set<StaffEntity> mapStaffEntities) {

        List<StaffEntity> staffEntities = staffRepository.findAllByDelFlagFalse();
        Map<String, StaffEntity> staffMap = staffEntities.stream()
                .collect(Collectors.toMap(StaffEntity::getStaffNo, Function.identity()));

        List<StaffEntity> savedStaffList = mapStaffEntities.stream()
                .map(staffEntity -> {
                    StaffEntity existingStaff = staffMap.get(staffEntity.getStaffNo());
                    if (existingStaff != null) {
                        return StaffEntity
                                .builder()
                                .staffId(existingStaff.getStaffId())
                                .name(staffEntity.getName())
                                .staffNo(staffEntity.getStaffNo())
                                .doorLogId(staffEntity.getDoorLogId())
                                .email(staffEntity.getEmail())
                                .mobile(staffEntity.getMobile())
                                .password(existingStaff.getPassword())
                                .createdBy(existingStaff.getCreatedBy())
                                .createdAt(LocalDateTime.now())
                                .initChangePassword(existingStaff.isInitChangePassword())
                                .adminFlag(existingStaff.getAdminFlag())
                                .delFlag(existingStaff.isDelFlag())
                                .build();
                    } else {
                        staffEntity.setDelFlag(false);
                        staffEntity.setCreatedBy("API");
                        staffEntity.setCreatedAt(LocalDateTime.now());
                        staffEntity.setPassword("$2a$10$Z1AVBnwbbf2Yo3OhdW5vSOrdUAb/Aaauf.WQWRsCILOxXkZNc8Ksi");
                        staffEntity.setInitChangePassword(true);
                        staffEntity.setAdminFlag(false);
                        return staffEntity;
                    }
                }).toList();

        List<StaffEntity> savedStaff = staffRepository.saveAll(savedStaffList);
        staffRepository.flush();

        return savedStaff.stream()
                .collect(Collectors.toMap(StaffEntity::getStaffNo, Function.identity()));



//        return staffRepository.findByStaffNoAndDelFlagFalse(mapStaffEntities.getStaffNo())
//                .map(existing -> {
//                    var staff =StaffEntity
//                            .builder()
//                            .staffId(existing.getStaffId())
//                            .name(mapStaffEntities.getName())
//                            .staffNo(mapStaffEntities.getStaffNo())
//                            .doorLogId(mapStaffEntities.getDoorLogId())
//                            .email(mapStaffEntities.getEmail())
//                            .mobile(mapStaffEntities.getMobile())
//                            .password(existing.getPassword())
//                            .createdBy(existing.getCreatedBy())
//                            .createdAt(LocalDateTime.now())
//                            .initChangePassword(existing.isInitChangePassword())
//                            .adminFlag(existing.getAdminFlag())
//                            .delFlag(existing.isDelFlag())
//                            .build();
//                    return staffRepository.save(staff);
//                })
//                .orElseGet(() -> {
//                    mapStaffEntities.setDelFlag(false);
//                    mapStaffEntities.setCreatedBy("API");
//                    mapStaffEntities.setCreatedAt(LocalDateTime.now());
//                    mapStaffEntities.setPassword("$2a$10$Z1AVBnwbbf2Yo3OhdW5vSOrdUAb/Aaauf.WQWRsCILOxXkZNc8Ksi");
//                    mapStaffEntities.setInitChangePassword(true);
//                    mapStaffEntities.setAdminFlag(false);
//                    return staffRepository.save(mapStaffEntities);
//                });
    }


//    @Transactional
//    public StaffEntity saveOrGetStaff(StaffEntity mapStaffEntity) {
//
//        return staffRepository.findByStaffNoAndDelFlagFalse(mapStaffEntity.getStaffNo())
//                .map(existing -> {
//                    var staff =StaffEntity
//                            .builder()
//                            .staffId(existing.getStaffId())
//                            .name(mapStaffEntity.getName())
//                            .staffNo(mapStaffEntity.getStaffNo())
//                            .doorLogId(mapStaffEntity.getDoorLogId())
//                            .email(mapStaffEntity.getEmail())
//                            .mobile(mapStaffEntity.getMobile())
//                            .password(existing.getPassword())
//                            .createdBy(existing.getCreatedBy())
//                            .createdAt(LocalDateTime.now())
//                            .initChangePassword(existing.isInitChangePassword())
//                            .adminFlag(existing.getAdminFlag())
//                            .delFlag(existing.isDelFlag())
//                            .build();
//                    return staffRepository.save(staff);
//                })
//                .orElseGet(() -> {
//                    mapStaffEntity.setDelFlag(false);
//                    mapStaffEntity.setCreatedBy("API");
//                    mapStaffEntity.setCreatedAt(LocalDateTime.now());
//                    mapStaffEntity.setPassword("$2a$10$Z1AVBnwbbf2Yo3OhdW5vSOrdUAb/Aaauf.WQWRsCILOxXkZNc8Ksi");
//                    mapStaffEntity.setInitChangePassword(true);
//                    mapStaffEntity.setAdminFlag(false);
//                    return staffRepository.save(mapStaffEntity);
//                });
//    }
}