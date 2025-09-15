package com.dat.api.whm.model;


import jakarta.persistence.Column;
import jakarta.persistence.Id;
import jakarta.persistence.MappedSuperclass;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * BaseEntity Class.
 * <p>
 * </p>
 *
 * @author Myo Myint Aung, Win Min Thant
 */


@MappedSuperclass
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class BaseEntity {

    @Id
    @Column(name = "USER_ID")
    private String userId;

    @Column(name = "TEAM_ID")
    private String teamId;
}
