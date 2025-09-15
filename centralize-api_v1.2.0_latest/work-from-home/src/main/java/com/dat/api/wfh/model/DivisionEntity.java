/***************************************************************
 * Author       :	 
 * Created Date :	
 * Version      : 	
 * History  :	
 * *************************************************************/
package com.dat.api.wfh.model;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

/**
 * DivisionEntity Class.
 * <p>
 * </p>
 *
 * @author Myo Myint Aung, Win Min Thant
 */

@Builder
@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "tbl_division")
public class DivisionEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "div_id")
    private Long id;

    @Column(unique = true)
    private String divName;
    private boolean delFlag;

    @OneToMany(mappedBy = "division", cascade = CascadeType.ALL, orphanRemoval = true)
    @ToString.Exclude
    private List<DepartmentEntity> departmentEntityList;

}
