package com.csc.fsg.life.webapp.pplus.search;

import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.springframework.util.StringUtils;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.Acrs1Model;
import com.csc.fsg.life.pplus.arch.bo.RulesLookup;
import com.csc.fsg.life.pplus.arch.bo.RulesLookupImpl;
import com.csc.fsg.life.pplus.arch.bo.Tob2oModel;
import com.csc.fsg.life.pplus.arch.bo.Tob3oModel;
import com.csc.fsg.life.pplus.arch.bo.Tob4oModel;
import com.csc.fsg.life.pplus.arch.bo.Tob5oModel;
import com.csc.fsg.life.pplus.arch.bo.Tob8oModel;
import com.csc.fsg.life.pplus.arch.bo.Tob9oModel;
import com.csc.fsg.life.pplus.arch.bo.TobaoModel;
import com.csc.fsg.life.pplus.arch.bo.TobboModel;
import com.csc.fsg.life.pplus.arch.bo.TobcoModel;
import com.csc.fsg.life.pplus.arch.bo.TobdoModel;
import com.csc.fsg.life.pplus.arch.bo.TobeoModel;
import com.csc.fsg.life.pplus.arch.bo.TobfoModel;
import com.csc.fsg.life.pplus.arch.bo.TobgoModel;
import com.csc.fsg.life.pplus.arch.bo.TobhoModel;
import com.csc.fsg.life.pplus.arch.bo.TobioModel;
import com.csc.fsg.life.pplus.arch.bo.TobjoModel;
import com.csc.fsg.life.pplus.arch.bo.TobnoModel;
import com.csc.fsg.life.pplus.arch.bo.TobpoModel;
import com.csc.fsg.life.pplus.arch.bo.TobqoModel;
import com.csc.fsg.life.pplus.arch.bo.TobvrModel;
import com.csc.fsg.life.pplus.arch.bo.TobxoModel;
import com.csc.fsg.life.pplus.arch.bo.Toc2oModel;
import com.csc.fsg.life.pplus.arch.service.CompensationRuleLookupService;
import com.csc.fsg.life.webapp.util.FacesErrorUtil;
import com.csc.fsg.life.webapp.util.FacesUtils;

/* Modifications : PP1402-47, ENH1261, PPLUS-2147, PPLUSDEV-8388, ENH1319, PPLUSDEV-5647 */

public class CompensationBusinessRulesCustomBackingBean extends CompensationBusinessRulesBackingBean{
	
	
	private FacesErrorUtil errorUtil = null;
	/** RulesLookup Business Object. */
	protected RulesLookup rulesLookup;
	
	/** List supporting table for object RateOverrides. */
	protected List rateOverrides = new ArrayList();
	
	/** Non-Business Object field for property rulesLookupTrxType. */
	protected String rulesLookupTrxType;
	
	protected boolean terminated;
	protected boolean ob4RulesTableMessageFound;
	/**
	 * Constructor
	 */
	public CompensationBusinessRulesCustomBackingBean()
	{
		errorUtil = new FacesErrorUtil("com.csc.fsg.life.webapp.pplus.producer.AgreementInquiryMaintenanceCustom");
	}
	
	
	public void init() throws BusinessException
	{
		if (isInitialized())
			return;

		super.init();
		
		rulesLookup = (RulesLookup)FacesUtils.getSessionAttribute("RulesLookUp");
		if(rulesLookup == null){
			rulesLookup = new RulesLookupImpl();
		}
		try {
			buildBusinessRulesContentsDisplay();
			this.buildRulesMessages();
		} catch (Exception e) {
			e.printStackTrace();
		}
		setInitialized(true);	
	}
	
	/**
	 * Returns the RulesLookup business object.
	 * @return the RulesLookup business object.
	 * @see #setRulesLookup
	 */
	public RulesLookup getRulesLookup()
	{
		return rulesLookup;
	}
	
	/**
	 * Sets the RulesLookup business object.
	 * @param rulesLookup the new value for the RulesLookup business object.
	 * @see #getRulesLookup
	 */
	public void setRulesLookup(RulesLookup rulesLookup)
	{
		this.rulesLookup = rulesLookup;
	}
	
	/**
	 * @return the terminated
	 */
	public boolean getTerminated() {
		return terminated;
	}

	/**
	 * @param terminated
	 *            the terminated to set
	 */
	public void setTerminated(boolean terminated) {
		this.terminated = terminated;
	}
	
	/**
	 * Build contents of all tables used to render Business Rules Lookup page.
	 */

