package com.dat.api.wfh.model;

import com.dat.api.wfh.model.embeddable.UserAssignKey;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * UserAssignEntity Class.
 * <p>
 * </p>
 *
 * @author Myo Myint Aung, Win Min Thant
 */

@Entity
@Table(name = "tbl_user_assign")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UserAssignEntity {

    @EmbeddedId
    private UserAssignKey id;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("staffId")
    @JoinColumn(name = "staff_id", nullable = false)
    @JsonIgnore
    private StaffEntity staff;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("teamId")
    @JoinColumn(name = "team_id", nullable = false)
    @JsonIgnore
    private TeamEntity team;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("userTypeId")
    @JoinColumn(name = "user_type_id", nullable = false)
    @JsonIgnore
    private UserTypeEntity userType;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("positionId")
    @JoinColumn(name = "position_id", nullable = false)
    @JsonIgnore
    private PositionEntity position;

    @Column(name = "belong_team_flag")
    private Boolean belongTeamFlag;

}
