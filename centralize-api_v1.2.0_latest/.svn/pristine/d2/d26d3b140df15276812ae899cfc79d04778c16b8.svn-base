/***************************************************************
 * Author       :	 
 * Created Date :	
 * Version      : 	
 * History  :	
 * *************************************************************/
package com.dat.api.wfh.service;

import com.dat.api.wfh.model.DepartmentEntity;
import com.dat.api.wfh.model.TeamEntity;
import com.dat.api.wfh.repository.TeamRepository;
import common.Constants;
import common.ServiceLog;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.condition.ConditionalOnBean;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.sql.DataSource;
import java.sql.SQLException;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * WfhTeamService Class.
 * <p>
 * </p>
 *
 * @author Myo Myint Aung, Win Min Thant  
 */

@Slf4j
@Service
@RequiredArgsConstructor
@ConditionalOnBean(name = "wfhDataSource")
public class WfhTeamService {

    private final TeamRepository teamRepository;

    @ServiceLog(serviceName = Constants.WFH_TEAM_SERVICE)
    @Transactional
    public Map<String, TeamEntity> saveOrGetTeam(Set<TeamEntity> mapTeamEntities, Map<String, DepartmentEntity> savedDepartmentMap) {

        List<TeamEntity> teamEntities = teamRepository.findAll();

        Map<String, TeamEntity> teamEntityMap = teamEntities.stream()
                .collect(Collectors.toMap(TeamEntity::getTeamName, Function.identity()));

        List<TeamEntity> toSaveTeamList = mapTeamEntities.stream()
                .map(team -> {
                    TeamEntity existingTeam = teamEntityMap.get(team.getTeamName());
                    if (existingTeam != null){
                        DepartmentEntity departmentEntity = savedDepartmentMap.get(existingTeam.getDepartment().getDeptName());
                        existingTeam.setTeamName(existingTeam.getTeamName());
                        existingTeam.setDelFlag(existingTeam.isDelFlag());
                        existingTeam.setDepartment(departmentEntity);
                        return existingTeam;
                    } else {
                        DepartmentEntity departmentEntity = savedDepartmentMap.get(team.getDepartment().getDeptName());
                        team.setDelFlag(false);
                        team.setDepartment(departmentEntity);
                        return team;
                    }
                }).toList();

        List<TeamEntity> savedTeamList = teamRepository.saveAll(toSaveTeamList);
        teamRepository.flush();
        return savedTeamList.stream()
                .collect(Collectors.toMap(TeamEntity::getTeamName,Function.identity()));
    }
}
