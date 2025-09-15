/***************************************************************
 * Author       :	 
 * Created Date :	
 * Version      : 	
 * History  :	
 * *************************************************************/
package com.dat.api.csmis.service;

import com.dat.api.csmis.model.CsmisStaffEntity;
import com.dat.api.csmis.model.DailyDoorLogEntity;
import com.dat.api.csmis.repository.CsmisDailyDoorLogRepository;
import common.Constants;
import common.ServiceLog;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.boot.autoconfigure.condition.ConditionalOnBean;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * CsmisDoorLogService Class.
 * <p>
 * </p>
 *
 * @author Myo Myint Aung, Win Min Thant
 */
@RequiredArgsConstructor
@Slf4j
@Service
@ConditionalOnBean(name = "csmisDataSource")
public class CsmisDoorLogService {

    private final CsmisDailyDoorLogRepository csmisDailyDoorLogRepository;

    @Transactional
    @ServiceLog(serviceName = Constants.CSMIS_DOOR_LOG_SERVICE)
    public void saveOrGetDailyDoorLog(Set<DailyDoorLogEntity> mapDoorLogEntities) {

        List<DailyDoorLogEntity> dailyDoorLogEntities = csmisDailyDoorLogRepository.findAll();

        Map<Integer, DailyDoorLogEntity> dailyDoorLogEntityMap = dailyDoorLogEntities.stream()
                .collect(Collectors.toMap(DailyDoorLogEntity::getDoorLogNo, Function.identity()));

        List<DailyDoorLogEntity> toSaveDoorLogEntities = mapDoorLogEntities.stream()
                .map(doorLogEntity -> {
                    DailyDoorLogEntity existingDoorLogEntity = dailyDoorLogEntityMap.get(doorLogEntity.getDoorLogNo());
                    if (existingDoorLogEntity != null){
                        existingDoorLogEntity.setDoorLogNo(existingDoorLogEntity.getDoorLogNo());
                        existingDoorLogEntity.setDineDate(existingDoorLogEntity.getDineDate());
                        existingDoorLogEntity.setImportedBy(existingDoorLogEntity.getImportedBy());
                        existingDoorLogEntity.setImportedDate(existingDoorLogEntity.getImportedDate());
                        existingDoorLogEntity.setRegistered(existingDoorLogEntity.getRegistered());
                        return  existingDoorLogEntity;
                    } else {
                        doorLogEntity.setDineDate(LocalDate.now());
                        doorLogEntity.setImportedBy("API");
                        doorLogEntity.setImportedDate(LocalDate.now());
                        doorLogEntity.setRegistered(null);
                        return doorLogEntity;
                    }
                }).toList();

        csmisDailyDoorLogRepository.saveAll(toSaveDoorLogEntities);
        csmisDailyDoorLogRepository.flush();
    }

}
