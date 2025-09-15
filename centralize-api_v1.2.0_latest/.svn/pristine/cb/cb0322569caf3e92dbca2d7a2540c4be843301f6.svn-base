/***************************************************************
 * Author       :	 
 * Created Date :	
 * Version      : 	
 * History  :	
 * *************************************************************/
package com.dat.api.wfh.repository;


import com.dat.api.wfh.model.DepartmentEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

/**
 * DepartmentRepository Class.
 * <p>
 * </p>
 *
 * @author Myo Myint Aung, Win Min Thant  
 */
public interface DepartmentRepository extends JpaRepository<DepartmentEntity,Long> {

    List<DepartmentEntity> findAllByDeptNameIn(List<String> namesToCheck);

    Optional<DepartmentEntity> findByDeptName(String deptName);
}
