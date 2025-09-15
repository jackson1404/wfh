/***************************************************************
 * Author       :	 
 * Created Date :	
 * Version      : 	
 * History  :	
 * *************************************************************/
package com.dat.api.config;

import com.dat.api.wfh.model.UserTypeEntity;
import com.dat.api.wfh.repository.UserTypeRepository;
import common.Constants;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

/**
 * InitialDataLoader Class.
 * <p>
 * </p>
 *
 * @author
 */

@Component
@RequiredArgsConstructor
@ConditionalOnProperty(prefix = "spring.datasource.wfh", name = "enabled", havingValue = "true")
public class InitialDataLoader implements CommandLineRunner {

    private final UserTypeRepository userTypeRepository;

    @Override
    public void run(String... args) throws Exception {
        userTypeRepository.findByUserType(Constants.APPLICANT)
                .orElseGet(() -> {
                    UserTypeEntity newUserType = UserTypeEntity.builder()
                            .userType(Constants.APPLICANT)
                            .delFlag(false)
                            .build();
                    return userTypeRepository.save(newUserType);
                });

    }
}