	private void buildBusinessRulesContentsDisplay() throws Exception {
		try {
			
			ServiceParam param = buildServiceParam();
			CompensationRuleLookupService service = getCompensationRuleLookupService();
			boolean appointmentIndicator = false;
			boolean licenseValidIndicator = false;
			boolean trainingValidIndicator = false;
			boolean finraValidIndicator = false;
			boolean tobioIndicator = false;

			tob2oModel = lookupOb2Rules(param, service);
			tob4oModel = lookupOb4Rules(param, service);
			tob5oModel = lookupOb5Rules(param, service);
			tobaoModel = lookupObaRules(param, service);
			tobcoModel = lookupObcRules(param, service);
			tobeoModel = lookupObeRules(param, service);
			tobvrModel = lookupObvRules(param, service);
			tobdoModel = lookupObdRules(param, service);
			tob8oModel = lookupOb8Rules(param, service);
			tob9oModel = lookupOb9Rules(param, service);
			tobqoModel = lookupObqRules(param, service);

			
			tobhoModel = lookupObhRules(param, service);
			tobioModel = lookupObiRules(param, service);
			tobjoModel = lookupObjRules(param, service);
			tobnoModel = lookupObnRules(param, service);
			tobpoModel = lookupObpRules(param, service);
			// rateOverrides = lookupRateOverrides(param, service);

			Collection<String> ob3Subsets = buildOb3Subsets();
			Collection<String> obbSubsets = buildObbSubsets();
			Collection<String> obfSubsets = buildObfSubsets();
			Collection<String> obgSubsets = buildObgSubsets();
			
			tobfoModel = lookupObfRules(param, service, obfSubsets);
			tobboModel = lookupObbRules(param, service, obbSubsets);
			tobgoModel = lookupObgRules(param, service, obgSubsets);
			tobxoModel = lookupObxRules(param, service);
			toc2oModel = lookupOc2Rules(getUserContext(),service);
			
			/*
			 * if (getSelect1()) setRulesLookupCommRatePercent(""); else if
			 * (getSelect2()) setRulesLookupCommRateElement("");
			 */
			
			if (rulesLookup.getSelectOverrideIndicator()) {
				tob3oModel = lookupOb3RulesRateOverride(param, service,
						ob3Subsets);

			} else
				tob3oModel = lookupOb3Rules(param, service, ob3Subsets);
			
			/* appointmentIndicator used to define the access of OBJ table */
			for (TobdoModel obdRule : (List<TobdoModel>) tobdoModel) {
				if (obdRule.getApptReqmtsInd() != null
						&& obdRule.getApptReqmtsInd().equalsIgnoreCase("1")) {
					appointmentIndicator = true;
					break;
				}
			}

			for (TobhoModel obhRule : (List<TobhoModel>) tobhoModel) {
				
				if ((obhRule.getIssueStateVr() != null
						&& obhRule.getIssueStateVr() != null
						&& obhRule.getResidentStateVr() != null
						&& obhRule.getAppSignStateVr() != null && obhRule
						.getPolDelStateVr() != null)
						&& (obhRule.getIssueStateVr().equalsIgnoreCase("Y") || obhRule
								.getResidentStateVr().equalsIgnoreCase("Y"))
						|| obhRule.getAppSignStateVr().equalsIgnoreCase("Y")
						|| obhRule.getPolDelStateVr().equalsIgnoreCase("Y")) {
					licenseValidIndicator = true;					
					break;
				}
			}

			for (TobhoModel obhRule : (List<TobhoModel>) tobhoModel) {
				if (obhRule.getTrainingVr() != null
						&& obhRule.getTrainingVr().equalsIgnoreCase("Y")) {
					trainingValidIndicator = true;
					break;
				}
			}

			for (TobhoModel obhRule : (List<TobhoModel>) tobhoModel) {
				if (obhRule.getFinraVr() != null
						&& obhRule.getFinraVr().equalsIgnoreCase("Y")) {
					finraValidIndicator = true;
					break;
				}
			}

			if (rulesLookup.getCommRateIndicator() != null && rulesLookup.getCommRateIndicator().equalsIgnoreCase("E")) {
				renderObaRulesTableModelRendered(true);
				renderOb8RulesTableModelRendered(false);
				renderObdRulesTableModelRendered(false);
				renderOb9RulesTableModelRendered(false);
				renderObcRulesTableModelRendered(false);
				renderOb3RulesTableModelRendered(false);
				renderOb2RulesTableModelRendered(false);
				renderObvRulesTableModelRendered(false);
				renderObbRulesTableModelRendered(false);
				renderObeRulesTableModelRendered(false);
				renderObqRulesTableModelRendered(false);
				renderOb4RulesTableModelRendered(false);
				renderOb5RulesTableModelRendered(false);
				renderObfRulesTableModelRendered(false);
				renderObgRulesTableModelRendered(false);
				renderObhRulesTableModelRendered(false);
				renderObiRulesTableModelRendered(false);
				renderObjRulesTableModelRendered(false);
				renderObxRulesTableModelRendered(false);
				renderOc2RulesTableModelRendered(false);

			}

			if (rulesLookup.getTrxType() != null) {
				String rulesLookupTrxType = rulesLookup.getTrxType();
				if ((rulesLookupTrxType.equalsIgnoreCase("EA")
						|| rulesLookupTrxType.equalsIgnoreCase("ER")
						|| rulesLookupTrxType.equalsIgnoreCase("NEA")
						|| rulesLookupTrxType.equalsIgnoreCase("RPEA")
						|| rulesLookupTrxType.equalsIgnoreCase("GS") 
						|| rulesLookupTrxType.equalsIgnoreCase("NGS")
						|| rulesLookupTrxType.equalsIgnoreCase("CHR")
						|| rulesLookupTrxType.equalsIgnoreCase("CPH")
						|| rulesLookupTrxType.equalsIgnoreCase("CPW"))
						|| ((rulesLookupTrxType.equalsIgnoreCase("NA")
								|| rulesLookupTrxType.equalsIgnoreCase("MA")
								|| rulesLookupTrxType.equalsIgnoreCase("ND")
								|| rulesLookupTrxType.equalsIgnoreCase("NF")
								|| rulesLookupTrxType.equalsIgnoreCase("RA")
								|| rulesLookupTrxType.equalsIgnoreCase("NP")
								|| rulesLookupTrxType.equalsIgnoreCase("NAI")
								|| rulesLookupTrxType.equalsIgnoreCase("NV")
								|| rulesLookupTrxType.equalsIgnoreCase("ME")
								|| rulesLookupTrxType.equalsIgnoreCase("ABC") || rulesLookupTrxType
								.equalsIgnoreCase("XA"))
								&& rulesLookup.getIntpremiumIndicator() != null && rulesLookup
								.getIntpremiumIndicator().equalsIgnoreCase("Y"))) {
					tobioIndicator = true;

				}

				if (rulesLookupTrxType.equalsIgnoreCase("EA")
						|| rulesLookupTrxType.equalsIgnoreCase("ER")
						|| rulesLookupTrxType.equalsIgnoreCase("NEA")
						|| rulesLookupTrxType.equalsIgnoreCase("RPEA")
						|| rulesLookupTrxType.equalsIgnoreCase("CHR")
						|| rulesLookupTrxType.equalsIgnoreCase("CPH")
						|| rulesLookupTrxType.equalsIgnoreCase("CPW")) {
					renderObaRulesTableModelRendered(true);
					renderOb8RulesTableModelRendered(true);
					renderObeRulesTableModelRendered(true);
					if (licenseValidIndicator)
						renderObdRulesTableModelRendered(true);
					else
						renderObdRulesTableModelRendered(false);
					if (finraValidIndicator)
						renderOb9RulesTableModelRendered(true);
					else
						renderOb9RulesTableModelRendered(false);
					renderObhRulesTableModelRendered(true);
					if (tobioIndicator)
						renderObiRulesTableModelRendered(true);
					else
						renderObiRulesTableModelRendered(false);
					if (appointmentIndicator)
						renderObjRulesTableModelRendered(true);
					else
						renderObjRulesTableModelRendered(false);
					renderObfRulesTableModelRendered(true);
					if (trainingValidIndicator)
						renderObgRulesTableModelRendered(true);
					else
						renderObgRulesTableModelRendered(false);
					renderObcRulesTableModelRendered(false);
					renderOb3RulesTableModelRendered(false);
					renderOb2RulesTableModelRendered(true);
					renderObvRulesTableModelRendered(false);
					renderObbRulesTableModelRendered(false);
					renderObqRulesTableModelRendered(false);
					renderOb4RulesTableModelRendered(false);
					renderOb5RulesTableModelRendered(false);
					renderObxRulesTableModelRendered(false);
					renderOc2RulesTableModelRendered(false);

				} else if (rulesLookupTrxType.equalsIgnoreCase("GS")
						|| rulesLookupTrxType.equalsIgnoreCase("NGS")) {
					renderOb8RulesTableModelRendered(true);
					renderObeRulesTableModelRendered(true);
					if (licenseValidIndicator)
						renderObdRulesTableModelRendered(true);
					else
						renderObdRulesTableModelRendered(false);
					if (finraValidIndicator)
						renderOb9RulesTableModelRendered(true);
					else
						renderOb9RulesTableModelRendered(false);

					renderObhRulesTableModelRendered(true);

					if (tobioIndicator)
						renderObiRulesTableModelRendered(true);
					else
						renderObiRulesTableModelRendered(false);
					if (appointmentIndicator)
						renderObjRulesTableModelRendered(true);
					else
						renderObjRulesTableModelRendered(false);
					renderObfRulesTableModelRendered(true);
					if (trainingValidIndicator)
						renderObgRulesTableModelRendered(true);
					else
						renderObgRulesTableModelRendered(false);
					renderObcRulesTableModelRendered(false);
					renderObaRulesTableModelRendered(false);
					renderOb3RulesTableModelRendered(false);
					renderOb2RulesTableModelRendered(true);
					renderObvRulesTableModelRendered(false);
					renderObbRulesTableModelRendered(false);
					renderObqRulesTableModelRendered(false);
					renderOb4RulesTableModelRendered(false);
					renderOb5RulesTableModelRendered(false);
					renderObxRulesTableModelRendered(false);
					renderOc2RulesTableModelRendered(false);
				}
				else if ((rulesLookupTrxType.equalsIgnoreCase("NA")
						|| rulesLookupTrxType.equalsIgnoreCase("MA")
						|| rulesLookupTrxType.equalsIgnoreCase("ND")
						|| rulesLookupTrxType.equalsIgnoreCase("NF")
						|| rulesLookupTrxType.equalsIgnoreCase("RA")
						|| rulesLookupTrxType.equalsIgnoreCase("NP")
						|| rulesLookupTrxType.equalsIgnoreCase("NAI")
						|| rulesLookupTrxType.equalsIgnoreCase("NV")
						|| rulesLookupTrxType.equalsIgnoreCase("ME")
						|| rulesLookupTrxType.equalsIgnoreCase("ABC") || rulesLookupTrxType
						.equalsIgnoreCase("XA"))
						&& rulesLookup.getTerminatedIndicator()){//terminated) {
					renderOb8RulesTableModelRendered(true);
					renderObcRulesTableModelRendered(true);
					renderObaRulesTableModelRendered(true);
					renderOb3RulesTableModelRendered(true);
					renderOb2RulesTableModelRendered(true);
					if (finraValidIndicator) {
						renderOb9RulesTableModelRendered(true);
					} else {
						renderOb9RulesTableModelRendered(false);
					}
					if (licenseValidIndicator) {
						renderObdRulesTableModelRendered(true);
					} else {
						renderObdRulesTableModelRendered(false);
					}
					renderObvRulesTableModelRendered(true);
					renderObhRulesTableModelRendered(true);
					if (appointmentIndicator)
						renderObjRulesTableModelRendered(true);
					else
						renderObjRulesTableModelRendered(false);
					if (tobioIndicator)
						renderObiRulesTableModelRendered(true);
					else
						renderObiRulesTableModelRendered(false);
					renderObfRulesTableModelRendered(true);
					if (trainingValidIndicator)
						renderObgRulesTableModelRendered(true);
					else
						renderObgRulesTableModelRendered(false);
					renderObbRulesTableModelRendered(false);
					renderObeRulesTableModelRendered(false);
					renderObqRulesTableModelRendered(true);
					renderOb4RulesTableModelRendered(false);
					renderOb5RulesTableModelRendered(false);
					//if (rulesLookupTrxType.equalsIgnoreCase("ABC")) 
						//renderObeRulesTableModelRendered(true);
					renderObhRulesTableModelRendered(true);
						if (appointmentIndicator)
							renderObjRulesTableModelRendered(true);
						else
							renderObjRulesTableModelRendered(false);
						if (tobioIndicator)
							renderObiRulesTableModelRendered(true);
						else
							renderObiRulesTableModelRendered(false);
						renderObfRulesTableModelRendered(true);
						renderObgRulesTableModelRendered(true);
						renderObxRulesTableModelRendered(false);
						renderOc2RulesTableModelRendered(true);

					} else if (rulesLookupTrxType.equalsIgnoreCase("NA")
							|| rulesLookupTrxType.equalsIgnoreCase("MA")
							|| rulesLookupTrxType.equalsIgnoreCase("ND")
							|| rulesLookupTrxType.equalsIgnoreCase("NF")
							|| rulesLookupTrxType.equalsIgnoreCase("RA")
							|| rulesLookupTrxType.equalsIgnoreCase("NP")
							|| rulesLookupTrxType.equalsIgnoreCase("NAI")
							|| rulesLookupTrxType.equalsIgnoreCase("NV")
							|| rulesLookupTrxType.equalsIgnoreCase("ME")
							|| rulesLookupTrxType.equalsIgnoreCase("ABC")
							|| rulesLookupTrxType.equalsIgnoreCase("XA")) {

						renderOb8RulesTableModelRendered(true);
						renderObcRulesTableModelRendered(true);
						renderObaRulesTableModelRendered(true);
						renderOb3RulesTableModelRendered(true);
						renderOb2RulesTableModelRendered(true);
						if (finraValidIndicator)
							renderOb9RulesTableModelRendered(true);
						else
							renderOb9RulesTableModelRendered(false);
						if (licenseValidIndicator)
							renderObdRulesTableModelRendered(true);
						else
							renderObdRulesTableModelRendered(false);
						renderObhRulesTableModelRendered(true);
						if (appointmentIndicator)
							renderObjRulesTableModelRendered(true);
						else
							renderObjRulesTableModelRendered(false);
						if (tobioIndicator)
							renderObiRulesTableModelRendered(true);
						else
							renderObiRulesTableModelRendered(false);
						renderObfRulesTableModelRendered(true);
						if (trainingValidIndicator)
							renderObgRulesTableModelRendered(true);
						else
							renderObgRulesTableModelRendered(false);
						renderObvRulesTableModelRendered(false);
						renderObbRulesTableModelRendered(false);
						renderObeRulesTableModelRendered(false);
						renderObqRulesTableModelRendered(true);
						renderOb4RulesTableModelRendered(false);
						renderOb5RulesTableModelRendered(false);
						renderObxRulesTableModelRendered(false);
						//if (rulesLookupTrxType.equalsIgnoreCase("ABC"))
						//	renderObeRulesTableModelRendered(true);
						renderObhRulesTableModelRendered(true);
						renderOc2RulesTableModelRendered(true);
						if (appointmentIndicator)
							renderObjRulesTableModelRendered(true);
						else
							renderObjRulesTableModelRendered(false);
						if (tobioIndicator)
							renderObiRulesTableModelRendered(true);
						else
							renderObiRulesTableModelRendered(false);
						renderObfRulesTableModelRendered(true);
						if (trainingValidIndicator)
							renderObgRulesTableModelRendered(true);
						else
							renderObgRulesTableModelRendered(false);

					} else if (rulesLookupTrxType.equalsIgnoreCase("AA")
							|| rulesLookupTrxType.equalsIgnoreCase("FA") || 
							   rulesLookupTrxType.equalsIgnoreCase("NAA")){
					
						renderOb2RulesTableModelRendered(true);
						renderObaRulesTableModelRendered(true);
						renderObcRulesTableModelRendered(true);
						renderOb3RulesTableModelRendered(true);
						renderOb8RulesTableModelRendered(true);
						renderObqRulesTableModelRendered(true);
						renderOb4RulesTableModelRendered(true);
						renderObhRulesTableModelRendered(true);
						if (finraValidIndicator)
							renderOb9RulesTableModelRendered(true);
						else
							renderOb9RulesTableModelRendered(false);
						if (licenseValidIndicator)
							renderObdRulesTableModelRendered(true);
						else
							renderObdRulesTableModelRendered(false);
						if (appointmentIndicator)
							renderObjRulesTableModelRendered(true);
						else
							renderObjRulesTableModelRendered(false);
						if (tobioIndicator)
							renderObiRulesTableModelRendered(true);
						else
							renderObiRulesTableModelRendered(false);
						renderObfRulesTableModelRendered(true);
						if (trainingValidIndicator)
							renderObgRulesTableModelRendered(true);
						else
							renderObgRulesTableModelRendered(false);
						renderObvRulesTableModelRendered(false);
						renderOb5RulesTableModelRendered(false);
						renderObbRulesTableModelRendered(false);
						renderObeRulesTableModelRendered(false);
						renderObxRulesTableModelRendered(false);
						renderOc2RulesTableModelRendered(true);
					}

					else if (rulesLookupTrxType.equalsIgnoreCase("TB")
							|| rulesLookupTrxType.equalsIgnoreCase("TL")
							|| rulesLookupTrxType.equalsIgnoreCase("TQ")
							|| rulesLookupTrxType.equalsIgnoreCase("TY")
							|| rulesLookupTrxType.equalsIgnoreCase("TZ")
							|| rulesLookupTrxType.equalsIgnoreCase("PA")
							|| rulesLookupTrxType.equalsIgnoreCase("QA")
							|| rulesLookupTrxType.equalsIgnoreCase("PHF")
							|| rulesLookupTrxType.equalsIgnoreCase("PJ")
							|| rulesLookupTrxType.equalsIgnoreCase("NQA")
							|| rulesLookupTrxType.equalsIgnoreCase("TA")) {
					
						renderObbRulesTableModelRendered(false);
						renderOb4RulesTableModelRendered(false);
						renderObeRulesTableModelRendered(false);
						renderObvRulesTableModelRendered(false);
						renderObxRulesTableModelRendered(true);
						renderOc2RulesTableModelRendered(true);
					}
					else if (rulesLookupTrxType.equalsIgnoreCase("LBI")
						|| rulesLookupTrxType.equalsIgnoreCase("LCI")) {
						renderObqRulesTableModelRendered(false);
						renderObbRulesTableModelRendered(false);
						renderOb4RulesTableModelRendered(false);
						renderOb5RulesTableModelRendered(false);
						renderObeRulesTableModelRendered(false);
						renderObvRulesTableModelRendered(false);
						renderObxRulesTableModelRendered(false);
						renderOc2RulesTableModelRendered(false);
					} else if(rulesLookupTrxType.equalsIgnoreCase("ALL")) {
						renderOb2RulesTableModelRendered(true);
						renderOb3RulesTableModelRendered(true);
						renderOb4RulesTableModelRendered(true);
						renderOb5RulesTableModelRendered(true);
						renderOb8RulesTableModelRendered(true);
						renderOb9RulesTableModelRendered(true);
						renderObaRulesTableModelRendered(true);
						renderObbRulesTableModelRendered(true);
						renderObcRulesTableModelRendered(true);
						renderObdRulesTableModelRendered(true);
						renderObeRulesTableModelRendered(true);
						renderObfRulesTableModelRendered(true);
						renderObgRulesTableModelRendered(true);
						renderObhRulesTableModelRendered(true);
						renderObiRulesTableModelRendered(true);
						renderObjRulesTableModelRendered(true);
						renderObqRulesTableModelRendered(true);
						renderObvRulesTableModelRendered(true);
						renderObxRulesTableModelRendered(true);
						renderOc2RulesTableModelRendered(true);
					  }
		           }
					if (rulesLookup.getReferralfeeIndicator()) {
						
						renderObqRulesTableModelRendered(false);
						renderObdRulesTableModelRendered(false);
						renderOb9RulesTableModelRendered(false);
						renderObfRulesTableModelRendered(false);
						renderObgRulesTableModelRendered(false);
						renderObhRulesTableModelRendered(false);
						renderObiRulesTableModelRendered(false);
						renderObjRulesTableModelRendered(false);
						renderObhRulesTableModelRendered(false);
					}
					
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
			throw e;
		}
	}
	
