package com.csc.fsg.life.webapp.pplus.policy;

import java.util.ArrayList;
import java.util.List;

import jakarta.faces.component.UIComponent;
import jakarta.faces.component.UIInput;
import jakarta.faces.context.FacesContext;
import jakarta.faces.event.ValueChangeEvent;

import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.pplus.arch.bo.PolHistPremiumModel;
import com.csc.fsg.life.pplus.arch.service.PolicyHistoryQTService;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.pplus.policy.bo.PolicyCommission;
import com.csc.fsg.life.webapp.sliders.QuickTabBackingBean;
import com.csc.fsg.life.webapp.util.FacesUtils;

/* Modifications: T0202 */

public class PolicyHistoryQTCustomBackingBean
	extends PolicyHistoryQTBackingBean
{
	private QuickTabBackingBean quickTabBackingBean;

	public QuickTabBackingBean getQuickTabBackingBean()
	{
		return quickTabBackingBean;
	}

	public void setQuickTabBackingBean(QuickTabBackingBean qt)
	{
		quickTabBackingBean = qt;
	}

	@Override
	public void init()
		throws BusinessException
	{
		quickTabBackingBean.setActiveTab("PolicyHistorySlider");
		if (isInitialized())
			return;

		super.init();		
		initialize();
	}

	/**
	 * Initialization Block
	 * 
	 * @throws BusinessObjectException
	 */
	
	private void initialize()
	{
	polHistPremiumModel.clear();	
	PPlusUserContext context = (PPlusUserContext) getUserContext();
	PolicyCommission polComm = context.getCurrentPolicy();
	
	try	{
		PolHistPremiumModel request = (PolHistPremiumModel) getBean("polHistPremiumModel");			
		request.setCompanyCode(polComm.getCompanyCode());
		request.setPolicyNumber(polComm.getPolicyNumber());
		polHistPremiumModel = ((PolicyHistoryQTService) getService("policyHistoryQTService")).getPolicyHistoryIndexRecords(request, context);
		
	} catch (BusinessException e) {
		FacesUtils.addErrorMessages(e);
		e.printStackTrace();
	}
}
	
	/**
	 * Show Reversals CheckBox click event
	 * 
	 * @param event
	 * @throws BusinessObjectException
	 */
	public void onShowReversalsChange(ValueChangeEvent event)
		throws BusinessObjectException
	{
		UIComponent component = event.getComponent();
		if (component instanceof UIInput)
		{
			UIInput input = (UIInput) component;
			input.updateModel(FacesContext.getCurrentInstance());
		}

		polHistPremiumModelDataClearSelectedPage();
		setPolHistPremiumModelSelectedRows("");		

		// renderResponse() should not be called here, as it is preventing
		// propagation of model values to visual components (for example row
		// selections persist, even though they become meaningless and cause
		// errors).
	}

	@Override
	public List<PolHistPremiumModel> getPolHistPremiumModelTableModel()
	{
		@SuppressWarnings("unchecked")
		List<PolHistPremiumModel> allRows = super.getPolHistPremiumModelTableModel();
		if (showReversals)
			return allRows;	

		List<PolHistPremiumModel> visibleRows = new ArrayList<PolHistPremiumModel>();
		for (PolHistPremiumModel row : allRows)
			if(!(row.getReversalCode().equalsIgnoreCase("R")|| row.getReversalCode().equalsIgnoreCase("S")))
			
				visibleRows.add(row);

		polHistPremiumModelTableModel = visibleRows;
		return visibleRows;
		
	} 
	
}

