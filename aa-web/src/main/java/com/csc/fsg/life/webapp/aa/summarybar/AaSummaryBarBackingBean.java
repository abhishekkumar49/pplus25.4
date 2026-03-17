package com.csc.fsg.life.webapp.aa.summarybar;

import com.csc.fsg.life.webapp.aa.common.AaBaseBackingBean;
import com.csc.fsg.life.webapp.aa.common.AaSessionData;

public class AaSummaryBarBackingBean extends AaBaseBackingBean
{
    public String getApplicationId() 
    {
        AaSessionData sessionData = (AaSessionData)getSessionData();
        AaSummary summary = sessionData.getSummary();
        String applicationKey = summary.getApplicationKey();
        
        // fetch the application id if needed
        String applicationId = summary.getApplicationId();
        /*if (applicationId == null) {
            applicationId = getApplicationMaintenanceService().getApplicationId(buildServiceParam(), applicationKey);
            summary.setApplicationId(applicationId);
        }*/
        
        return applicationId;
    }

    public boolean isSummaryRendered()
    {
        AaSessionData sessionData = (AaSessionData)getSessionData();
        return sessionData.getSummary() != null;
    }
}