	private Collection<String> buildObgSubsets() {
		Set<String> obgSubsets = new HashSet<String>();

		for (TobpoModel obpRule : (List<TobpoModel>) tobpoModel) {
			obgSubsets.add(obpRule.getCoursePointer1());
			obgSubsets.add(obpRule.getCoursePointer2());
			obgSubsets.add(obpRule.getCoursePointer3());
			obgSubsets.add(obpRule.getCoursePointer4());
			obgSubsets.add(obpRule.getCoursePointer5());
		}
		obgSubsets.remove("");
		return obgSubsets;
	}


	private List<TobpoModel> lookupObpRules(ServiceParam param,
			CompensationRuleLookupService service) {
		TobpoModel input = (TobpoModel) getBean("tobpoModel");
		List<TobpoModel> results = null;

		input.setCompanyCode("TCC");
		input.setStateCode(rulesLookup.getIssueState());
		input.setEffectiveDate(rulesLookup.getEffDate());
		input.setUserArea(rulesLookup.getUserArea());
		input.setPlanCode(rulesLookup.getPlanCode());
		try {
			results = service.lookupObpRules(param, input);
		} catch (BusinessException e) {
			FacesUtils.addErrorMessages(e);
			e.printStackTrace();
		}

		if (results == null)
			return new ArrayList<TobpoModel>();
		else
			return results;
	}


