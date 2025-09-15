/***************************************************************
 * Author       :	 
 * Created Date :	
 * Version      : 	
 * History  :	
 * *************************************************************/
package com.dat.api.whm.service;


import com.dat.api.whm.model.UserEntity;
import com.dat.api.whm.repository.UserRepository;
import com.dat.api.whm.utility.NumberChecker;
import common.Constants;
import common.ServiceLog;
import dto.ApiData;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.autoconfigure.condition.ConditionalOnBean;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * UserService Class.
 * <p>
 * </p>
 *
 * @author Myo Myint Aung, Win Min Thant  
 */

@Service
@Slf4j
@RequiredArgsConstructor
@ConditionalOnBean(name = "whmDataSource")
public class UserService {

    private final UserRepository userRepository;

    public void saveUser(UserEntity userEntity) {
        userRepository.save(userEntity);
    }

    @Transactional
    @ServiceLog(serviceName = Constants.WHM_USER_SERVICE)
    public void createUsers(List<ApiData> apiDataList) {
        for (ApiData apiData : apiDataList) {
            UserEntity entity = userRepository.findByStaffNo(apiData.getStaffNo());
            // new
            if (entity == null) {
                UserEntity saved = UserEntity.builder()
                        .id(generateNextId())
                        .name(apiData.getName())
                        .staffNo(apiData.getStaffNo())
                        .password(apiData.getPassword())
                        .role("USER")
                        .build();
                saveUser(saved);
            } else {
                // old
                entity.setName(apiData.getName());
                entity.setPassword(apiData.getPassword());
                saveUser(entity);
            }
        }
    }

    private String generateNextId() {
        String id = userRepository.findTopByOrderByIdDesc();

        if (NumberChecker.isNumberic(id)) {
            int num = Integer.parseInt(id);
            return String.valueOf(num + 1);
        }
        if (id == null)  return String.valueOf(1);
        return id;
    }
}
