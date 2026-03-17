package com.csc.fsg.life.webapp.pplus.financials;

import java.util.List;
import java.util.Map;

import jakarta.faces.model.SelectItem;

import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.pplus.producer.bo.ProducerPaymentRecordsApayOccursData;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;
import com.csc.fsg.life.webapp.util.SelectHelper;

/* Modifications: PPLUS-1442, ENH1285 */

public class PendingPayDetailCustomBackingBean extends PendingPayDetailBackingBean {

	private FacesErrorUtil errorUtil = null;	
	
	private PendingPayCustomBackingBean	pendingPayBackingBean;
		
	public PendingPayDetailCustomBackingBean()
		{
			errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.pplus.financials.PendingPayDetailCustom");
		}
		
		public PendingPayCustomBackingBean getPendingPayBackingBean() { return pendingPayBackingBean ; }
		public void setPendingPayBackingBean(PendingPayCustomBackingBean qt) { pendingPayBackingBean = qt; }
		
		
		public void init()throws BusinessException
		{
			if(!isInitialized()){
				super.init();
				
				displayEventDetail(pendingPayBackingBean.getProducerPaymentRecordsApayOccursDataSelectedObject());
								
		}
		}	
		
		private void displayEventDetail(
				ProducerPaymentRecordsApayOccursData producerPaymentRecordsApayOccursDataSelectedObj) throws BusinessObjectException {
		
			this.producerPaymentRecordsApayOccursData = producerPaymentRecordsApayOccursDataSelectedObj;
			setEventId(producerPaymentRecordsApayOccursData.getTransId());
			setReasonCode(getReasonCodeDisplayValue(this.producerPaymentRecordsApayOccursData.getReasonCode()));
			List<SelectItem> events = getTransIdOptions();			
					
			for(SelectItem selectedEvent : events){
				if(selectedEvent.getValue().equals(getEventId())){
					setTransId(selectedEvent.getLabel());
					break;
				}
			}
		setAdvanceBasis(SelectHelper.getDisplayValue(getUserContext(), "AdvanceBasis",
				producerPaymentRecordsApayOccursDataSelectedObj.getAdvanceBasis()));
		
		if (!producerPaymentRecordsApayOccursDataSelectedObj.getPayMethod().equalsIgnoreCase("")) {
			setPayMethod(SelectHelper.getDisplayValue(getUserContext(), "ACRPaymentMethod",
					producerPaymentRecordsApayOccursDataSelectedObj.getPayMethod()));
		}
	}
		
		private String getReasonCodeDisplayValue(String reasonCodeCoreValue) {
			Map<String, String> schemaTypeMap = getAllowableValues("AdjReasonCode");
			return schemaTypeMap.get(reasonCodeCoreValue);
		}
		
		public String backToPPay(){
			FacesUtils.setRequestAttribute("FromPendingPayDetail", "true");
			return "PENDINGPAY";
		}
		
			
	}

