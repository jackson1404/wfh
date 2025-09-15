/***************************************************************
 * Author       :	 
 * Created Date :	
 * Version      : 	
 * History  :	
 * *************************************************************/
package com.dat.api.whm.service;

import com.dat.api.whm.model.*;
import com.dat.api.whm.repository.*;
import common.Constants;
import common.ServiceLog;
import dto.ApiData;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.autoconfigure.condition.ConditionalOnBean;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * CommonUserTeamService Class.
 * <p>
 * </p>
 *
 * @author Myo Myint Aung, Win Min Thant
 */
@Service
@RequiredArgsConstructor
@ConditionalOnBean(name = "whmDataSource")
public class CommonUserTeamService {

    private final UserTeamRepository userTeamRepository;
    private final UserTeamAuthorityRepository userTeamAuthorityRepository;
    private final BelongTeamRepository belongTeamRepository;
    private final UserRepository userRepository;
    private final WhmTeamRepository teamRepository;

    @Transactional
    @ServiceLog(serviceName = Constants.WHM_COMMON_USER_TEAM_SERVICE)
    public void createUserTeam(List<ApiData> apiDataList) {

        List<BaseEntity> entities = apiDataList.stream()
                .map(apiData -> {
                    UserEntity userEntity = userRepository.findByStaffNo(apiData.getStaffNo());
                    WhmTeamEntity whmTeamEntity = teamRepository.findTeamNameByTeamFullName(apiData.getTeamName());

                    return BaseEntity.builder()
                            .userId(userEntity.getId())
                            .teamId(String.valueOf(whmTeamEntity.getId()))
                            .build();
                })
                .toList();

        saveEntities(entities, UserTeamEntity.class);
        saveEntities(entities, BelongTeamEntity.class);
        saveEntities(entities, UserTeamAuthorityEntity.class);
    }

    @SuppressWarnings("unchecked")
    private <T extends BaseEntity> void saveEntities(List<BaseEntity> bases, Class<T> clazz){

        List<T> entities = bases.stream()
                .map(baseEntity -> {
                    try {
                        T entity = clazz.getDeclaredConstructor().newInstance();
                        entity.setTeamId(baseEntity.getTeamId());
                        entity.setUserId(baseEntity.getUserId());
                        return entity;
                    } catch (Exception e){
                        throw new RuntimeException("Failed to instantiate " + clazz.getSimpleName(), e);
                    }
                }).toList();

        if (clazz == UserTeamEntity.class) {
            userTeamRepository.saveAll((List<UserTeamEntity>) entities);
        } else if (clazz == UserTeamAuthorityEntity.class) {
            userTeamAuthorityRepository.saveAll((List<UserTeamAuthorityEntity>) entities);
        } else if (clazz == BelongTeamEntity.class) {
            belongTeamRepository.saveAll((List<BelongTeamEntity>) entities);
        }

    }
}
