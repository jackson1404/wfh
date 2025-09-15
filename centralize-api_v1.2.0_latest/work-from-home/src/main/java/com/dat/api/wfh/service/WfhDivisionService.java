/***************************************************************
 * Author       :	 
 * Created Date :	
 * Version      : 	
 * History  :	
 * *************************************************************/
package com.dat.api.wfh.service;

import com.dat.api.wfh.model.DivisionEntity;
import com.dat.api.wfh.model.PositionEntity;
import com.dat.api.wfh.repository.DivisionRepository;
import common.Constants;
import common.ServiceLog;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.autoconfigure.condition.ConditionalOnBean;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * WfhDivisionService Class.
 * <p>
 * </p>
 *
 * @author Myo Myint Aung, Win Min Thant  
 */

@Service
@RequiredArgsConstructor
@ConditionalOnBean(name = "wfhDataSource")
public class WfhDivisionService {

    private final DivisionRepository divisionRepository;

    @ServiceLog(serviceName = Constants.WFH_DIVISION_SERVICE)
    @Transactional
    public Map<String, DivisionEntity> saveOrGetDivision(Set<DivisionEntity> mapDivisionList) {

        List<DivisionEntity> divisionList = divisionRepository.findAll();

        Map<String, DivisionEntity> divisionMap = divisionList.stream()
                .collect(Collectors.toMap(DivisionEntity::getDivName, Function.identity()));

        List<DivisionEntity> toSaveDivisionList = mapDivisionList.stream()
                .map(division ->{
                    DivisionEntity existingDivision = divisionMap.get(division.getDivName());
                    if (existingDivision != null){
                        existingDivision.setDivName(division.getDivName());
                        existingDivision.setDelFlag(existingDivision.isDelFlag());
                        return existingDivision;
                    } else {
                        division.setDelFlag(false);
                        return division;
                    }
                }).toList();

        List<DivisionEntity> savedDivisionList = divisionRepository.saveAll(toSaveDivisionList);
        divisionRepository.flush();

        return savedDivisionList.stream()
                .collect(Collectors.toMap(DivisionEntity::getDivName, Function.identity()));

    }
}
