package other.ly.keyaccountupdate;

import com.rkhd.platform.sdk.exception.ScriptBusinessException;
import com.rkhd.platform.sdk.model.XObject;
import com.rkhd.platform.sdk.trigger.DataResult;
import com.rkhd.platform.sdk.trigger.Trigger;
import com.rkhd.platform.sdk.trigger.TriggerRequest;
import com.rkhd.platform.sdk.trigger.TriggerResponse;

import java.util.*;

// add account name update to arvin trigger
public class KeyAccountUpdateTrigger implements Trigger {
    @Override public TriggerResponse execute(TriggerRequest request) throws ScriptBusinessException {
        // code_block
        List<DataResult> dataResults = new ArrayList<DataResult>();
        List<XObject> xObjects = request.getDataList();
        
        for (XObject xObject : xObjects) {
            // String name = xObject.getAttribute("customerArea");
            xObject.setAttribute("customerAddr__c", "上海市浦东新区东方路100号");
            dataResults.add(new DataResult(true,"customerArea updated", xObject));
        }
        return new TriggerResponse(true, null, dataResults);
        // return new TriggerResponse(Boolean success, String message, List dataList);
    }
}