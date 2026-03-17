package com.csc.fsg.life.webapp.csvimport.entity;

import static com.csc.fsg.life.webapp.csvimport.engine.CsvEntityType.CTRTCHG;

import java.io.IOException;
import java.util.Date;
import java.util.List;

import com.csc.fsg.life.biz.bo.BatchInputItem;
import com.csc.fsg.life.biz.bo.BusinessObjectException;
import com.csc.fsg.life.biz.copyobject.CopyObject;
import com.csc.fsg.life.biz.copyobject.CopyObjectException;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceManagerInput;
import com.csc.fsg.life.pplus.arch.bo.ContractModel;
import com.csc.fsg.life.pplus.arch.copyobject.ContractsCopyObject;
import com.csc.fsg.life.pplus.arch.service.ContractsMaintenanceService;
import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.webapp.csvimport.engine.CsvEntityType;
import com.csc.fsg.life.webapp.csvimport.engine.ManagedBeanFactory;
import com.csc.fsg.life.webapp.csvimport.engine.ValueTracker;

/* Modifications: ENH1312 */

public class CsvAgentContractChange extends CsvAgentContract {

	private static final long serialVersionUID = -1412510157672262993L;
	private transient ContractsCopyObject contract = null;
	private transient List contractList = null;
	/**
	 * Constructor.
	 * 
	 * @param userContext
	 *            Encapsulation of user-related information in the current
	 *            session.
	 * 
	 * @param beanFactory
	 *            An object, which facilitates access to the framework-provided
	 *            managed bean functionality.
	 * 
	 * @param headers
	 *            An array of strings, whose values reflect column headers, as
	 *            specified in the first line of the input csv file.<br>
	 *            Length of this array represents number of columns in the
	 *            imported file.
	 * 
	 * @param inputLine
	 *            A text line holding a series of comma-separated values, which
	 *            will be used to populate fields of this Entity.
	 * 
	 * @param lineNbr
	 *            Line number indicating current position in the input csv file.
	 * 
	 * @exception IOException
	 */
	public CsvAgentContractChange(PPlusUserContext userContext, ManagedBeanFactory beanFactory, String[] headers,
			String inputLine, int lineNbr) throws IOException {
		super(userContext, beanFactory, headers, inputLine, lineNbr);
		logParseActivity(CTRTCHG, lineNbr);
		setTrxType(ServiceManagerInput.EVENT_MODE_UPDATE);
		if (isComment())
			return;

		try {
			buildBusinessTransaction(userContext, beanFactory, lineNbr);
		} catch (BusinessObjectException e) {
			e.printStackTrace();
		}
	}

