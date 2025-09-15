package com.dat.api.whm.model;


import jakarta.persistence.*;
import lombok.*;
/**
 * WhmTeamEntity Class.
 * <p>
 * </p>
 *
 * @author Myo Myint Aung, Win Min Thant
 */
@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Table(name = "team")
public class WhmTeamEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "TEAM_ID")
    private Integer id;

    @Column(name = "TEAM_NAME",unique = true)
    private String teamName;

    @Column(name = "FULL_NAME",unique = true)
    private String teamFullName;

    @Column(name = "ORDER_NO",unique = true)
    private Integer orderNum;

    @Column(name = "DEL_DIV")
    private Boolean delDiv;

}
