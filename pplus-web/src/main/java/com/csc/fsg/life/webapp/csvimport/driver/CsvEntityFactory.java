package com.csc.fsg.life.webapp.csvimport.driver;

import java.io.IOException;

import com.csc.fsg.life.pplus.context.PPlusUserContext;
import com.csc.fsg.life.webapp.csvimport.engine.CsvEntity;
import com.csc.fsg.life.webapp.csvimport.engine.CsvEntityType;
import com.csc.fsg.life.webapp.csvimport.engine.ManagedBeanFactory;
import com.csc.fsg.life.webapp.csvimport.entity.CsvAdvanceBalanceAdjustment;
import com.csc.fsg.life.webapp.csvimport.entity.CsvAdvanceCommission;
import com.csc.fsg.life.webapp.csvimport.entity.CsvAgentAchievement;
import com.csc.fsg.life.webapp.csvimport.entity.CsvAgentAchievementDelete;
import com.csc.fsg.life.webapp.csvimport.entity.CsvAgentAddress;
import com.csc.fsg.life.webapp.csvimport.entity.CsvAgentAddressDelete;
import com.csc.fsg.life.webapp.csvimport.entity.CsvAgentAppointment;
import com.csc.fsg.life.webapp.csvimport.entity.CsvAgentAppointmentChange;
import com.csc.fsg.life.webapp.csvimport.entity.CsvAgentAppointmentLoa;
import com.csc.fsg.life.webapp.csvimport.entity.CsvAgentAppointmentLoaDelete;
import com.csc.fsg.life.webapp.csvimport.entity.CsvAgentCommission;
import com.csc.fsg.life.webapp.csvimport.entity.CsvAgentCommissionAddress;
import com.csc.fsg.life.webapp.csvimport.entity.CsvAgentCommissionAddressDelete;
import com.csc.fsg.life.webapp.csvimport.entity.CsvAgentCommissionChange;
import com.csc.fsg.life.webapp.csvimport.entity.CsvAgentCommissionOptions;
import com.csc.fsg.life.webapp.csvimport.entity.CsvAgentCommissionOptionsDelete;
import com.csc.fsg.life.webapp.csvimport.entity.CsvAgentCommissionRateOverride;
import com.csc.fsg.life.webapp.csvimport.entity.CsvAgentCommissionRateOverrideDelete;
import com.csc.fsg.life.webapp.csvimport.entity.CsvAgentCommunicationNumber;
import com.csc.fsg.life.webapp.csvimport.entity.CsvAgentCommunicationNumberDelete;
import com.csc.fsg.life.webapp.csvimport.entity.CsvAgentContinuingEducation;
import com.csc.fsg.life.webapp.csvimport.entity.CsvAgentContinuingEducationDelete;
import com.csc.fsg.life.webapp.csvimport.entity.CsvAgentContract;
import com.csc.fsg.life.webapp.csvimport.entity.CsvAgentContractChange;
import com.csc.fsg.life.webapp.csvimport.entity.CsvAgentCountyAppointment;
import com.csc.fsg.life.webapp.csvimport.entity.CsvAgentCountyAppointmentDelete;
import com.csc.fsg.life.webapp.csvimport.entity.CsvAgentFinraLicense;
import com.csc.fsg.life.webapp.csvimport.entity.CsvAgentFinraLicenseChange;
import com.csc.fsg.life.webapp.csvimport.entity.CsvAgentGoal;
import com.csc.fsg.life.webapp.csvimport.entity.CsvAgentGoalDelete;
import com.csc.fsg.life.webapp.csvimport.entity.CsvAgentLicense;
import com.csc.fsg.life.webapp.csvimport.entity.CsvAgentLicenseChange;
import com.csc.fsg.life.webapp.csvimport.entity.CsvAgentLicenseLoa;
import com.csc.fsg.life.webapp.csvimport.entity.CsvAgentLicenseLoaDelete;
import com.csc.fsg.life.webapp.csvimport.entity.CsvAgentMassCredentials;
import com.csc.fsg.life.webapp.csvimport.entity.CsvAgentMassTerminate;
import com.csc.fsg.life.webapp.csvimport.entity.CsvAgentOnBoard;
import com.csc.fsg.life.webapp.csvimport.entity.CsvAgentOnBoardChange;
import com.csc.fsg.life.webapp.csvimport.entity.CsvAgentOnBoardDelete;
import com.csc.fsg.life.webapp.csvimport.entity.CsvAgentPersonal;
import com.csc.fsg.life.webapp.csvimport.entity.CsvAgentPersonalChange;
import com.csc.fsg.life.webapp.csvimport.entity.CsvAgentTradingPartnerId;
import com.csc.fsg.life.webapp.csvimport.entity.CsvAgentTradingPartnerIdDelete;
import com.csc.fsg.life.webapp.csvimport.entity.CsvAssetBasedCommission;
import com.csc.fsg.life.webapp.csvimport.entity.CsvCostOfInsurance;
import com.csc.fsg.life.webapp.csvimport.entity.CsvCoverageAdd;
import com.csc.fsg.life.webapp.csvimport.entity.CsvDistributorProductLine;
import com.csc.fsg.life.webapp.csvimport.entity.CsvDistributorProductLineDelete;
import com.csc.fsg.life.webapp.csvimport.entity.CsvEFTAllocation;
import com.csc.fsg.life.webapp.csvimport.entity.CsvEFTAllocationDelete;
import com.csc.fsg.life.webapp.csvimport.entity.CsvHierarchyReplacement;
import com.csc.fsg.life.webapp.csvimport.entity.CsvMasterRecordChange;
import com.csc.fsg.life.webapp.csvimport.entity.CsvNote;
import com.csc.fsg.life.webapp.csvimport.entity.CsvNoteDelete;
import com.csc.fsg.life.webapp.csvimport.entity.CsvOffice;
import com.csc.fsg.life.webapp.csvimport.entity.CsvOfficeChange;
import com.csc.fsg.life.webapp.csvimport.entity.CsvOfficeCommunicationNumber;
import com.csc.fsg.life.webapp.csvimport.entity.CsvOfficeCommunicationNumberDelete;
import com.csc.fsg.life.webapp.csvimport.entity.CsvPayment;
import com.csc.fsg.life.webapp.csvimport.entity.CsvPolicyAdd;
import com.csc.fsg.life.webapp.csvimport.entity.CsvPolicyDelete;
import com.csc.fsg.life.webapp.csvimport.entity.CsvPolicyDepositAdjustment;
import com.csc.fsg.life.webapp.csvimport.entity.CsvPolicyProducerCommissionAdjustment;
import com.csc.fsg.life.webapp.csvimport.entity.CsvPolicyReposition;
import com.csc.fsg.life.webapp.csvimport.entity.CsvProducerAdjustment;
import com.csc.fsg.life.webapp.csvimport.entity.CsvProducerAgreementFlexCompData;
import com.csc.fsg.life.webapp.csvimport.entity.CsvProducerAgreementFlexCompDataDelete;
import com.csc.fsg.life.webapp.csvimport.entity.CsvProducerAlternateName;
import com.csc.fsg.life.webapp.csvimport.entity.CsvProducerAlternateNameDelete;
import com.csc.fsg.life.webapp.csvimport.entity.CsvProducerGroupChange;
import com.csc.fsg.life.webapp.csvimport.entity.CsvProducerPreCalculatedAdjustment;
import com.csc.fsg.life.webapp.csvimport.entity.CsvProducerReplacement;
import com.csc.fsg.life.webapp.csvimport.entity.CsvRetainedCommission;
import com.csc.fsg.life.webapp.csvimport.entity.CsvStateWithhold;
import com.csc.fsg.life.webapp.csvimport.entity.CsvStateWithholdDelete;
import com.csc.fsg.life.webapp.csvimport.entity.CsvTermination;