	@Override
	protected void buildBusinessTransaction(PPlusUserContext userContext, ManagedBeanFactory beanFactory, int lineNbr)
			throws BusinessObjectException {
		contract = (ContractsCopyObject) beanFactory.getManagedBean("contracts");
		contract.init(userContext);
		contract.setLastChangeOperator(userContext.getUserId8());
		contract.setLastChangeDate(new Date());
		buildCustomDefaultValues();

		ValueTracker values = new ValueTracker(fieldValues);

		setPropertyValue(contract, "companyCode", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(contract, "agentId", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(contract, "contractType", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		setPropertyValue(contract, "effectiveDate", values.getNextValue(), lineNbr, values.getLatest1BasedColumn());
		fetchContracts();
		
		setNonKeyFields(values, lineNbr);
		checkAllRequiredValues(contract);
		// VALIDATE
		validate();

	}

	private void fetchContracts() throws BusinessObjectException {
		try {
			ContractModel contModel = (ContractModel) getBean("contractModel");
			contModel.init(getUserContext());
			contModel.setCompanyCode(contract.getCompanyCode());
			contModel.setAgentId(contract.getAgentId());
			contModel.setContractType(contract.getContractType());
			contModel.setEffectiveDte(contract.getEffectiveDate());
			contractList = getContractsMaintenanceService().selectListFromCONTRACT(getUserContext(), contModel);
		} catch (BusinessException e) {
			indicateFailure(e.getMessage());
			return;
		}
	}

	private void setNonKeyFields(ValueTracker values, int lineNbr) {
		try {
			String statusCode = null;
			String abcQual = null;
			String abcFact = null;
			String vestRule = null;
			String commVestCd = null;
			String commVestDur = null;
			String serVestCd = null;
			String servFeeDur = null;
			String exVestCd = null;
			String exVestDur = null;
			String abcVes = null;
			String abcVesDur = null;
			if (contractList != null) {
				for (int i = 0; i < contractList.size(); i++) {
					ContractModel contract2 = (ContractModel) contractList.get(i);
					statusCode = values.getNextValue();
					if (statusCode.equals("*")) {
						contract.setStatusCodeInd("N");
						setPropertyValue(contract, "statusCode", contract2.getStatusCode(), lineNbr,
								values.getLatest1BasedColumn());
					} else {
						contract.setStatusCodeInd("Y");
						setPropertyValue(contract, "statusCode", statusCode, lineNbr, values.getLatest1BasedColumn());
					}

					abcQual = values.getNextValue();
					if (abcQual.equals("*")) {
						contract.setAbcQualifierInd("N");
						setPropertyValue(contract, "abcQualifier", contract2.getAbcQualifier(), lineNbr,
								values.getLatest1BasedColumn());
					} else {
						contract.setAbcQualifierInd("Y");
						setPropertyValue(contract, "abcQualifier", abcQual, lineNbr, values.getLatest1BasedColumn());
					}

					abcFact = values.getNextValue();
					if (abcFact.equals("*")) {
						contract.setAbcFactorInd("N");
						setPropertyValue(contract, "abcFactor", contract2.getAbcFactor().toString(), lineNbr,
								values.getLatest1BasedColumn());
					} else {
						contract.setAbcFactorInd("Y");
						setPropertyValue(contract, "abcFactor", abcFact, lineNbr, values.getLatest1BasedColumn());
					}

					vestRule = values.getNextValue();
					if (vestRule.equals("*")) {
						contract.setVestingRleOptionInd("N");
						setPropertyValue(contract, "vestingRule", contract2.getVestingRule(), lineNbr,
								values.getLatest1BasedColumn());
					} else {
						contract.setVestingRleOptionInd("Y");
						setPropertyValue(contract, "vestingRule", vestRule, lineNbr, values.getLatest1BasedColumn());
					}

					commVestCd = values.getNextValue();
					if (commVestCd.equals("*")) {
						contract.setCommVestingCodeInd("N");
						setPropertyValue(contract, "commissionVestingCode", contract2.getCommVestingCode(), lineNbr,
								values.getLatest1BasedColumn());
					} else {
						contract.setCommVestingCodeInd("Y");
						setPropertyValue(contract, "commissionVestingCode", commVestCd, lineNbr,
								values.getLatest1BasedColumn());
					}

					commVestDur = values.getNextValue();
					if (commVestDur.equals("*")) {
						contract.setCommVestingDurInd("N");
						setPropertyValue(contract, "commissionVestingDuration",
								contract2.getCommVestingDur().toString(), lineNbr, values.getLatest1BasedColumn());
					} else {
						contract.setCommVestingDurInd("Y");
						setPropertyValue(contract, "commissionVestingDuration", commVestDur, lineNbr,
								values.getLatest1BasedColumn());
					}

					serVestCd = values.getNextValue();
					if (serVestCd.equals("*")) {
						contract.setServFeeVestCdeInd("N");
						setPropertyValue(contract, "serviceFeeVestingCode", contract2.getServFeeVestCde(), lineNbr,
								values.getLatest1BasedColumn());
					} else {
						contract.setServFeeVestCdeInd("Y");
						setPropertyValue(contract, "serviceFeeVestingCode", serVestCd, lineNbr,
								values.getLatest1BasedColumn());
					}

					servFeeDur = values.getNextValue();
					if (servFeeDur.equals("*")) {
						contract.setServFeeVestDurInd("N");
						setPropertyValue(contract, "serviceFeeVestingDuration",
								contract2.getServFeeVestDur().toString(), lineNbr, values.getLatest1BasedColumn());
					} else {
						contract.setServFeeVestDurInd("Y");
						setPropertyValue(contract, "serviceFeeVestingDuration", servFeeDur, lineNbr,
								values.getLatest1BasedColumn());
					}

					exVestCd = values.getNextValue();
					if (exVestCd.equals("*")) {
						contract.setExpAllowVestCdeInd("N");
						setPropertyValue(contract, "expAllowanceVestingCode", contract2.getExpAllowVestCde(), lineNbr,
								values.getLatest1BasedColumn());
					} else {
						contract.setExpAllowVestCdeInd("Y");
						setPropertyValue(contract, "expAllowanceVestingCode", exVestCd, lineNbr,
								values.getLatest1BasedColumn());
					}

					exVestDur = values.getNextValue();
					if (exVestDur.equals("*")) {
						contract.setExpAllowVestDurInd("N");
						setPropertyValue(contract, "expAllowanceVestingDuration",
								contract2.getExpAllowVestDur().toString(), lineNbr, values.getLatest1BasedColumn());
					} else {
						contract.setExpAllowVestDurInd("Y");
						setPropertyValue(contract, "expAllowanceVestingDuration", exVestDur, lineNbr,
								values.getLatest1BasedColumn());
					}

					abcVes = values.getNextValue();
					if (abcVes.equals("*")) {
						contract.setAbcVestingCodeInd("N");
						setPropertyValue(contract, "abcVestingCode", contract2.getAbcVestingCode(), lineNbr,
								values.getLatest1BasedColumn());
					} else {
						contract.setAbcVestingCodeInd("Y");
						setPropertyValue(contract, "abcVestingCode", abcVes, lineNbr, values.getLatest1BasedColumn());
					}

					abcVesDur = values.getNextValue();
					if (abcVesDur.equals("*")) {
						contract.setAbcVestingDurInd("N");
						setPropertyValue(contract, "abcVestingDuration", contract2.getAbcVestingDur().toString(),
								lineNbr, values.getLatest1BasedColumn());
					} else {
						contract.setAbcVestingDurInd("Y");
						setPropertyValue(contract, "abcVestingDuration", abcVesDur, lineNbr,
								values.getLatest1BasedColumn());
					}
				}
			}
		} catch (CopyObjectException e) {
			e.printStackTrace();
		}
	}

	@Override
	protected void validate() {
		if (!contract.getCompanyCode().isEmpty())
			System.out.println("bug fix");
		checkAllowableValue("CompanyCode", "companyCode", contract.getCompanyCode());
	}

	@Override
	protected void checkAllRequiredValues(ContractsCopyObject contract) throws BusinessObjectException {

		checkAllowableValue("ContractTypeCode", "contractType", contract.getContractType());
		super.checkAllRequiredValues(contract);
	}

	@Override
	protected void buildCustomDefaultValues() throws BusinessObjectException {
		contract.setTemplateInd("N");
	}

	/**
	 * @return Type of <code>CsvEntity</code> associated with this object.
	 */
	@Override
	public CsvEntityType getEntityType() {
		return CTRTCHG;
	}

	@Override
	public CopyObject getCopyObject() {
		return contract;
	}

	@Override
	public BatchInputItem getImportInputItem() {
		return new BatchInputItem("E0303", getCopyObject(), getTrxType());
	}
	
	public ContractsMaintenanceService getContractsMaintenanceService() {
		return (ContractsMaintenanceService) getService("contractsMaintenanceService");
	}
}
