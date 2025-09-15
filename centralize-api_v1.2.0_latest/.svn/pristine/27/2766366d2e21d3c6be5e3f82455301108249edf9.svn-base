/***************************************************************
 * Author       :	 
 * Created Date :	
 * Version      : 	
 * History  :	
 * *************************************************************/
package com.dat.api.wfh.service;

import com.dat.api.wfh.model.DepartmentEntity;
import com.dat.api.wfh.model.DivisionEntity;
import com.dat.api.wfh.repository.DepartmentRepository;
import com.dat.api.wfh.repository.TeamRepository;
import common.Constants;
import common.ServiceLog;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.autoconfigure.condition.ConditionalOnBean;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * WfhDepartmentService Class.
 * <p>
 * </p>
 *
 * @author Myo Myint Aung, Win Min Thant  
 */

@Service
@RequiredArgsConstructor
@Slf4j
@ConditionalOnBean(name = "wfhDataSource")
public class WfhDepartmentService {

    private final DepartmentRepository departmentRepository;

    @ServiceLog(serviceName = Constants.WFH_DEPARTMENT_SERVICE)
    @Transactional
    public Map<String, DepartmentEntity> saveOrGetDepartment(Set<DepartmentEntity> mapDepartmentEntities, Map<String, DivisionEntity> savedDivisionMap) {

        List<DepartmentEntity> departmentEntities = departmentRepository.findAll();

        Map<String, DepartmentEntity> departmentEntityMap = departmentEntities.stream()
                .collect(Collectors.toMap(DepartmentEntity::getDeptName, Function.identity()));

        List<DepartmentEntity> toSaveDepartmentList = mapDepartmentEntities.stream()
                .map(departmentEntity -> {

                    DepartmentEntity existingDepartment = departmentEntityMap.get(departmentEntity.getDeptName());

                    String divisionName = departmentEntity.getDivision().getDivName();
                    DivisionEntity divisionEntity = savedDivisionMap.get(divisionName);

                    if (existingDepartment != null) {
                        existingDepartment.setDeptName(departmentEntity.getDeptName());
                        existingDepartment.setDelFlag(false);
                        existingDepartment.setDivision(divisionEntity); // Handles both sides
                        return existingDepartment;
                    } else {
                        departmentEntity.setDelFlag(false);
                        departmentEntity.setDivision(divisionEntity); // Handles both sides
                        return departmentEntity;
                    }
                }).toList();


        List<DepartmentEntity> savedDepartmentEntities = departmentRepository.saveAll(toSaveDepartmentList);
        departmentRepository.flush();
        return savedDepartmentEntities.stream()
                .collect(Collectors.toMap(DepartmentEntity::getDeptName, Function.identity()));

    }

}
