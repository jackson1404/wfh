/***************************************************************
 * Author       :	 
 * Created Date :	
 * Version      : 	
 * History  :	
 * *************************************************************/
package com.dat.api.wfh.service;

import com.dat.api.wfh.model.*;
import com.dat.api.wfh.model.embeddable.UserAssignKey;
import com.dat.api.wfh.repository.UserAssignRepository;
import com.dat.api.wfh.repository.UserTypeRepository;
import common.Constants;
import common.ServiceLog;
import dto.ApiData;
import exception.UserTypeNotFoundException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.autoconfigure.condition.ConditionalOnBean;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * WfhUserAssignService Class.
 * <p>
 * </p>
 *
 * @author Myo Myint Aung, Win Min Thant
 */
@Service
@RequiredArgsConstructor
@Slf4j
@ConditionalOnBean(name = "wfhDataSource")
public class WfhUserAssignService {

    private final UserAssignRepository userAssignRepository;

    private final UserTypeRepository userTypeRepository;

    @ServiceLog(serviceName = Constants.WFH_USER_ASSIGN_SERVICE)
    @Transactional
    public void saveOrUpdateAssignBatch(Map<String, StaffEntity> staff,
                                        Map<String, TeamEntity> team,
                                        Map<String, PositionEntity> position,
                                        List<ApiData> apiDataList) {

        UserTypeEntity userType = userTypeRepository.findByUserType(Constants.APPLICANT)
                .orElseThrow(() -> new UserTypeNotFoundException("APPLICANT User Type not found"));

        for (ApiData apiData : apiDataList){
            StaffEntity savedStaff = staff.get(apiData.getStaffNo());
            TeamEntity savedTeam = team.get(apiData.getTeamName());
            PositionEntity savedPosition = position.get(apiData.getPosition());

            saveOrUpdateUserAssign(savedStaff, savedTeam, userType, savedPosition);

        }
    }

    private void saveOrUpdateUserAssign(StaffEntity savedStaff, TeamEntity savedTeam,  UserTypeEntity userType, PositionEntity savedPosition) {

        Optional<UserAssignEntity> existingOpt = userAssignRepository.findByIdStaffIdAndBelongTeamFlagFalse(savedStaff.getStaffId());

        if (existingOpt.isPresent()) {
            updateExistingAssignment(existingOpt.get(), savedStaff, savedTeam, userType, savedPosition);
        } else {
            createNewAssignment(savedStaff, savedTeam, userType, savedPosition);
        }
    }

    private void updateExistingAssignment(UserAssignEntity existing,
                                          StaffEntity staff,
                                          TeamEntity team,
                                          UserTypeEntity userType,
                                          PositionEntity position) {

        boolean teamChanged = !existing.getTeam().getId().equals(team.getId());
        boolean positionChanged = !existing.getPosition().getId().equals(position.getId());

        if (teamChanged || positionChanged) {
            userAssignRepository.delete(existing);  // Remove old entity (since we can't modify primary key)
            createNewAssignment(staff, team, userType, position);
        }
    }

    private void createNewAssignment(StaffEntity staff,
                                     TeamEntity team,
                                     UserTypeEntity userType,
                                     PositionEntity position) {
        UserAssignEntity newAssignment = new UserAssignEntity(
                new UserAssignKey(staff.getStaffId(), team.getId(), userType.getId(), position.getId()),
                staff,
                team,
                userType,
                position,
                false
        );
        userAssignRepository.save(newAssignment);
    }
}
