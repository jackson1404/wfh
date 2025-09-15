package com.dat.api.wfh.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;
/**
 * PositionEntity Class.
 * <p>
 * </p>
 *
 * @author Myo Myint Aung, Win Min Thant
 */

@Data
@Entity
@Table(name = "tbl_position")
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class PositionEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "position_id")
    private Long id;

    @Column(name = "position_name")
    private String positionName;

    @Column(name = "`rank`")  // Use backticks to escape MySQL keyword
    private Integer positionRank;

    private boolean delFlag;

}
