/***************************************************************
 * Author       :	 
 * Created Date :	
 * Version      : 	
 * History  :	
 * *************************************************************/
package com.dat.api.controller;

import com.dat.api.service.ApiService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * ApiServiceController Class.
 * <p>
 * </p>
 *
 * @author Myo Myint Aung, Win Min Thant  
 */

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/staff")
public class ApiServiceController {

    private final ApiService apiService;

    @GetMapping
    public String getAll() {
        apiService.syncAll();
        return "User Imported.";
    }
}