	private List<TobnoModel> lookupObnRules(ServiceParam param,
			CompensationRuleLookupService service) {
		TobnoModel input = (TobnoModel) getBean("tobnoModel");
		List<TobnoModel> results = null;

		input.setCompanyCode("TCC");
		input.setStateCode(rulesLookup.getIssueState());
		input.setEffectiveDate(rulesLookup.getEffDate());
		input.setUserArea(rulesLookup.getUserArea());

		try {
			results = service.lookupObnRules(param, input);
		} catch (BusinessException e) {
			FacesUtils.addErrorMessages(e);
			e.printStackTrace();
		}

		if (results == null)
			return new ArrayList<TobnoModel>();
		else
			return results;
	}


	/**
	 * @return A flag indicating whether there is a message associated with
	 *         table TOB4O.
	 */
	public boolean isOb4RulesTableMessageFound() {
		ob4RulesTableMessageFound = StringUtils.hasText(ob4RulesMessage);
		return ob4RulesTableMessageFound;
	}

	/**
	 * @param ob4RulesTableMessageFound the ob4RulesTableMessageFound to set
	 */
	public void setOb4RulesTableMessageFound(boolean ob4RulesTableMessageFound) {
		this.ob4RulesTableMessageFound = ob4RulesTableMessageFound;
	}


	/**
	 * @return A flag indicating whether there is a message associated with
	 *         table TOB3O.
	 */
	public boolean isOb3RulesTableMessageFound() {
		return StringUtils.hasText(ob3RulesMessage);
	}

	/**
	 * @return A flag indicating whether there is a message associated with
	 *         table TOB2O.
	 */
	public boolean isOb2RulesTableMessageFound() {
		return StringUtils.hasText(ob2RulesMessage);
	}

	/**
	 * @return An instance of <code>CompensationRuleLookupService</code>.
	 */
	private CompensationRuleLookupService getCompensationRuleLookupService() {
		CompensationRuleLookupService service = (CompensationRuleLookupService) getService("compensationRuleLookupService");
		return service;
	}
	/**
	 * @return A list of business rules in the table TOB2O, matching user input
	 *         in Rules Lookup Input modal dialog.
	 */

	private List<Tob2oModel> lookupOb2Rules(ServiceParam param,
			CompensationRuleLookupService service) {
		Tob2oModel input = (Tob2oModel) getBean("tob2oModel");
		List<Tob2oModel> results = null;

		input.setCompanyCode(rulesLookup.getCompanyCode());

		if (rulesLookup.getProductCode().length() > 0)
			input.setVariationCode1(rulesLookup.getProductCode()
					.substring(0, 1));
		if (rulesLookup.getProductCode().length() > 1)
			input.setVariationCode2(rulesLookup.getProductCode().substring(1));

		input.setBaseCovPlanCd(rulesLookup.getPlanCode());
		input.setContractType(rulesLookup.getContractsType());

		if (rulesLookup.getLevelInd() != null
				&& !rulesLookup.getLevelInd().trim().equalsIgnoreCase(""))
			input.setLevelIndicator(new Integer(Integer.parseInt(rulesLookup
					.getLevelInd())));
		// else
		// input.setLevelIndicator(new Integer(99));

		input.setCommOption(rulesLookup.getCommOption());
		input.setAgentRoleCode(rulesLookup.getRole());
		input.setIssueState(rulesLookup.getIssueState());
		input.setEffectiveDate(rulesLookup.getEffDate());
		input.setUserArea(rulesLookup.getUserArea());

		try {
			results = service.lookupOb2Rules(param, input);
		} catch (BusinessException e) {
			FacesUtils.addErrorMessages(e);
			e.printStackTrace();
		}

		if (results == null)
			return new ArrayList<Tob2oModel>();
		else
			return results;
	}

	/**
	 * @return A list of business rules in the table TOB3O, matching user input
	 *         in Rules Lookup Input modal dialog.
	 */

	private List<Tob3oModel> lookupOb3Rules(ServiceParam param,
			CompensationRuleLookupService service, Collection<String> ob3Subsets) {
		Tob3oModel input = (Tob3oModel) getBean("tob3oModel");
		List<Tob3oModel> results = null;

		input.setCompanyCode(rulesLookup.getCompanyCode());
		input.setEffectiveDate(rulesLookup.getEffDate());
		input.getTableSubsetList().addAll(ob3Subsets);
		input.setStatCompCode(rulesLookup.getStatutoryCompanyCode());
		if (rulesLookup.getNumOfLives() != null
				&& !rulesLookup.getNumOfLives().trim().equalsIgnoreCase(""))
			input.setNumberOfLives(Integer
					.parseInt(rulesLookup.getNumOfLives()));

		if (rulesLookup.getIssueAge() != null
				&& !rulesLookup.getIssueAge().trim().equalsIgnoreCase(""))
			input.setIssueAge(new Integer(Integer.parseInt(rulesLookup
					.getIssueAge())));
		// else
		// input.setIssueAge(new Integer(999));
		// input.setLevelIndicator(new
		// Integer(Integer.parseInt(rulesLookupLevelInd)));
		if (rulesLookup.getDuration() != null
				&& !rulesLookup.getDuration().trim().equalsIgnoreCase(""))
			input.setDuration(Integer.parseInt(rulesLookup.getDuration()));
		input.setBusinessType(rulesLookup.getBusinessType());
		input.setInsuredSex(rulesLookup.getSexCode());
		input.setTrxType(rulesLookup.getTrxType());
		input.setPremiumClassCode(rulesLookup.getPremClassCode());
		input.setSpecialClassCode(rulesLookup.getSpecialClassCode());
		if (rulesLookup.getFundNumber() != null && !rulesLookup.getFundNumber().equalsIgnoreCase("")) {
			input.setFundNumber(rulesLookup.getFundNumber());
		}else
			input.setFundNumber("999");
		
		input.setCommRteVarCdes(rulesLookup.getCommRateVarCode());
		input.setCcpaAmount(rulesLookup.getLookccpa());
		input.setUserArea(rulesLookup.getUserArea());

		try {
			results = service.lookupOb3Rules(param, input);
		} catch (BusinessException e) {
			FacesUtils.addErrorMessages(e);
			e.printStackTrace();
		}

		if (results == null)
			return new ArrayList<Tob3oModel>();
		else
			return results;
	}

	/**
	 * @return A list of business rules in the table TOB3O, matching user input
	 *         in Rules Lookup Input modal dialog.
	 */

	private List<Tob3oModel> lookupOb3RulesRateOverride(ServiceParam param,
			CompensationRuleLookupService service, Collection<String> ob3Subsets) {
		Tob3oModel input = (Tob3oModel) getBean("tob3oModel");
		List<Tob3oModel> results = null;

		input.setCompanyCode(rulesLookup.getCompanyCode());
		input.setEffectiveDate(rulesLookup.getEffDate());
		if(rulesLookup.getCommRateElement() != null)
			ob3Subsets.add(rulesLookup.getCommRateElement().toUpperCase());
		
		input.getTableSubsetList().addAll(ob3Subsets);
		// input.setTableSubset(rulesLookupCommRateElement);
		input.setUserArea(rulesLookup.getUserArea());

		try {
			results = service.lookupRateoverrideOb3Rules(param, input);
		} catch (BusinessException e) {
			FacesUtils.addErrorMessages(e);
			e.printStackTrace();
		}

		if (results == null)
			return new ArrayList<Tob3oModel>();
		else
			return results;
	}

	/**
	 * @return A list of business rules in the table TOB4O, matching user input
	 *         in Rules Lookup Input modal dialog.
	 */

