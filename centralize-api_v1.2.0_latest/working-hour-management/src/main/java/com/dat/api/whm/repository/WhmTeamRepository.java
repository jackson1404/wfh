package com.dat.api.whm.repository;

import com.dat.api.whm.model.WhmTeamEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * TeamRepository Class.
 * <p>
 * </p>
 *
 * @author Myo Myint Aung, Win Min Thant
 */
@Repository
public interface WhmTeamRepository extends JpaRepository<WhmTeamEntity,Integer> {

    @Query(value = """
        SELECT t.order_no
        FROM `whm-api1`.team t
        ORDER BY t.order_no DESC
        LIMIT 1
        """, nativeQuery = true)
    Integer findTopByOrderNoDesc();

    @Query("SELECT t FROM WhmTeamEntity t WHERE LOWER(t.teamFullName) = LOWER(:fullName)")
    WhmTeamEntity findTeamNameByTeamFullName(@Param("fullName")String teamFullName);

    @Query("SELECT t.orderNum FROM WhmTeamEntity t WHERE t.teamFullName = :teamFullName")
    Integer findOrderNoByTeamFullName(@Param("teamFullName") String teamFullName);



}
