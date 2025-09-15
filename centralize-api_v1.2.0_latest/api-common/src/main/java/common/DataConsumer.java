/***************************************************************
 * Author       :	 
 * Created Date :	
 * Version      : 	
 * History  :	
 * *************************************************************/
package common;

import dto.ApiData;

import java.util.List;
import java.util.concurrent.CompletableFuture;

/**
 * DataConsumer Class.
 * <p>
 * </p>
 *
 * @author Myo Myint Aung, Win Min Thant
 */
public interface DataConsumer {
    CompletableFuture<Boolean> consume(List<ApiData> apiDataList);
}