	private List<Tob4oModel> lookupOb4Rules(ServiceParam param,
			CompensationRuleLookupService service) {
		Tob4oModel input = (Tob4oModel) getBean("tob4oModel");
		List<Tob4oModel> results = null;

		input.setCompanyCode(rulesLookup.getCompanyCode());

		if (rulesLookup.getProductCode().length() > 0)
			input.setVariationCode1(rulesLookup.getProductCode()
					.substring(0, 1));
		if (rulesLookup.getProductCode().length() > 1)
			input.setVariationCode2(rulesLookup.getProductCode().substring(1));

		input.setAdvPlanCode(rulesLookup.getAdvancePlanCode());
		input.setEffectiveDate(rulesLookup.getEffDate());
		input.setCovPlanCode(rulesLookup.getPlanCode());
		if (rulesLookup.getLevelInd() != null
				&& !rulesLookup.getLevelInd().trim().equalsIgnoreCase(""))
			input.setLevelCode(new Integer(Integer.parseInt(rulesLookup
					.getLevelInd())));
		// else
		// input.setLevelCode(new Integer(99));
		input.setTrxType(rulesLookup.getAdvTrx());
		if (rulesLookup.getDuration() != null
				&& !rulesLookup.getDuration().trim().equalsIgnoreCase(""))
			input.setDuration(Integer.parseInt(rulesLookup.getDuration()));
		input.setAgentRoleCode(rulesLookup.getRole());
		input.setUserArea(rulesLookup.getUserArea());

		try {
			results = service.lookupOb4Rules(param, input);
		} catch (BusinessException e) {
			FacesUtils.addErrorMessages(e);
			e.printStackTrace();
		}

		if (results == null)
			return new ArrayList<Tob4oModel>();
		else
			return results;
	}

	/**
	 * @return A list of business rules in the table TOB5O, matching user input
	 *         in Rules Lookup Input modal dialog.
	 */
	private List<Tob5oModel> lookupOb5Rules(ServiceParam param,
			CompensationRuleLookupService service) {
		Tob5oModel input = (Tob5oModel) getBean("tob5oModel");
		List<Tob5oModel> results = null;

		input.setCompanyCode(rulesLookup.getCompanyCode());

		if (rulesLookup.getProductCode().length() > 0)
			input.setVariationCode1(rulesLookup.getProductCode()
					.substring(0, 1));
		if (rulesLookup.getProductCode().length() > 1)
			input.setVariationCode2(rulesLookup.getProductCode().substring(1));

		input.setBaseCovPlanCd(rulesLookup.getPlanCode());
		input.setContractType(rulesLookup.getContractsType());
		if (rulesLookup.getLevelInd() != null
				&& !rulesLookup.getLevelInd().trim().equalsIgnoreCase(""))
			input.setLevelIndicator(new Integer(Integer.parseInt(rulesLookup
					.getLevelInd())));
		// else
		// input.setLevelIndicator(new Integer(99));
		input.setEffectiveDate(rulesLookup.getEffDate());
		input.setTrxCode(rulesLookup.getTrxType());
		if (rulesLookup.getIssueAge() != null
				&& !rulesLookup.getIssueAge().trim().equalsIgnoreCase(""))
			input.setIssueAge(new Integer(Integer.parseInt(rulesLookup
					.getIssueAge())));
		// else
		// input.setIssueAge(new Integer(999));
		if (rulesLookup.getDuration() != null
				&& !rulesLookup.getDuration().trim().equalsIgnoreCase(""))
			input.setDuration(Integer.parseInt(rulesLookup.getDuration()));
		input.setUserArea(rulesLookup.getUserArea());

		try {
			results = service.lookupOb5Rules(param, input);
		} catch (BusinessException e) {
			FacesUtils.addErrorMessages(e);
			e.printStackTrace();
		}

		if (results == null)
			return new ArrayList<Tob5oModel>();
		else
			return results;
	}

	/**
	 * @return A list of business rules in the table TOBAO, matching user input
	 *         in Rules Lookup Input modal dialog.
	 */
	private List<TobaoModel> lookupObaRules(ServiceParam param,
			CompensationRuleLookupService service) {
		TobaoModel input = (TobaoModel) getBean("tobaoModel");
		List<TobaoModel> results = null;

		input.setCompanyCode(getCompanyCodeSelection());

		if (rulesLookup.getProductCode().length() > 0)
			input.setVariationCode1(rulesLookup.getProductCode()
					.substring(0, 1));
		if (rulesLookup.getProductCode().length() > 1)
			input.setVariationCode2(rulesLookup.getProductCode().substring(1));

		input.setBasePlanCode(rulesLookup.getPlanCode());
		input.setEffectiveDate(rulesLookup.getEffDate());
		input.setUserArea(rulesLookup.getUserArea());

		try {
			results = service.lookupObaRules(param, input);
		} catch (BusinessException e) {
			FacesUtils.addErrorMessages(e);
			e.printStackTrace();
		}

		if (results == null)
			return new ArrayList<TobaoModel>();
		else
			return results;
	}

	/**
	 * @return A list of business rules in the table TOBCO, matching user input
	 *         in Rules Lookup Input modal dialog.
	 */
	private List<TobcoModel> lookupObcRules(ServiceParam param,
			CompensationRuleLookupService service) {
		TobcoModel input = (TobcoModel) getBean("tobcoModel");
		List<TobcoModel> results = null;

		input.setCompanyCode(getCompanyCodeSelection());

		if (rulesLookup.getProductCode().length() > 0)
			input.setVariationCode1(rulesLookup.getProductCode()
					.substring(0, 1));
		if (rulesLookup.getProductCode().length() > 1)
			input.setVariationCode2(rulesLookup.getProductCode().substring(1));

		input.setBaseCovPlanCd(rulesLookup.getPlanCode());
		input.setContractType(rulesLookup.getContractsType());
		if (rulesLookup.getLevelInd() != null
				&& !rulesLookup.getLevelInd().trim().equalsIgnoreCase(""))
			input.setLevelIndicator(new Integer(Integer.parseInt(rulesLookup
					.getLevelInd())));
		// else
		// input.setLevelIndicator(new Integer(99));
		input.setCommOption(getCommissionOptionSelection());
		input.setAgentRoleCode(getRoleSelection());
		input.setIssueState(rulesLookup.getIssueState());
		input.setEffectiveDate(rulesLookup.getEffDate());
		input.setUserArea(rulesLookup.getUserArea());

		try {
			results = service.lookupObcRules(param, input);
		} catch (BusinessException e) {
			FacesUtils.addErrorMessages(e);
			e.printStackTrace();
		}

		if (results == null)
			return new ArrayList<TobcoModel>();
		else
			return results;
	}

	/**
	 * @return A list of business rules in the table TOBEO, matching user input
	 *         in Rules Lookup Input modal dialog.
	 */
	private List<TobeoModel> lookupObeRules(ServiceParam param,
			CompensationRuleLookupService service) {
		TobeoModel input = (TobeoModel) getBean("tobeoModel");
		List<TobeoModel> results = null;

		input.setCompanyCode(getCompanyCodeSelection());

		if (rulesLookup.getProductCode().length() > 0)
			input.setVariationCode1(rulesLookup.getProductCode()
					.substring(0, 1));
		if (rulesLookup.getProductCode().length() > 1)
			input.setVariationCode2(rulesLookup.getProductCode().substring(1));
		input.setStatCoCode(rulesLookup.getStatutoryCompanyCode());
		input.setCovPlanCode(rulesLookup.getPlanCode());
		input.setEffectiveDate(rulesLookup.getEffDate());
		input.setCommOption(getCommissionOptionSelection());
		input.setUserArea(rulesLookup.getUserArea());

		try {
			results = service.lookupObeRules(param, input);
		} catch (BusinessException e) {
			FacesUtils.addErrorMessages(e);
			e.printStackTrace();
		}

		if (results == null)
			return new ArrayList<TobeoModel>();
		else
			return results;
	}

	/**
	 * @return A list of business rules in the table TOBVR, matching user input
	 *         in Rules Lookup Input modal dialog.
	 */
	private List<TobvrModel> lookupObvRules(ServiceParam param,
			CompensationRuleLookupService service) {
		TobvrModel input = (TobvrModel) getBean("tobvrModel");
		List<TobvrModel> results = null;

		input.setCompanyCode(getCompanyCodeSelection());

		if (rulesLookup.getProductCode().length() > 0)
			input.setVariationCode1(rulesLookup.getProductCode()
					.substring(0, 1));
		if (rulesLookup.getProductCode().length() > 1)
			input.setVariationCode2(rulesLookup.getProductCode().substring(1));

		input.setPlanCode(rulesLookup.getPlanCode());
		input.setContractType(rulesLookup.getContractsType());

		DecimalFormat formatter = new DecimalFormat("00");
		if (rulesLookup.getLevelInd() != null
				&& !rulesLookup.getLevelInd().trim().equalsIgnoreCase(""))
			input.setLevel(formatter.format(Integer.parseInt(rulesLookup
					.getLevelInd())));
		// else
		// input.setLevel(formatter.format(new Integer(99)));

		input.setRole(getRoleSelection());
		input.setEffectiveDate(rulesLookup.getEffDate());
		input.setUserArea(rulesLookup.getUserArea());
		input.setTermReason(rulesLookup.getTermReason());
		input.setPayType(rulesLookup.getPayType());
		input.setLob(rulesLookup.getLobCode());
		if (rulesLookup.getDurationOfService() != null
				&& !rulesLookup.getDurationOfService().trim().equalsIgnoreCase(""))
			input.setDurOfService(Integer.parseInt(rulesLookup
					.getDurationOfService()));
		input.setStatutoryCompany(rulesLookup.getStatutoryCompanyCode());

		try {
			results = service.lookupObvRules(param, input);
		} catch (BusinessException e) {
			FacesUtils.addErrorMessages(e);
			e.printStackTrace();
		}

		if (results == null)
			return new ArrayList<TobvrModel>();
		else
			return results;
	}

