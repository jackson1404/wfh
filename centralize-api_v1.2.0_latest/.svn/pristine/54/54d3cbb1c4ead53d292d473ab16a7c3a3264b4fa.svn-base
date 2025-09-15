/***************************************************************
 * Author       :	 
 * Created Date :	
 * Version      : 	
 * History  :	
 * *************************************************************/
package com.dat.api.wfh.repository;

import com.dat.api.wfh.model.DivisionEntity;
import com.dat.api.wfh.model.PositionEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

/**
 * PositionRepository Class.
 * <p>
 * </p>
 *
 * @author Myo Myint Aung, Win Min Thant  
 */
public interface PositionRepository extends JpaRepository<PositionEntity,Long> {
    Optional<PositionEntity> findByPositionName(String positionName);

    @Modifying
    @Transactional
    @Query(value = "INSERT INTO tbl_position (position_name, `rank`, del_flag) VALUES (:positionName, :rank, :delFlag)", nativeQuery = true)
    void savePosition(@Param("positionName") String positionName,
                      @Param("rank") Integer rank,
                      @Param("delFlag") Boolean delFlag);

}
