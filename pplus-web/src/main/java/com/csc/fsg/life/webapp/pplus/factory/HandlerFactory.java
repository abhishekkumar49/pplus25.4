package com.csc.fsg.life.webapp.pplus.factory;

import org.springframework.context.annotation.Configuration;

/* Modifications: T0263 */

@Configuration
public class HandlerFactory
{
	/**
	 * Dynamically discovered at run time list of all
	 * <code>NavigationHandler</code> beans.
	 */
//	@Autowired
//	private List<PPlusNavigationHandler> navigationHandlers = null;

	/**
	 * Dynamically discovered at run time list of all
	 * <code>DynamicDcHandler</code> beans.
	 */
//	@Autowired
//	private List<DynamicDcHandler> dcHandlers = null;

	/*
	 * @Bean("NavigationHandlerMap") public Map<String, PPlusNavigationHandler>
	 * navigationHandlerMap() { Map<String, PPlusNavigationHandler> handlerMap = new
	 * HashMap<>(); for (PPlusNavigationHandler handler : navigationHandlers) {
	 * List<String> navigationOutcomes = handler.getHandledNavigationOutcomes(); for
	 * (String navigationOutcome : navigationOutcomes)
	 * handlerMap.put(navigationOutcome, handler); }
	 * 
	 * return handlerMap; }
	 */

//	@Bean("DynamicDcHandlerMap")
//	public Map<String, DynamicDcHandler> dynamicDcHandlerMap()
//	{
//		Map<String, DynamicDcHandler> handlerMap = new HashMap<>();
//		for (DynamicDcHandler handler : dcHandlers) {
//			List<String> trxCodes = handler.getHandledTrxCodes();
//			for (String trxCode : trxCodes)
//				handlerMap.put(trxCode, handler);
//		}
//
//		return handlerMap;
//	}
}