	/**
	 * @return A list of business rules in the table TOBDO, matching user input
	 *         in Rules Lookup Input modal dialog.
	 */
	private List<TobdoModel> lookupObdRules(ServiceParam param,
			CompensationRuleLookupService service) {
		TobdoModel input = (TobdoModel) getBean("tobdoModel");
		List<TobdoModel> results = null;

		//input.setCompanyCode(getCompanyCodeSelection());

		// if (rulesLookup.getProductCode().length() > 0)
		// input.setVariationCode1(rulesLookup.getProductCode().substring(0,
		// 1));
		// if (rulesLookup.getProductCode().length() > 1)
		// input.setVariationCode2(rulesLookup.getProductCode().substring(1));

		input.setStateCode(rulesLookup.getIssueState());

		input.setPayNameCode(rulesLookup.getPaynameType());

		input.setEffectiveDate(rulesLookup.getEffDate());
		input.setUserArea(rulesLookup.getUserArea());
		input.setCompanyCode("TCC");
		try {
			results = service.lookupObdRules(param, input);
		} catch (BusinessException e) {
			FacesUtils.addErrorMessages(e);
			e.printStackTrace();
		}

		if (results == null)
			return new ArrayList<TobdoModel>();
		else
			return results;
	}

	/**
	 * @return A list of business rules in the table TOB8O, matching user input
	 *         in Rules Lookup Input modal dialog.
	 */

	private List<Tob8oModel> lookupOb8Rules(ServiceParam param,
			CompensationRuleLookupService service) {
		Tob8oModel input = (Tob8oModel) getBean("tob8oModel");
		List<Tob8oModel> results = null;

		input.setCompanyCode(getCompanyCodeSelection());
		input.setStateCode(rulesLookup.getIssueState());

		if (rulesLookup.getProductCode().length() > 0)
			input.setVariationCode1(rulesLookup.getProductCode()
					.substring(0, 1));
		if (rulesLookup.getProductCode().length() > 1)
			input.setVariationCode2(rulesLookup.getProductCode().substring(1));

		input.setPlanCode(rulesLookup.getPlanCode());
		input.setEffectiveDate(rulesLookup.getEffDate());
		input.setUserArea(rulesLookup.getUserArea());
		input.setCompanyCode("TCC");
		try {
			results = service.lookupOb8Rules(param, input);
		} catch (BusinessException e) {
			FacesUtils.addErrorMessages(e);
			e.printStackTrace();
		}

		if (results == null)
			return new ArrayList<Tob8oModel>();
		else
			return results;
	}

	/**
	 * @return A list of business rules in the table TOB9O, matching user input
	 *         in Rules Lookup Input modal dialog.
	 */

	private List<Tob9oModel> lookupOb9Rules(ServiceParam param,
			CompensationRuleLookupService service) {
		Tob9oModel input = (Tob9oModel) getBean("tob9oModel");
		List<Tob9oModel> results = null;

		input.setCompanyCode(getCompanyCodeSelection());
		input.setStateCode(rulesLookup.getIssueState());

		if (rulesLookup.getProductCode().length() > 0)
			input.setVariationCode1(rulesLookup.getProductCode()
					.substring(0, 1));
		if (rulesLookup.getProductCode().length() > 1)
			input.setVariationCode2(rulesLookup.getProductCode().substring(1));

		//input.setCovPlanCode(rulesLookup.getCoveragePlanCode());
		input.setCovPlanCode(rulesLookup.getPlanCode());
		input.setEffectiveDate(rulesLookup.getEffDate());
		input.setUserArea(rulesLookup.getUserArea());
		input.setCompanyCode("TCC");
		try {
			results = service.lookupOb9Rules(param, input);
		} catch (BusinessException e) {
			FacesUtils.addErrorMessages(e);
			e.printStackTrace();
		}

		if (results == null)
			return new ArrayList<Tob9oModel>();
		else
			return results;
	}

	/**
	 * @return A list of business rules in the table TOBQO, matching user input
	 *         in Rules Lookup Input modal dialog.
	 */

	private List<TobqoModel> lookupObqRules(ServiceParam param,
			CompensationRuleLookupService service) {
		TobqoModel input = (TobqoModel) getBean("tobqoModel");
		List<TobqoModel> results = null;

		input.setCompanyCode(getCompanyCodeSelection());

		if (rulesLookup.getProductCode().length() > 0)
			input.setVariationCode1(rulesLookup.getProductCode()
					.substring(0, 1));
		if (rulesLookup.getProductCode().length() > 1)
			input.setVariationCode2(rulesLookup.getProductCode().substring(1));

		input.setTrxType(rulesLookup.getTrxType());
		input.setPayCode(rulesLookup.getPayCode());
		if (rulesLookup.getDuration() != null
				&& !rulesLookup.getDuration().trim().equalsIgnoreCase(""))
			input.setDuration(Integer.parseInt(rulesLookup.getDuration()));
		input.setAgentRoleCode(rulesLookup.getRole());
		if (rulesLookup.getLevelInd() != null
				&& !rulesLookup.getLevelInd().trim().equalsIgnoreCase(""))
			input
					.setLevelIndicator(Integer.parseInt(rulesLookup
							.getLevelInd()));
		// else
		// input.setLevelIndicator(new Integer(99));
		input.setPremiumCategory(rulesLookup.getPremiumCategory());
		input.setEffectiveDate(rulesLookup.getEffDate());
		input.setUserArea(rulesLookup.getUserArea());

		try {
			results = service.lookupObqRules(param, input);
		} catch (BusinessException e) {
			FacesUtils.addErrorMessages(e);
			e.printStackTrace();
		}

		if (results == null)
			return new ArrayList<TobqoModel>();
		else
			return results;
	}

	/**
	 * @return A list of business rules in the table TOBBO, matching user input
	 *         in Rules Lookup Input modal dialog.
	 */
	private List<TobboModel> lookupObbRules(ServiceParam param,
			CompensationRuleLookupService service, Collection<String> obbSubsets) {
		TobboModel input = (TobboModel) getBean("tobboModel");
		List<TobboModel> results = null;

		input.setCompanyCode(getCompanyCodeSelection());
		input.getTableSubsetList().addAll(obbSubsets);

		if (rulesLookup.getProductCode().length() > 0)
			input.setVariationCode1(rulesLookup.getProductCode()
					.substring(0, 1));
		if (rulesLookup.getProductCode().length() > 1)
			input.setVariationCode2(rulesLookup.getProductCode().substring(1));

		input.setBasePlanCode(rulesLookup.getPlanCode());
		input.setCoveragePlanCd(rulesLookup.getCoveragePlanCode());

		input.setEffectiveDate(rulesLookup.getEffDate());
		input.setUserArea(rulesLookup.getUserArea());

		try {
			results = service.lookupObbRules(param, input);
		} catch (BusinessException e) {
			FacesUtils.addErrorMessages(e);
			e.printStackTrace();
		}

		if (results == null)
			return new ArrayList<TobboModel>();
		else
			return results;
	}

	/**
	 * @return A list of business rules in the table TOBBO, matching user input
	 *         in Rules Lookup Input modal dialog.
	 */
	private List<TobfoModel> lookupObfRules(ServiceParam param,
			CompensationRuleLookupService service, Collection<String> obfSubsets) {
		TobfoModel input = (TobfoModel) getBean("tobfoModel");
		List<TobfoModel> results = null;

		//input.setCompanyCode(getCompanyCodeSelection());
		input.setCompanyCode("TCC");
		input.setStateCode(rulesLookup.getIssueState());
		input.getTableSubsetList().addAll(obfSubsets);
		input.setEffectiveDate(rulesLookup.getEffDate());
		input.setLicenseLoa(rulesLookup.getLobCode());

		try {
			results = service.lookupObfRules(param, input);
		} catch (BusinessException e) {
			FacesUtils.addErrorMessages(e);
			e.printStackTrace();
		}

		if (results == null)
			return new ArrayList<TobfoModel>();
		else
			return results;
	}

