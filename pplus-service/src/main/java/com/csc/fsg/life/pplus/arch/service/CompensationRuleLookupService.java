package com.csc.fsg.life.pplus.arch.service;

import java.util.List;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.meta.ServiceMetaData;
import com.csc.fsg.life.biz.meta.ServiceMetaData.ServiceEventType;
import com.csc.fsg.life.biz.service.Service;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.Acrs1Model;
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

/* Modifications : ENH1261, T0202, ENH1319 */

@ServiceMetaData (functionalId="producer.inquire.compensationRuleLookupService")
public interface CompensationRuleLookupService
	extends Service
{
	/**
	 * @param param
	 *        User session-specific run-time information.
	 * 
	 * @param model
	 *        Encapsulated key data to be used for Plan Codes inquiry.
	 * 
	 * @return A list of plan codes matching key data supplied in
	 *         <em>model,</em> and retrieved from <em>TOB2O</em>.
	 * 
	 * @exception BusinessException
	 */
	@ServiceMetaData (serviceEventType = ServiceEventType.INQUIRY)
	public List<String> getPlanCodes(ServiceParam param, Tob2oModel model)
		throws BusinessException;

	/**
	 * Retrieve from table TOB2O business rules matching the key data in
	 * <em>model</em>.<br>
	 * Identify the applicable table data using wild-card matches, where
	 * applicable.
	 * 
	 * @param param
	 *        User session-specific run-time information.
	 * 
	 * @param model
	 *        Encapsulated key data to be used for the business rules lookup.
	 * 
	 * @exception BusinessException
	 */
	@ServiceMetaData (serviceEventType = ServiceEventType.INQUIRY)
	public List<Tob2oModel> lookupOb2Rules(ServiceParam param, Tob2oModel model)
		throws BusinessException;

	/**
	 * Retrieve from table TOB3O business rules matching the key data in
	 * <em>model</em>.<br>
	 * Identify the applicable table data using wild-card matches, where
	 * applicable.
	 * 
	 * @param param
	 *        User session-specific run-time information.
	 * 
	 * @param model
	 *        Encapsulated key data to be used for the business rules lookup.
	 * 
	 * @exception BusinessException
	 */
	@ServiceMetaData (serviceEventType = ServiceEventType.INQUIRY)
	public List<Tob3oModel> lookupOb3Rules(ServiceParam param, Tob3oModel model)
		throws BusinessException;
	
	/**
	 * Retrieve from table TOB3O business rules matching the key data in
	 * <em>model</em>.<br>
	 * Identify the applicable table data using wild-card matches, where
	 * applicable.
	 * 
	 * @param param
	 *        User session-specific run-time information.
	 * 
	 * @param model
	 *        Encapsulated key data to be used for the business rules lookup.
	 * 
	 * @exception BusinessException
	 */
	@ServiceMetaData (serviceEventType = ServiceEventType.INQUIRY)
	public List<Tob3oModel> lookupRateoverrideOb3Rules(ServiceParam param, Tob3oModel model)
		throws BusinessException;


	/**
	 * Retrieve from table TOB4O business rules matching the key data in
	 * <em>model</em>.<br>
	 * Identify the applicable table data using wild-card matches, where
	 * applicable.
	 * 
	 * @param param
	 *        User session-specific run-time information.
	 * 
	 * @param model
	 *        Encapsulated key data to be used for the business rules lookup.
	 * 
	 * @exception BusinessException
	 */
	@ServiceMetaData (serviceEventType = ServiceEventType.INQUIRY)
	public List<Tob4oModel> lookupOb4Rules(ServiceParam param, Tob4oModel model)
		throws BusinessException;

	/**
	 * Retrieve from table TOB5O business rules matching the key data in
	 * <em>model</em>.<br>
	 * Identify the applicable table data using wild-card matches, where
	 * applicable.
	 * 
	 * @param param
	 *        User session-specific run-time information.
	 * 
	 * @param model
	 *        Encapsulated key data to be used for the business rules lookup.
	 * 
	 * @exception BusinessException
	 */
	@ServiceMetaData (serviceEventType = ServiceEventType.INQUIRY)
	public List<Tob5oModel> lookupOb5Rules(ServiceParam param, Tob5oModel model)
		throws BusinessException;

	/**
	 * Retrieve from table TOBAO business rules matching the key data in
	 * <em>model</em>.<br>
	 * Identify the applicable table data using wild-card matches, where
	 * applicable.
	 * 
	 * @param param
	 *        User session-specific run-time information.
	 * 
	 * @param model
	 *        Encapsulated key data to be used for the business rules lookup.
	 * 
	 * @exception BusinessException
	 */
	@ServiceMetaData (serviceEventType = ServiceEventType.INQUIRY)
	public List<TobaoModel> lookupObaRules(ServiceParam param, TobaoModel model)
		throws BusinessException;

	/**
	 * Retrieve from table TOBCO business rules matching the key data in
	 * <em>model</em>.<br>
	 * Identify the applicable table data using wild-card matches, where
	 * applicable.
	 * 
	 * @param param
	 *        User session-specific run-time information.
	 * 
	 * @param model
	 *        Encapsulated key data to be used for the business rules lookup.
	 * 
	 * @exception BusinessException
	 */
	@ServiceMetaData (serviceEventType = ServiceEventType.INQUIRY)
	public List<TobcoModel> lookupObcRules(ServiceParam param, TobcoModel model)
		throws BusinessException;

	/**
	 * Retrieve from table TOBEO business rules matching the key data in
	 * <em>model</em>.<br>
	 * Identify the applicable table data using wild-card matches, where
	 * applicable.
	 * 
	 * @param param
	 *        User session-specific run-time information.
	 * 
	 * @param model
	 *        Encapsulated key data to be used for the business rules lookup.
	 * 
	 * @exception BusinessException
	 */
	@ServiceMetaData (serviceEventType = ServiceEventType.INQUIRY)
	public List<TobeoModel> lookupObeRules(ServiceParam param, TobeoModel model)
		throws BusinessException;

	/**
	 * Retrieve from table TOBVR business rules matching the key data in
	 * <em>model</em>.<br>
	 * Identify the applicable table data using wild-card matches, where
	 * applicable.
	 * 
	 * @param param
	 *        User session-specific run-time information.
	 * 
	 * @param model
	 *        Encapsulated key data to be used for the business rules lookup.
	 * 
	 * @exception BusinessException
	 */
	@ServiceMetaData (serviceEventType = ServiceEventType.INQUIRY)
	public List<TobvrModel> lookupObvRules(ServiceParam param, TobvrModel model)
		throws BusinessException;	
	
	/**
	 * Retrieve from table TOBDO business rules matching the key data in
	 * <em>model</em>.<br>
	 * Identify the applicable table data using wild-card matches, where
	 * applicable.
	 * 
	 * @param param
	 *        User session-specific run-time information.
	 * 
	 * @param model
	 *        Encapsulated key data to be used for the business rules lookup.
	 * 
	 * @exception BusinessException
	 */
	@ServiceMetaData (serviceEventType = ServiceEventType.INQUIRY)
	public List<TobdoModel> lookupObdRules(ServiceParam param, TobdoModel model)
		throws BusinessException;	
	
	/**
	 * Retrieve from table TOB8O business rules matching the key data in
	 * <em>model</em>.<br>
	 * Identify the applicable table data using wild-card matches, where
	 * applicable.
	 * 
	 * @param param
	 *        User session-specific run-time information.
	 * 
	 * @param model
	 *        Encapsulated key data to be used for the business rules lookup.
	 * 
	 * @exception BusinessException
	 */
	@ServiceMetaData (serviceEventType = ServiceEventType.INQUIRY)
	public List<Tob8oModel> lookupOb8Rules(ServiceParam param, Tob8oModel model)
		throws BusinessException;	
	
	/**
	 * Retrieve from table TOB9O business rules matching the key data in
	 * <em>model</em>.<br>
	 * Identify the applicable table data using wild-card matches, where
	 * applicable.
	 * 
	 * @param param
	 *        User session-specific run-time information.
	 * 
	 * @param model
	 *        Encapsulated key data to be used for the business rules lookup.
	 * 
	 * @exception BusinessException
	 */
	@ServiceMetaData (serviceEventType = ServiceEventType.INQUIRY)
	public List<Tob9oModel> lookupOb9Rules(ServiceParam param, Tob9oModel model)
		throws BusinessException;
	
	
	
	
	/**
	 * Retrieve from table TOBQO business rules matching the key data in
	 * <em>model</em>.<br>
	 * Identify the applicable table data using wild-card matches, where
	 * applicable.
	 * 
	 * @param param
	 *        User session-specific run-time information.
	 * 
	 * @param model
	 *        Encapsulated key data to be used for the business rules lookup.
	 * 
	 * @exception BusinessException
	 */
	// @ServiceMetaData(eventType = "INQUIRY")
	public List<TobqoModel> lookupObqRules(ServiceParam param, TobqoModel model)
		throws BusinessException;	
	
	
	/**
	 * Retrieve from table TOBBO business rules matching the key data in
	 * <em>model</em>.<br>
	 * Identify the applicable table data using wild-card matches, where
	 * applicable.
	 * 
	 * @param param
	 *        User session-specific run-time information.
	 * 
	 * @param model
	 *        Encapsulated key data to be used for the business rules lookup.
	 * 
	 * @exception BusinessException
	 */
	// @ServiceMetaData(eventType = "INQUIRY")
	public List<TobboModel> lookupObbRules(ServiceParam param, TobboModel model)
		throws BusinessException;
	
	/**
	 * Retrieve from table TOBFO business rules matching the key data in
	 * <em>model</em>.<br>
	 * Identify the applicable table data using wild-card matches, where
	 * applicable.
	 * 
	 * @param param
	 *        User session-specific run-time information.
	 * 
	 * @param model
	 *        Encapsulated key data to be used for the business rules lookup.
	 * 
	 * @exception BusinessException
	 */
	// @ServiceMetaData(eventType = "INQUIRY")
	public List<TobfoModel> lookupObfRules(ServiceParam param, TobfoModel model)
		throws BusinessException;
	
	/**
	 * Retrieve from table TOBGO business rules matching the key data in
	 * <em>model</em>.<br>
	 * Identify the applicable table data using wild-card matches, where
	 * applicable.
	 * 
	 * @param param
	 *        User session-specific run-time information.
	 * 
	 * @param model
	 *        Encapsulated key data to be used for the business rules lookup.
	 * 
	 * @exception BusinessException
	 */
	// @ServiceMetaData(eventType = "INQUIRY")
	public List<TobgoModel> lookupObgRules(ServiceParam param, TobgoModel model)
		throws BusinessException;
	
	
	/**
	 * Retrieve from table TOBHO business rules matching the key data in
	 * <em>model</em>.<br>
	 * Identify the applicable table data using wild-card matches, where
	 * applicable.
	 * 
	 * @param param
	 *        User session-specific run-time information.
	 * 
	 * @param model
	 *        Encapsulated key data to be used for the business rules lookup.
	 * 
	 * @exception BusinessException
	 */
	// @ServiceMetaData(eventType = "INQUIRY")
	public List<TobhoModel> lookupObhRules(ServiceParam param, TobhoModel model)
		throws BusinessException;
	
	
	/**
	 * Retrieve from table TOBIO business rules matching the key data in
	 * <em>model</em>.<br>
	 * Identify the applicable table data using wild-card matches, where
	 * applicable.
	 * 
	 * @param param
	 *        User session-specific run-time information.
	 * 
	 * @param model
	 *        Encapsulated key data to be used for the business rules lookup.
	 * 
	 * @exception BusinessException
	 */
	@ServiceMetaData (serviceEventType = ServiceEventType.INQUIRY)
	public List<TobioModel> lookupObiRules(ServiceParam param, TobioModel model)
		throws BusinessException;
	
	
	/**
	 * Retrieve from table TOBJO business rules matching the key data in
	 * <em>model</em>.<br>
	 * Identify the applicable table data using wild-card matches, where
	 * applicable.
	 * 
	 * @param param
	 *        User session-specific run-time information.
	 * 
	 * @param model
	 *        Encapsulated key data to be used for the business rules lookup.
	 * 
	 * @exception BusinessException
	 */
	@ServiceMetaData (serviceEventType = ServiceEventType.INQUIRY)
	public List<TobjoModel> lookupObjRules(ServiceParam param, TobjoModel model)
		throws BusinessException;
	

	/**
	 * Retrieve from table ACRS1 Commission Rate Overrides matching the key data
	 * in <em>model</em>.<br>
	 * 
	 * @param param
	 *        User session-specific run-time information.
	 * 
	 * @param model
	 *        Encapsulated key data to be used for the rate overrides lookup.
	 * 
	 * @exception BusinessException
	 */
	@ServiceMetaData (serviceEventType = ServiceEventType.INQUIRY)
	public List<Acrs1Model> lookupCommissionRateOverrides(ServiceParam param, Acrs1Model model)
		throws BusinessException;

	@ServiceMetaData (serviceEventType = ServiceEventType.INQUIRY)
	public List<TobnoModel> lookupObnRules(ServiceParam param, TobnoModel input)
	 	throws BusinessException;

	@ServiceMetaData (serviceEventType = ServiceEventType.INQUIRY)
	public List<TobpoModel> lookupObpRules(ServiceParam param, TobpoModel input)
		throws BusinessException;
	
	/**
	 * Retrieve from table TOBXO business rules matching the key data in
	 * <em>model</em>.<br>
	 * Identify the applicable table data using wild-card matches, where
	 * applicable.
	 * 
	 * @param param
	 *        User session-specific run-time information.
	 * 
	 * @param model
	 *        Encapsulated key data to be used for the business rules lookup.
	 * 
	 * @exception BusinessException
	 */
	@ServiceMetaData (serviceEventType = ServiceEventType.INQUIRY)
	public List<TobxoModel> lookupObxRules(ServiceParam param, TobxoModel model)
		throws BusinessException;
	
	/**
	 * Retrieve from table TOC2O business rules matching the key data in
	 * <em>model</em>.<br>
	 * Identify the applicable table data using wild-card matches, where
	 * applicable.
	 * 
	 * @param param
	 *        User session-specific run-time information.
	 * 
	 * @param model
	 *        Encapsulated key data to be used for the business rules lookup.
	 * 
	 * @exception BusinessException
	 */
	@ServiceMetaData (serviceEventType = ServiceEventType.INQUIRY)
	public List<Toc2oModel> lookupOc2Rules(UserContext context, Toc2oModel model)
		throws BusinessException;
}
