/***************************************************************
 * Author       :	 
 * Created Date :	
 * Version      : 	
 * History  :	
 * *************************************************************/
package com.dat.api.log_rotation.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Component;

/**
 * LogRotationProperties Class.
 * <p>
 * </p>
 *
 * @author
 */
@Data
@ConfigurationProperties(prefix = "log-rotation")
public class LogRotationProperties {

    private String sourceDir;
    private String archiveDir;
    private String schedule;


}
