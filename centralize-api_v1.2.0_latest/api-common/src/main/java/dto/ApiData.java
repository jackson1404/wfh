/***************************************************************
 * Author       :	 
 * Created Date :	
 * Version      : 	
 * History  :	
 * *************************************************************/
package dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDate;

/**
 * ApiData Class.
 * <p>
 * </p>
 *
 * @author Myo Myint Aung, Win Min Thant
 */

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ApiData implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;
    private Long id;
    private String staffNo;
    private String name;
    private String email;
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate dob;
    private String doorLogId;
    private String mobile;
    private String password;
    private String position;
    private String teamName;
    private String deptName;
    private String divName;
}
