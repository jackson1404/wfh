/***************************************************************
 * Author       :	 
 * Created Date :	
 * Version      : 	
 * History  :	
 * *************************************************************/
package com.dat.api.wfh.repository;


import com.dat.api.wfh.model.DivisionEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

/**
 * DivisionRepository Class.
 * <p>
 * </p>
 *
 * @author Myo Myint Aung, Win Min Thant  
 */
public interface DivisionRepository extends JpaRepository<DivisionEntity,Long> {

    Optional<DivisionEntity> findByDivName(String divName);

    List<DivisionEntity> findAllByDivNameIn(List<String> divisionToCheck);
}
