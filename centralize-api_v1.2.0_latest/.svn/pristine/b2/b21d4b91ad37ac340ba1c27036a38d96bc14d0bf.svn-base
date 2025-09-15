/***************************************************************
 * Author       :	 
 * Created Date :	
 * Version      : 	
 * History  :	
 * *************************************************************/
package com.dat.api.wfh.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;


/**
 * StaffEntity Class.
 * <p>
 * </p>
 *
 * @author Myo Myint Aung, Win Min Thant  
 */

@Entity
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Data
@Table(name = "tbl_staff")
public class StaffEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long staffId;

    private String staffNo;
    private String name;
    private String email;
    private String doorLogId;
    private String mobile;
    private String password;
    private boolean delFlag;
    private LocalDateTime createdAt;
    private String createdBy;
    private boolean initChangePassword;
//
//    @OneToMany(mappedBy = "staff", cascade = CascadeType.ALL, orphanRemoval = true)
//    private List<UserAssignEntity> UserAssignEntityList = new ArrayList<>();
//
//    @OneToMany(mappedBy = "appliedBy", cascade = CascadeType.ALL, orphanRemoval = true)
//    private List<FormEntity> FormEntityList = new ArrayList<>();

    @Column(name = "admin_flag")
    private Boolean adminFlag;

}


