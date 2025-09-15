/***************************************************************
 * Author       :	 
 * Created Date :	
 * Version      : 	
 * History  :	
 * *************************************************************/
package com.dat.api.log_rotation.utils;

import org.springframework.scheduling.annotation.Scheduled;

import java.time.LocalDate;

/**
 * HalfYearFormatter Class.
 * <p>
 * </p>
 *
 * @author
 */

public class HalfYearFormatter {

    @Scheduled(cron = "${log-rotation.schedule}")
    public static String getHalfYearRange(){

        System.out.println("Reach here");

        LocalDate now = LocalDate.now();
        int year = now.getYear();
        int month = now.getMonthValue();

        String startMonth;
        String endMonth;

        if (month <= 6){
            startMonth = "Jan";
            endMonth = "Jun";
        } else {
            startMonth = "Jul";
            endMonth = "Dec";
        }

        return year + "-" + startMonth + "-" + endMonth;

    }
}
