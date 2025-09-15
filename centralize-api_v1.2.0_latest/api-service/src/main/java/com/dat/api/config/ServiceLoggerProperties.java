/***************************************************************
 * Author       :	 
 * Created Date :	
 * Version      : 	
 * History  :	
 * *************************************************************/
package com.dat.api.config;

/**
 * ServiceLoggerConfig Class.
 * <p>
 * </p>
 *
 * @author
 */

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

@Data
@Component
@ConfigurationProperties(prefix = "logging")
public class ServiceLoggerProperties {

    private Map<String, String> serviceLoggers = new HashMap<>();

}