	/**
	 * @return A list of business rules in the table TOBGO, matching user input
	 *         in Rules Lookup Input modal dialog.
	 */
	private List<TobgoModel> lookupObgRules(ServiceParam param,
			CompensationRuleLookupService service, Collection<String> obgSubsets) {
		TobgoModel input = (TobgoModel) getBean("tobgoModel");
		List<TobgoModel> results = null;

		input.setCompanyCode("TCC");
		input.setStateCode(rulesLookup.getIssueState());
		input.setEffectiveDate(rulesLookup.getEffDate());
		input.getTableSubsetList().addAll(obgSubsets);


		try {
			results = service.lookupObgRules(param, input);
		} catch (BusinessException e) {
			FacesUtils.addErrorMessages(e);
			e.printStackTrace();
		}

		if (results == null)
			return new ArrayList<TobgoModel>();
		else
			return results;
	}

	/**
	 * @return A list of business rules in the table TOBHO, matching user input
	 *         in Rules Lookup Input modal dialog.
	 */
	private List<TobhoModel> lookupObhRules(ServiceParam param,
			CompensationRuleLookupService service) {
		TobhoModel input = (TobhoModel) getBean("tobhoModel");
		List<TobhoModel> results = null;

		input.setCompanyCode("TCC");
		input.setStatCompanyCode(rulesLookup.getStatutoryCompanyCode());
		input.setIssueState(rulesLookup.getIssueState());

		if (rulesLookup.getProductCode().length() > 0)
			input.setVariationCode1(rulesLookup.getProductCode()
					.substring(0, 1));
		if (rulesLookup.getProductCode().length() > 1)
			input.setVariationCode2(rulesLookup.getProductCode().substring(1));

		input.setPlanCode(rulesLookup.getPlanCode());
		input.setBusinessEvent(rulesLookup.getTrxType());
		input.setInitialPaidInd(rulesLookup.getIntpremiumIndicator());
		input.setHierLevel(rulesLookup.getLevelInd());
		input.setRoleCode(rulesLookup.getRole());
		input.setPayNameType(rulesLookup.getPaynameType());
		input.setEffectiveDate(rulesLookup.getEffDate());

		try {
			results = service.lookupObhRules(param, input);
		} catch (BusinessException e) {
			FacesUtils.addErrorMessages(e);
			e.printStackTrace();
		}

		if (results == null)
			return new ArrayList<TobhoModel>();
		else
			return results;
	}

	/**
	 * @return A list of business rules in the table TOBIO, matching user input
	 *         in Rules Lookup Input modal dialog.
	 */
	private List<TobioModel> lookupObiRules(ServiceParam param,
			CompensationRuleLookupService service) {
		TobioModel input = (TobioModel) getBean("tobioModel");
		List<TobioModel> results = null;

		input.setCompanyCode("TCC");
		input.setStateCode(rulesLookup.getIssueState());

		if (rulesLookup.getProductCode().length() > 0)
			input.setVariationCode1(rulesLookup.getProductCode()
					.substring(0, 1));
		if (rulesLookup.getProductCode().length() > 1)
			input.setVariationCode2(rulesLookup.getProductCode().substring(1));

		input.setPlanCode(rulesLookup.getPlanCode());
		input.setEffectiveDate(rulesLookup.getEffDate());

		try {
			results = service.lookupObiRules(param, input);
		} catch (BusinessException e) {
			FacesUtils.addErrorMessages(e);
			e.printStackTrace();
		}

		if (results == null)
			return new ArrayList<TobioModel>();
		else
			return results;
	}

	/**
	 * @return A list of business rules in the table TOBJO, matching user input
	 *         in Rules Lookup Input modal dialog.
	 */
	private List<TobjoModel> lookupObjRules(ServiceParam param,
			CompensationRuleLookupService service) {
		TobjoModel input = (TobjoModel) getBean("tobjoModel");
		List<TobjoModel> results = null;

		input.setCompanyCode("TCC");
		input.setStateCode(rulesLookup.getIssueState());

		if (rulesLookup.getProductCode().length() > 0)
			input.setVariationCode1(rulesLookup.getProductCode()
					.substring(0, 1));
		if (rulesLookup.getProductCode().length() > 1)
			input.setVariationCode2(rulesLookup.getProductCode().substring(1));

		input.setPlanCode(rulesLookup.getPlanCode());
		input.setEffectiveDate(rulesLookup.getEffDate());

		try {
			results = service.lookupObjRules(param, input);
		} catch (BusinessException e) {
			FacesUtils.addErrorMessages(e);
			e.printStackTrace();
		}

		if (results == null)
			return new ArrayList<TobjoModel>();
		else
			return results;
	}
	
	/**
	 * @return A list of business rules in the table TOBXO, matching user input
	 *         in Rules Lookup Input modal dialog.
	 */

	private List<TobxoModel> lookupObxRules(ServiceParam param,
			CompensationRuleLookupService service) {
		TobxoModel input = (TobxoModel) getBean("tobxoModel");
		List<TobxoModel> results = null;

		input.setCompanyCode(rulesLookup.getCompanyCode());
		input.setTrxType(rulesLookup.getTrxType());
		
		if (rulesLookup.getProductCode().length() > 0)
			input.setVariationCode1(rulesLookup.getProductCode().substring(0, 1));
		if (rulesLookup.getProductCode().length() > 1)
			input.setVariationCode2(rulesLookup.getProductCode().substring(1));

		input.setAdvancePlanCode(rulesLookup.getAdvancePlanCode());
		input.setEffectiveDate(rulesLookup.getEffDate());
		input.setCovPlanCode(rulesLookup.getPlanCode());
		
		if (rulesLookup.getDuration() != null && !rulesLookup.getDuration().trim().equals(""))
			input.setTermDuration(Integer.parseInt(rulesLookup.getDuration()));
		
		input.setUserArea(rulesLookup.getUserArea());

		try {
			results = service.lookupObxRules(param, input);
		} catch (BusinessException e) {
			FacesUtils.addErrorMessages(e);
			e.printStackTrace();
		}

		if (results == null)
			return new ArrayList<TobxoModel>();
		else
			return results;
	}
	
	/**
	 * @return A list of business rules in the table TOC2O, matching user input
	 *         in Rules Lookup Input modal dialog.
	 */

	private List<Toc2oModel> lookupOc2Rules(UserContext context,
			CompensationRuleLookupService service) {
		Toc2oModel input = (Toc2oModel) getBean("toc2oModel");
		List<Toc2oModel> results = null;

		input.setCompanyCode(rulesLookup.getCompanyCode());

		if (rulesLookup.getProductCode().length() > 0)
			input.setVariationCode1(rulesLookup.getProductCode()
					.substring(0, 1));
		if (rulesLookup.getProductCode().length() > 1)
			input.setVariationCode2(rulesLookup.getProductCode().substring(1));

		input.setPlanCode(rulesLookup.getPlanCode());
		input.setPremCategory(rulesLookup.getPremiumCategory());

		input.setEffectiveDate(rulesLookup.getEffDate());
		input.setUserArea(rulesLookup.getUserArea());
		input.setOriginatingTrx(rulesLookup.getTrxType());
		input.setPayEvent(rulesLookup.getPayCode());
		if (rulesLookup.getDuration() != null && !rulesLookup.getDuration().isEmpty()) {
			input.setCbrcDuration(new Integer(Integer.parseInt(rulesLookup.getDuration())));
		}
		input.setInitialPaidInd(rulesLookup.getIntpremiumIndicator());
		if (rulesLookup.getLevelInd() != null && !rulesLookup.getLevelInd().isEmpty()) {
			input.setPaidAgentLevel(new Integer(Integer.parseInt(rulesLookup.getLevelInd())));
		}

		try {
			results = service.lookupOc2Rules(getUserContext(), input);
		} catch (BusinessException e) {
			FacesUtils.addErrorMessages(e);
			e.printStackTrace();
		}

		if (results == null)
			return new ArrayList<Toc2oModel>();
		else
			return results;
	}


	/**
	 * Use the available contents of tables OB2, OBC, and ACRS1 to construct a
	 * collection of applicable table subsets, which will be used to access
	 * table OB3.
	 */

