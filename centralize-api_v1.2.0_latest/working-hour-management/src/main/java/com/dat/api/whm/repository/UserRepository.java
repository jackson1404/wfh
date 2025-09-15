/***************************************************************
 * Author       :	 
 * Created Date :	
 * Version      : 	
 * History  :	
 * *************************************************************/
package com.dat.api.whm.repository;

import com.dat.api.whm.model.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

/**
 * UserRepository Class.
 * <p>
 * </p>
 *
 * @author Myo Myint Aung, Win Min Thant  
 */
@Repository
public interface UserRepository extends JpaRepository<UserEntity,String> {

    @Query(value = """
            SELECT u.id\s
            FROM users u\s
            WHERE u.id NOT LIKE 'USR%'\s
            ORDER BY CAST(u.id AS UNSIGNED) DESC\s
            LIMIT 1;""",nativeQuery = true)
    String findTopByOrderByIdDesc();

    UserEntity findByStaffNo(String staffNo);
}