/* Modifications: ENH1151, ENH1146, ENH1146B, ENH1247, ENH1260, ENH1259, PPLUS-790, ENH1275 ENH1280, ENH1406, ENH1391*/

/**
 * A factory class, which provides a centralized facility for creating instances
 * of <em>CsvEntity</em> subclasses.
 */
class CsvEntityFactory
{
	/**
	 * A factory method used to create and return an instance of a concreate
	 * subclass of <em>CsvEntity</em>, matching the provided value of
	 * <em>CsvEntityType</em>.
	 */
	static CsvEntity getEntityInstance(PPlusUserContext userContext, ManagedBeanFactory beanFactory, CsvEntityType type, String[] headers, String csvInputLine, int csvLineNbr)
		throws IOException
	{
		switch (type)
		{
			case APR:
				return new CsvAgentPersonal(userContext, beanFactory, headers, csvInputLine, csvLineNbr);
			case APRCHG:
				return new CsvAgentPersonalChange(userContext, beanFactory, headers, csvInputLine, csvLineNbr);
			case COMOPT:
				return new CsvAgentCommissionOptions(userContext, beanFactory, headers, csvInputLine, csvLineNbr);
			case COMOPTDEL:
				return new CsvAgentCommissionOptionsDelete(userContext, beanFactory, headers, csvInputLine, csvLineNbr);
			case COMNUM:
				return new CsvAgentCommunicationNumber(userContext, beanFactory, headers, csvInputLine, csvLineNbr);
			case COMNUMDEL:
				return new CsvAgentCommunicationNumberDelete(userContext, beanFactory, headers, csvInputLine, csvLineNbr);
			case ADDR:
				return new CsvAgentAddress(userContext, beanFactory, headers, csvInputLine, csvLineNbr);
			case ADDRDEL:
				return new CsvAgentAddressDelete(userContext, beanFactory, headers, csvInputLine, csvLineNbr);
			case TPID:
				return new CsvAgentTradingPartnerId(userContext, beanFactory, headers, csvInputLine, csvLineNbr);
			case TPIDDEL:
				return new CsvAgentTradingPartnerIdDelete(userContext, beanFactory, headers, csvInputLine, csvLineNbr);
			case ACH:
				return new CsvAgentAchievement(userContext, beanFactory, headers, csvInputLine, csvLineNbr);
			case ACHDEL:
				return new CsvAgentAchievementDelete(userContext, beanFactory, headers, csvInputLine, csvLineNbr);
			case GOAL:
				return new CsvAgentGoal(userContext, beanFactory, headers, csvInputLine, csvLineNbr);
			case GOALDEL:
				return new CsvAgentGoalDelete(userContext, beanFactory, headers, csvInputLine, csvLineNbr);
			case CTRT:
				return new CsvAgentContract(userContext, beanFactory, headers, csvInputLine, csvLineNbr);
			case CTRTCHG:
				return new CsvAgentContractChange(userContext, beanFactory, headers, csvInputLine, csvLineNbr);
			case ACR:
				return new CsvAgentCommission(userContext, beanFactory, headers, csvInputLine, csvLineNbr);
			case ACRCHG:
				return new CsvAgentCommissionChange(userContext, beanFactory, headers, csvInputLine, csvLineNbr);
			case ACROVR:
				return new CsvAgentCommissionRateOverride(userContext, beanFactory, headers, csvInputLine, csvLineNbr);
			case ACROVRDEL:
				return new CsvAgentCommissionRateOverrideDelete(userContext, beanFactory, headers, csvInputLine, csvLineNbr);
			case ACRADDR:
				return new CsvAgentCommissionAddress(userContext, beanFactory, headers, csvInputLine, csvLineNbr);
			case ACRADDRDEL:
				return new CsvAgentCommissionAddressDelete(userContext, beanFactory, headers, csvInputLine, csvLineNbr);
			case ACRS3:
				return new CsvProducerAgreementFlexCompData(userContext, beanFactory, headers, csvInputLine, csvLineNbr);
			case ACRS3DEL:
				return new CsvProducerAgreementFlexCompDataDelete(userContext, beanFactory, headers, csvInputLine, csvLineNbr);
			case LIC:
				return new CsvAgentLicense(userContext, beanFactory, headers, csvInputLine, csvLineNbr);
			case LICCHG:
				return new CsvAgentLicenseChange(userContext, beanFactory, headers, csvInputLine, csvLineNbr);
			case LICLOA:
				return new CsvAgentLicenseLoa(userContext, beanFactory, headers, csvInputLine, csvLineNbr);
			case LICLOADEL:
				return new CsvAgentLicenseLoaDelete(userContext, beanFactory, headers, csvInputLine, csvLineNbr);
			case FINRA:
				return new CsvAgentFinraLicense(userContext, beanFactory, headers, csvInputLine, csvLineNbr);
			case FINRACHG:
				return new CsvAgentFinraLicenseChange(userContext, beanFactory, headers, csvInputLine, csvLineNbr);
			case APT:
				return new CsvAgentAppointment(userContext, beanFactory, headers, csvInputLine, csvLineNbr);
			case APTCHG:
				return new CsvAgentAppointmentChange(userContext, beanFactory, headers, csvInputLine, csvLineNbr);
			case APTLOA:
				return new CsvAgentAppointmentLoa(userContext, beanFactory, headers, csvInputLine, csvLineNbr);
			case APTLOADEL:
				return new CsvAgentAppointmentLoaDelete(userContext, beanFactory, headers, csvInputLine, csvLineNbr);
			case CONTED:
				return new CsvAgentContinuingEducation(userContext, beanFactory, headers, csvInputLine, csvLineNbr);
			case CONTEDDEL:
				return new CsvAgentContinuingEducationDelete(userContext, beanFactory, headers, csvInputLine, csvLineNbr);
			case COUNTY:
				return new CsvAgentCountyAppointment(userContext, beanFactory, headers, csvInputLine, csvLineNbr);
			case COUNTYDEL:
				return new CsvAgentCountyAppointmentDelete(userContext, beanFactory, headers, csvInputLine, csvLineNbr);
			case NOTE:
				return new CsvNote(userContext, beanFactory, headers, csvInputLine, csvLineNbr);
			case NOTEDEL:
				return new CsvNoteDelete(userContext, beanFactory, headers, csvInputLine, csvLineNbr);
			case OFFICE:
				return new CsvOffice(userContext, beanFactory, headers, csvInputLine, csvLineNbr);
			case OFFICECHG:
				return new CsvOfficeChange(userContext, beanFactory, headers, csvInputLine, csvLineNbr);
			case ONBOARD:
				return new CsvAgentOnBoard(userContext, beanFactory, headers, csvInputLine, csvLineNbr);
			case ONBOARDCHG:
				return new CsvAgentOnBoardChange(userContext, beanFactory, headers, csvInputLine, csvLineNbr);
			case ONBOARDDEL:
				return new CsvAgentOnBoardDelete(userContext, beanFactory, headers, csvInputLine, csvLineNbr);
			case ALTNAME:
				return new CsvProducerAlternateName(userContext, beanFactory, headers, csvInputLine, csvLineNbr);
			case ALTNAMEDEL:
				return new CsvProducerAlternateNameDelete(userContext, beanFactory, headers, csvInputLine, csvLineNbr);
			case OFCOMM:
				return new CsvOfficeCommunicationNumber(userContext, beanFactory, headers, csvInputLine, csvLineNbr);
			case OFCOMMDEL:
				return new CsvOfficeCommunicationNumberDelete(userContext, beanFactory, headers, csvInputLine, csvLineNbr);
			case MPRCHG:
				return new CsvMasterRecordChange(userContext, beanFactory, headers, csvInputLine, csvLineNbr);
			case EFTALL:
				return new CsvEFTAllocation(userContext, beanFactory, headers, csvInputLine, csvLineNbr);
			case EFTALLDEL:
				return new CsvEFTAllocationDelete(userContext, beanFactory, headers, csvInputLine, csvLineNbr);
				
			case POLADD:
				return new CsvPolicyAdd(userContext, beanFactory, headers, csvInputLine, csvLineNbr);
			case COVADD:
				return new CsvCoverageAdd(userContext, beanFactory, headers, csvInputLine, csvLineNbr);
			case PAY:
				return new CsvPayment(userContext, beanFactory, headers, csvInputLine, csvLineNbr);
			case ADV:
				return new CsvAdvanceCommission(userContext, beanFactory, headers, csvInputLine, csvLineNbr);
			case ABC:
				return new CsvAssetBasedCommission(userContext, beanFactory, headers, csvInputLine, csvLineNbr);
			case TERM:
				return new CsvTermination(userContext, beanFactory, headers, csvInputLine, csvLineNbr);
			case POLDEL:
				return new CsvPolicyDelete(userContext, beanFactory, headers, csvInputLine, csvLineNbr);
			case COI:
				return new CsvCostOfInsurance(userContext, beanFactory, headers, csvInputLine, csvLineNbr);
			case RETCOMM:
				return new CsvRetainedCommission(userContext, beanFactory, headers, csvInputLine, csvLineNbr);
			case DSTPRDL:
				return new CsvDistributorProductLine(userContext, beanFactory, headers, csvInputLine, csvLineNbr);
			case DSTPRDLDEL:
				return new CsvDistributorProductLineDelete(userContext, beanFactory, headers, csvInputLine, csvLineNbr);
				
			case CAJ:
				return new CsvProducerAdjustment(userContext, beanFactory, headers, csvInputLine, csvLineNbr);
			case CAJX:
				return new CsvProducerPreCalculatedAdjustment(userContext, beanFactory, headers, csvInputLine, csvLineNbr);
			case CPR:
				return new CsvPolicyReposition(userContext, beanFactory, headers, csvInputLine, csvLineNbr);
				
			case CPW:
				return new CsvProducerGroupChange(userContext, beanFactory, headers, csvInputLine, csvLineNbr);
			case CPH:
				return new CsvProducerReplacement(userContext, beanFactory, headers, csvInputLine, csvLineNbr);
			case CHR:
				return new CsvHierarchyReplacement(userContext, beanFactory, headers, csvInputLine, csvLineNbr);
			case CPD:
				return new CsvAdvanceBalanceAdjustment(userContext, beanFactory, headers, csvInputLine, csvLineNbr);
			case CPE:
				return new CsvPolicyDepositAdjustment(userContext, beanFactory, headers, csvInputLine, csvLineNbr);
			case CPK:
				return new CsvPolicyProducerCommissionAdjustment(userContext, beanFactory, headers, csvInputLine, csvLineNbr);
			case STATEWITHHOLDDEL:
				return new CsvStateWithholdDelete(userContext, beanFactory, headers, csvInputLine, csvLineNbr);
			case STATEWITHHOLD:
				return new CsvStateWithhold(userContext, beanFactory, headers, csvInputLine, csvLineNbr);
			case AGTMASTERM:
				return new CsvAgentMassTerminate(userContext, beanFactory, headers, csvInputLine, csvLineNbr);
			case AGTMASCRED:
				return new CsvAgentMassCredentials(userContext, beanFactory, headers, csvInputLine, csvLineNbr);
			
			default:
				return null;
		}
	}
}