	@SuppressWarnings("unchecked")
	private Collection<String> buildOb3Subsets() {
		Set<String> ob3Subsets = new HashSet<String>();
		TobaoModel model = null;
		
		if(rulesLookup != null && rulesLookup.getCoverageQualifier() != null 
				&& rulesLookup.getCoverageQualifier().equalsIgnoreCase("01")){
			for (Tob2oModel ob2Rule : (List<Tob2oModel>) tob2oModel) {
				String commRateTbl = caseSelectionTob2o(ob2Rule);
				ob3Subsets.add(commRateTbl);
				if (rulesLookup!= null && rulesLookup.getExpenseAllownceIndicator()){
					ob3Subsets.add(ob2Rule.getExpAllowTbl());
				}
			}
		}else{
			for (TobaoModel obaRule : (List<TobaoModel>) tobaoModel) {
				String premiumInd = obaRule.getPremiumInd();
				String coverageInd = obaRule.getCoverageInd();
				if (premiumInd.equalsIgnoreCase("C")
						&& coverageInd.equalsIgnoreCase("Y")) {
					for (TobcoModel obcRule : (List<TobcoModel>) tobcoModel) {
						String commRateTbl = caseSelectionTobco(obcRule);
						ob3Subsets.add(commRateTbl);
						for (Tob2oModel ob2Rule : (List<Tob2oModel>) tob2oModel) {

							if (rulesLookup!= null && rulesLookup.getExpenseAllownceIndicator()){
								ob3Subsets.add(ob2Rule.getExpAllowTbl());
							}
						}
					}

				} else {
					for (Tob2oModel ob2Rule : (List<Tob2oModel>) tob2oModel) {
						String commRateTbl = caseSelectionTob2o(ob2Rule);
						ob3Subsets.add(commRateTbl);
						// caseSelectionExpenseAllowTob2o(ob2Rule);
						if (rulesLookup!= null && rulesLookup.getExpenseAllownceIndicator()){
							ob3Subsets.add(ob2Rule.getExpAllowTbl());
						}
					}
				}
			}
		}
		
		for (Acrs1Model rateOverride : (List<Acrs1Model>) rateOverrides){
			ob3Subsets.add(rateOverride.getTblEntOride());
		}
		// ob3Subsets.remove("");
		rulesLookup.setCoverageQualifier("");
		ob3Subsets.add("");
		return ob3Subsets;
	}

	/**
	 * Use the available contents of tables OBA to construct a collection of
	 * applicable table subsets, which will be used to access table OBb.
	 */

	@SuppressWarnings("unchecked")
	private Collection<String> buildObbSubsets() {
		Set<String> obbSubsets = new HashSet<String>();

		for (TobaoModel obaRule : (List<TobaoModel>) tobaoModel) {
			obbSubsets.add(obaRule.getTableSubset());
		}
		obbSubsets.remove("");
		return obbSubsets;
	}

	/**
	 * Use the available contents of tables OBA to construct a collection of
	 * applicable table subsets, which will be used to access table OBF.
	 */

	@SuppressWarnings("unchecked")
	private Collection<String> buildObfSubsets() {
		Set<String> obfSubsets = new HashSet<String>();

		for (Tob8oModel ob8Rule : (List<Tob8oModel>) tob8oModel) {
			obfSubsets.add(ob8Rule.getLicenseLloa1Code());
			obfSubsets.add(ob8Rule.getLicenseLloa2Code());
			obfSubsets.add(ob8Rule.getLicenseLloa3Code());
			obfSubsets.add(ob8Rule.getLicenseLloa4Code());
			obfSubsets.add(ob8Rule.getLicenseLloa5Code());
		}

		for (TobjoModel objRule : (List<TobjoModel>) tobjoModel) {
			obfSubsets.add(objRule.getLicenseAloa1Code());
			obfSubsets.add(objRule.getLicenseAloa2Code());
			obfSubsets.add(objRule.getLicenseAloa3Code());
			obfSubsets.add(objRule.getLicenseAloa4Code());
			obfSubsets.add(objRule.getLicenseAloa5Code());
		}

		obfSubsets.remove("");
		return obfSubsets;
	}
	/**
	 * @return Value of <em>Commission Option</em> translated to value taking a
	 *         possible blank selection into consideration.
	 */
	private String getCommissionOptionSelection() {
		String rulesLookupCommOption = rulesLookup.getCommOption();
		if (StringUtils.hasText(rulesLookupCommOption))
			return rulesLookupCommOption;
		else
			return "";
	}

	private String getCompanyCodeSelection() {
		String rulesLookupCompanyCode = rulesLookup.getCompanyCode();
		if (StringUtils.hasText(rulesLookupCompanyCode))
			return rulesLookupCompanyCode;
		else
			return "";
	}

	/**
	 * @return Value of <em>Role</em> translated to value taking a possible
	 *         blank selection into consideration.
	 */
	private String getRoleSelection() {
		String rulesLookupRole = rulesLookup.getRole();
		if (StringUtils.hasText(rulesLookupRole))
			return rulesLookupRole;
		else
			return "";
	}
	/**
	 * EMPTY CONTENTS OF ALL TABLES USED TO RENDER BUSINESS RULES LOOKUP PAGE.
	 */

	private void clearBusinessRulesContentsDisplay() {
		tob2oModel = new ArrayList<Tob2oModel>();
		tob3oModel = new ArrayList<Tob3oModel>();
		tob8oModel = new ArrayList<Tob8oModel>();
		tob9oModel= new ArrayList<Tob9oModel>();
		tobqoModel = new ArrayList<TobqoModel>();
		tobboModel= new ArrayList<TobboModel>();
		tob4oModel = new ArrayList<Tob4oModel>();
		tob5oModel = new ArrayList<Tob5oModel>();
		tobaoModel = new ArrayList<TobaoModel>();
		tobcoModel = new ArrayList<TobcoModel>();
		tobeoModel = new ArrayList<TobeoModel>();
		tobvrModel = new ArrayList<TobvrModel>();
		tobdoModel= new ArrayList<TobdoModel>();
		tobfoModel = new ArrayList<TobfoModel>();
		tobgoModel = new ArrayList<TobgoModel>();
		tobhoModel = new ArrayList<TobhoModel>();
		tobioModel = new ArrayList<TobioModel>();
		tobjoModel= new ArrayList<TobjoModel>();
		toc2oModel = new ArrayList<Toc2oModel>();
		rateOverrides = new ArrayList<Acrs1Model>();
	}
	/**
	 * Build customized messages for the applicable rules table display.
	 */
	private void buildRulesMessages() {
		ob2RulesMessage = null;

		@SuppressWarnings("unchecked")
		List<Tob2oModel> ob2BusinessRules = (List<Tob2oModel>) tob2oModel;
		for (Tob2oModel ob2Rule : ob2BusinessRules) {
			if (!ob2Rule.getCommCalcRule().equals("A")) {
				ob2RulesMessage = errorUtil.getMessage("residual_rates_found");
				break;
			}
		}

		ob3RulesMessage = null;
		if (rateOverrides != null) {
			@SuppressWarnings("unchecked")
			List<Acrs1Model> overrides = (List<Acrs1Model>) rateOverrides;
			for (Acrs1Model override : overrides) {
				String overrideProduct = override.getProductCode().trim();
				String overridePlan = override.getCoveragePlanCode().trim();

				if (rulesLookup.getProductCode().trim().equalsIgnoreCase(
						overrideProduct)
						&& rulesLookup.getPlanCode().trim().equalsIgnoreCase(
								overridePlan)) {
					ob3RulesMessage = errorUtil.getMessage("overrides_exist");
					break;
				}
			}
		}

		ob4RulesMessage = null;
		if (!StringUtils.hasText(rulesLookup.getAdvancePlanCode())) {
//			ob4RulesTableModelRendered = false;
			obxRulesTableModelRendered = false;
			obgRulesTableModelRendered = true;
			ob4RulesMessage = errorUtil.getMessage("no_business_rules_found");
		}
	}
	private String caseSelectionTobco(TobcoModel tobco) {
		String returnTble = "";
		if (rulesLookup.getPremiumCategory() == null)
			return returnTble;
		if (rulesLookup.getPremiumCategory() != null
				&& rulesLookup.getPremiumCategory().trim().equalsIgnoreCase(""))
			return rulesLookup.getPremiumCategory();
		switch (Integer.parseInt(rulesLookup.getPremiumCategory())) {
		case 1:
			returnTble = tobco.getCommRateTbl1();
			break;
		case 2:
			returnTble = tobco.getCommRateTbl2();
			break;
		case 3:
			returnTble = tobco.getCommRateTbl3();
			break;

		}
		return returnTble;
	}

	private String caseSelectionTob2o(Tob2oModel tob2o) {
		String returnTble = "";
		if (rulesLookup.getPremiumCategory() == null)
			return returnTble;
		if (rulesLookup.getPremiumCategory() != null
				&& rulesLookup.getPremiumCategory().trim().equalsIgnoreCase(""))
			return rulesLookup.getPremiumCategory();
		switch (Integer.parseInt(rulesLookup.getPremiumCategory())) {
		case 1:
			returnTble = tob2o.getCommRateTbl1();
			break;
		case 2:
			returnTble = tob2o.getCommRateTbl2();
			break;
		case 3:
			returnTble = tob2o.getCommRateTbl3();
			break;

		}
		return returnTble;
	}
	
	
}
