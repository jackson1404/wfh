/***************************************************************
 * Author       :	 
 * Created Date :	
 * Version      : 	
 * History  :	
 * *************************************************************/
package com.dat.api.wfh.consume;

import com.dat.api.wfh.mapper.WfhEntityMapper;
import com.dat.api.wfh.model.*;
import com.dat.api.wfh.repository.*;
import com.dat.api.wfh.service.*;
import common.Constants;
import common.DataConsumer;
import dto.ApiData;
import exception.UserTypeNotFoundException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.autoconfigure.condition.ConditionalOnBean;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.interceptor.TransactionAspectSupport;

import java.util.*;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Collectors;

/**
 * WfhDataConsume Class.
 * <p>
 * </p>
 *
 * @author Myo Myint Aung, Win Min Thant  
 */

@RequiredArgsConstructor
@Slf4j
@Component
@ConditionalOnBean(name = "wfhDataSource")
public class WfhDataConsume implements DataConsumer {

    private final WfhStaffService wfhStaffService;

    private final WfhTeamService wfhTeamService;

    private final WfhDepartmentService wfhDepartmentService;

    private final WfhDivisionService wfhDivisionService;

    private final StaffRepository staffRepository;

    private final PositionRepository positionRepository;

    private final TeamRepository teamRepository;

    private final DepartmentRepository departmentRepository;

    private final DivisionRepository divisionRepository;

    private final UserAssignRepository userAssignRepository;

    private final WfhPositionService wfhPositionService;

    private final WfhUserAssignService wfhUserAssignService;

    private final WfhEntityMapper mapper;

    @Async
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public CompletableFuture<Boolean> consume(List<ApiData> apiDataList) {
        try {
            handleExistingStaffInfos(apiDataList);
            savedStaffInfo(apiDataList);
            return CompletableFuture.completedFuture(true);
        } catch (Exception e) {
            TransactionAspectSupport.currentTransactionStatus().setRollbackOnly();
            return CompletableFuture.completedFuture(false);
        }
    }

    private void handleExistingStaffInfos(List<ApiData> apiDataList) {
        handleExistingStaffNo(apiDataList);
        handleDeleteDepartment(apiDataList);
        handleDeletePosition(apiDataList);
        handleDeleteDivision(apiDataList);
        handleDeleteTeam(apiDataList);
    }

    private void savedStaffInfo(List<ApiData> apiDataList) {

        Map<String, StaffEntity> savedStaffMap = wfhStaffService.saveOrGetStaff(mapper.mapStaffEntities(apiDataList));

        Map<String, DivisionEntity> savedDivisionMap = wfhDivisionService.saveOrGetDivision(mapper.mapDivisionEntities(apiDataList));

        Map<String, DepartmentEntity> savedDepartmentMap = wfhDepartmentService.saveOrGetDepartment(mapper.mapDepartmentEntities(apiDataList, savedDivisionMap), savedDivisionMap);

        Map<String, TeamEntity> savedTeamEntity = wfhTeamService.saveOrGetTeam(mapper.mapTeamEntities(apiDataList, savedDepartmentMap), savedDepartmentMap);

        Map<String, PositionEntity> savedPositionMap = wfhPositionService.saveOrGetPosition(mapper.mapPositionEntities(apiDataList));

        wfhUserAssignService.saveOrUpdateAssignBatch(savedStaffMap, savedTeamEntity, savedPositionMap, apiDataList);

    }

    private void handleExistingStaffNo(List<ApiData> apiDataList) {

        Set<String> incomingStaffNos = apiDataList.stream()
                .map(ApiData::getStaffNo)
                .collect(Collectors.toSet());

        List<StaffEntity> existingStaffs = staffRepository.findAll();
        for (StaffEntity staff : existingStaffs) {
            if (!incomingStaffNos.contains(staff.getStaffNo())) {

                userAssignRepository.deleteByStaffId(staff.getStaffId());
                staff.setDelFlag(true);
                staffRepository.save(staff);
            }
        }

    }

    private void handleDeletePosition(List<ApiData> apiDataList) {

        Set<String> inComingPositionNames = apiDataList.stream()
                .map(ApiData::getPosition)
                .collect(Collectors.toSet());

        List<PositionEntity> existingPositions = positionRepository.findAll();
        for (PositionEntity position : existingPositions) {
            if (!inComingPositionNames.contains(position.getPositionName())) {
                position.setDelFlag(true);
                positionRepository.save(position);
            }
        }

    }

    private void handleDeleteDivision(List<ApiData> apiDataList) {

        Set<String> incomingDivisionList = apiDataList.stream()
                .map(ApiData::getDivName)
                .collect(Collectors.toSet());

        List<DivisionEntity> existingDivisions = divisionRepository.findAll();
        for (DivisionEntity division : existingDivisions) {
            if (!incomingDivisionList.contains(division.getDivName())) {
                division.setDelFlag(true);
                divisionRepository.save(division);
            }
        }

    }

    private void handleDeleteTeam(List<ApiData> apiDataList) {

        Set<String> incomingTeamList = apiDataList.stream()
                .map(ApiData::getTeamName)
                .collect(Collectors.toSet());

        List<TeamEntity> existingTeams = teamRepository.findAll();
        for (TeamEntity team : existingTeams) {
            if (!incomingTeamList.contains(team.getTeamName())) {
                team.setDelFlag(true);
                teamRepository.save(team);
            }
        }

    }

    private void handleDeleteDepartment(List<ApiData> apiDataList) {
        Set<String> incomingDepartmentList = apiDataList.stream()
                .map(ApiData::getDeptName)
                .collect(Collectors.toSet());

        List<DepartmentEntity> existingDepartment = departmentRepository.findAll();
        for (DepartmentEntity department : existingDepartment) {
            if (!incomingDepartmentList.contains(department.getDeptName())) {
                department.setDelFlag(true);
                departmentRepository.save(department);
            }
        }

    }

}