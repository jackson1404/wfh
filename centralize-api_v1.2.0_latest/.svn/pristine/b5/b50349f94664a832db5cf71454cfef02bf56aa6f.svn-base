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
 * DepartmentEntity Class.
 * <p>
 * </p>
 *
 * @author Myo Myint Aung, Win Min Thant  
 */
@Entity
@Builder
@Data
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "tbl_department")
public class DepartmentEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "dept_id")
    private Long id;

    @Column(unique = true)
    private String deptName;
    private boolean delFlag;

    @ManyToOne
    @JoinColumn(name = "division_id", nullable = false)
    private DivisionEntity division;

    @OneToMany(mappedBy = "department", cascade = CascadeType.ALL, orphanRemoval = true)
    @ToString.Exclude
    private List<TeamEntity> teams;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof DepartmentEntity)) return false;
        DepartmentEntity that = (DepartmentEntity) o;
        return deptName != null && deptName.equals(that.getDeptName());
    }

    @Override
    public int hashCode() {
        return deptName != null ? deptName.hashCode() : 0;
    }



}
