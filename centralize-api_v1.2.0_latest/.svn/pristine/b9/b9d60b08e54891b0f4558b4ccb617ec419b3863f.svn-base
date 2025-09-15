/***************************************************************
 * Author       :	 
 * Created Date :	
 * Version      : 	
 * History  :	
 * *************************************************************/
package exception;

import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

/**
 * GlobalException Class.
 * <p>
 * </p>
 *
 * @author Myo Myint Aung, Win Min Thant
 */
@Slf4j
@ControllerAdvice
public class GlobalException {

    @ExceptionHandler(UserTypeNotFoundException.class)
    public void userTypeNotFoundHandler(final UserTypeNotFoundException ex){
        log.error(ex.getMessage());
    }

    @ExceptionHandler(JsonFileException.class)
    public void fileStorageFailedHandler(final JsonFileException ex){
        log.error(ex.getMessage());
    }
}
