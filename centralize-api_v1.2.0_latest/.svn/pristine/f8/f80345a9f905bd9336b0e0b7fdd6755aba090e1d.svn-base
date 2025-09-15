/***************************************************************
 * Author       :	 
 * Created Date :	
 * Version      : 	
 * History  :	
 * *************************************************************/
package com.dat.api.csmis.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

/**
 * dailyDoorLogEntity Class.
 * <p>
 * </p>
 *
 * @author Myo Myint Aung, Win Min Thant
 */
@Entity
@Table(name = "daily_doorlog")
@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class DailyDoorLogEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer dailyDoorId;

    private Integer doorLogNo;

    @Column(name = "staffID")
    private String staffId;

    private String importedBy;

    private LocalDate importedDate;

    private Boolean registered;

    private LocalDate dineDate;

    private String name;

    private String division;

    private String department;

    private String team;

}
