package com.dat.api.csmis.repository;

import com.dat.api.csmis.model.CsmisStaffEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
/**
 * CsmisStaffRepository Class.
 * <p>
 * </p>
 *
 * @author Myo Myint Aung, Win Min Thant
 */
@Repository
public interface CsmisStaffRepository extends JpaRepository<CsmisStaffEntity,Long> {
}
