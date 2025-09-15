/***************************************************************
 * Author       :	 
 * Created Date :	
 * Version      : 	
 * History  :	
 * *************************************************************/
package com.dat.api.wfh.repository;


import com.dat.api.wfh.model.TeamEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

/**
 * TeamRepository Class.
 * <p>
 * </p>
 *
 * @author Myo Myint Aung, Win Min Thant  
 */
public interface TeamRepository extends JpaRepository<TeamEntity, Long> {

    List<TeamEntity> findByTeamNameIn(List<String> namesToCheck);

    Optional<TeamEntity> findByTeamName(String teamName);
}
