/***************************************************************
 * Author       :	 
 * Created Date :	
 * Version      : 	
 * History  :	
 * *************************************************************/
package com.dat.api.wfh.service;

import com.dat.api.wfh.model.DepartmentEntity;
import com.dat.api.wfh.model.DivisionEntity;
import com.dat.api.wfh.model.PositionEntity;
import com.dat.api.wfh.model.TeamEntity;
import com.dat.api.wfh.repository.PositionRepository;
import common.Constants;
import common.ServiceLog;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.autoconfigure.condition.ConditionalOnBean;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.swing.text.html.Option;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * WfhPositionService Class.
 * <p>
 * </p>
 *
 * @author Myo Myint Aung, Win Min Thant
 */

@Service
@RequiredArgsConstructor
@ConditionalOnBean(name = "wfhDataSource")
public class WfhPositionService {
    private final PositionRepository positionRepository;

    @ServiceLog(serviceName = Constants.WFH_POSITION_SERVICE)
    @Transactional
    public Map<String, PositionEntity> saveOrGetPosition(Set<PositionEntity> mapPositionEntities) {

        List<PositionEntity> positionEntities = positionRepository.findAll();

        Map<String, PositionEntity> positionEntityMap = positionEntities.stream().collect(Collectors.toMap(PositionEntity::getPositionName, Function.identity()));

        List<PositionEntity> toSavePositionList = mapPositionEntities.stream()
                .map(position -> {
                    PositionEntity existingPosition = positionEntityMap.get(position.getPositionName());
                    if (existingPosition != null){
                        existingPosition.setPositionName(existingPosition.getPositionName());
                        existingPosition.setPositionRank(existingPosition.getPositionRank());
                        existingPosition.setDelFlag(false);
                        return existingPosition;
                    } else {
                        position.setPositionRank(1);
                        position.setDelFlag(false);
                        return position;
                    }
                }).toList();

        List<PositionEntity> savedPositionList = positionRepository.saveAll(toSavePositionList);
        positionRepository.flush();

        return savedPositionList.stream()
                .collect(Collectors.toMap(PositionEntity::getPositionName, Function.identity()));

    }
}
