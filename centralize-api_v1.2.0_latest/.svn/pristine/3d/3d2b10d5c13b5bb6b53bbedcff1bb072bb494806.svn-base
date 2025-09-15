package com.dat.api.csmis.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * CsmisStaffEntity Class.
 * <p>
 * </p>
 *
 * @author Myo Myint Aung, Win Min Thant
 */

@Entity
@Table(name = "staff")
@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class CsmisStaffEntity {

    @Id
    @Column(name = "staffID")
    private String staffId;
    private String division;
    private String name;
    private String doorLogNo;
    private String dept;
    private String team;
    private String email;
    private Boolean emailNoti;
    private String password;
    private String role;
    private Integer suggestionCount;
    private LocalDateTime createdDate;
    private String createdBy;
    private LocalDate deletedDate;
    private String deletedBy;
    private LocalDateTime modifyDate;
    private String modifyBy;
    private Boolean enabled;
    private String avoidMeatIds;
    private Boolean isFirstLogin;
    private byte[] profileImg;

}