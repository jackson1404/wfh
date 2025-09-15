/***************************************************************
 * Author       :	 
 * Created Date :	
 * Version      : 	
 * History  :	
 * *************************************************************/
package com.dat.api.wfh.repository;


import com.dat.api.wfh.model.StaffEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

/**
 * StaffRepository Class.
 * <p>
 * </p>
 *
 * @author Myo Myint Aung, Win Min Thant  
 */
public interface StaffRepository extends JpaRepository<StaffEntity,Long> {

    Optional<StaffEntity> findByStaffNoAndDelFlagFalse(String staffNo);

    List<StaffEntity> findAllByDelFlagFalse();

    List<StaffEntity> findAllByStaffNoInAndDelFlagFalse(List<String> staffNoToCheck);

    List<StaffEntity> findAllByStaffNoInAndDelFlagTrue(List<String> staffNoToCheck);
}
