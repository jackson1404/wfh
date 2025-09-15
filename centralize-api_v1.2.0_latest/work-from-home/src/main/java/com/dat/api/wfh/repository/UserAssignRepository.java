/***************************************************************
 * Author       :	 
 * Created Date :	
 * Version      : 	
 * History  :	
 * *************************************************************/
package com.dat.api.wfh.repository;

import com.dat.api.wfh.model.UserAssignEntity;
import com.dat.api.wfh.model.embeddable.UserAssignKey;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

/**
 * UserAssignRepository Class.
 * <p>
 * </p>
 *
 * @author Myo Myint Aung, Win Min Thant
 */
@Repository
public interface UserAssignRepository extends JpaRepository<UserAssignEntity, UserAssignKey> {

    Optional<UserAssignEntity> findByIdStaffIdAndBelongTeamFlagFalse(Long staffId);

    @Transactional
    @Modifying
    @Query("DELETE FROM UserAssignEntity u WHERE u.staff.staffId = :staffId")
    void deleteByStaffId(@Param("staffId") Long staffId);
}