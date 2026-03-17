package com.csc.fsg.life.rest.options;

/* Modifications: ENH1332 */

public abstract class PPlusBaseOptions 
{
	
	/**
	 * Get Allowable Values from AVM
	 * 
	 * @param context
	 * @param aClass
	 * @param fieldName
	 * @return
	 * @throws ClassNotFoundException
	 *//*
	@SuppressWarnings("unchecked")
	protected OptionsProperty getAllowableValues(UserContext context, Class<?> aClass, String fieldName, OptionsProperty op) 
			throws ClassNotFoundException 
	{
		Method method = MetaDataHelper.getGetMethod(aClass, fieldName);
		MetaData metadata = method.getAnnotation(MetaData.class);
		if (metadata != null) {
			int size = metadata.size();
			if (size != 0)
				op.setMaxLength(size);

			List<String> coreValues = filterAllowableValues(AllowableValuesHelper.getCoreValues(context, aClass, fieldName));
			if (coreValues.size() != 0) {
				op.setEnumeration(coreValues);
				List<String> displayValues = filterAllowableValues((List<String>)AllowableValuesHelper.getDisplayValues(context, aClass, fieldName));
				if (displayValues.size() != 0)
					op.setDescription(buildDescription(coreValues, displayValues));
			}
		}

		return op;
	}
	
	*//**
	 * Get Allowable Values from AVM based on avref
	 * 
	 * @param context
	 * @param avmRef
	 * @param op
	 * @return
	 *//*
	protected OptionsProperty getAllowableValuesFromAVRef(UserContext context, String avmRef, OptionsProperty op)
	{
		Map<String, String> values = AvHelper.getCoreAndDisplayValues(context, avmRef);
		List<String> coreValues = new ArrayList<String>();
		List<String> displayValues = new ArrayList<String>();
		for (Map.Entry<String, String> entry : values.entrySet()) {
			if (((String)entry.getKey()).trim().length() != 0 && ((String)entry.getValue()).trim().length() != 0) {
				coreValues.add((String) entry.getKey());
				displayValues.add((String) entry.getValue());
			}
		}
		if (coreValues.size() != 0) {
			op.setEnumeration(coreValues);
			op.setDescription(buildDescription(coreValues, displayValues));
		}
		return op;
	}
	
	*//**
	 * Generate aggregated request and response properties for options
	 * 
	 * @param context
	 * @param serviceId
	 * @param serviceNo
	 * @return
	 * @throws ClassNotFoundException
	 *//*
	protected OptionsPropertiesHelper generateProperties(UserContext context, long serviceId, int serviceNo) 
			throws ClassNotFoundException
	{
		Class<?> type = null;
		OptionsPropertiesHelper prop = generateProperties(context, serviceId, OptionsConstants.getParamClass(serviceNo, 0));
		OptionsPropertiesHelper respProp = null;
		int i = 1;
		while ((type = OptionsConstants.getParamClass(serviceNo, i++)) != null) {
			respProp = generateProperties(context, serviceId, type);
			prop.getProperties().putAll(respProp.getProperties());
			prop.getRequired().addAll(respProp.getRequired());
		}

		return prop;
	}
	
	*//**
	 * Process options properties
	 * 
	 * @param context
	 * @param type
	 * @return
	 * @throws ClassNotFoundException
	 *//*
	protected OptionsPropertiesHelper generateProperties(UserContext context, long serviceId, Class<?> type) 
			throws ClassNotFoundException 
		{
			Method[] methods = type.getMethods();
			OptionsPropertiesHelper objectProperties = new OptionsPropertiesHelper();
			for (Method method : methods) {
				RestProperty rp = method.getAnnotation(RestProperty.class);
				if (isApplicable(rp, serviceId)) {
					OptionsProperty op = new OptionsProperty();
					if (isObject(rp.objectType())) { 
						// process an object
						//
						OptionsPropertiesHelper prop = generateProperties(context, serviceId, rp.objectType());
						op.setType(rp.propertyType().getType());
						op.setProperties(prop.getProperties());
						if (!prop.getRequired().isEmpty())
							op.setRequired(prop.getRequired());
						String propertyName = rp.propertyName().length() != 0 ? rp.propertyName() :  getFieldName(method.getName()); 
						objectProperties.getProperties().put(propertyName, op);
					} else { 
						// process a field
						//
						// pull values from AVM if references are defined
						String avmRef = getAVMRef(context, rp);
						if (avmRef.length() != 0) {
							op = getAllowableValuesFromAVRef(context, avmRef, op);
						} else if (isAVMSet(rp)) {
							op = getAllowableValues(context, rp.refClass(), rp.refProperty(), op);
						}
						
						// set the description if defined (takes precedence over AVM)
						if (isDescription(rp))
							setDescription(op, rp.description());
						
						// set maxLength if defined (takes precedence over AVM)
						if (isMaxLength(rp))
							op.setMaxLength(rp.maxLength());
						
						// set the enumeration if defined (takes precedence over AVM)
						if (isEnumeration(rp))
							op.setEnumeration(Arrays.asList(rp.enumeration().split(",")));
						
						op.setType(rp.propertyType().getType());
						op.setFormat(rp.propertyType().getFormat());

						String propertyName = rp.propertyName().length() != 0 ? rp.propertyName() : getFieldName(method.getName()); 
						objectProperties.getProperties().put(propertyName, op);
						if (rp.required())
							objectProperties.getRequired().add(propertyName);
					}
				}
			}
			return objectProperties;
		}
	
	*//**
	 * Get field name from a getter
	 * @param name
	 * @return String
	 *//*
	private String getFieldName(String name) {
		return name.substring(3,4).toLowerCase() + name.substring(4);
	}
	
	*//**
	 * Checks if the type is an object
	 * @param type
	 * @return boolean
	 *//*
	private boolean isObject(Class<?> type) {
		return type != Void.class;
	}
	
	*//**
	 * Returns the value of avRef annotation
	 * 
	 * @param context
	 * @param rp
	 * @return String
	 *//*
	private String getAVMRef(UserContext context, RestProperty rp) 
	{
		String avmRef = null;
		if (context.getProductCode() != null) {
			if (context.getProductCode() == "A5")
				avmRef = rp.pavRef();
			else if (context.getProductCode().startsWith("A"))
				avmRef = rp.aavRef();
			else if (context.getProductCode().startsWith("T"))
				avmRef = rp.tavRef();
			else if (context.getProductCode().startsWith("U"))
				avmRef = rp.uavRef();
		}
				
		if (avmRef == null || avmRef.length() == 0)
			avmRef = rp.avRef();
			
		return avmRef;
	}
	
	*//**
	 * Checks if AVM is referenced through an AVM field
	 * 
	 * @param rp
	 * @return boolean
	 *//*
	private boolean isAVMSet(RestProperty rp) {
		return rp.refClass() != Void.class && rp.refProperty().length() > 0;
	}

	*//**
	 * Checks if description defined (takes precedence over AVM display values)
	 * 
	 * @param rp
	 * @return boolean
	 *//*
	private boolean isDescription(RestProperty rp) {
		return 	rp.description().length() != 0;	
	}
	
	*//**
	 * Set the description if defined - takes precedence over AVM 
	 *  
	 * @param op
	 * @param descr
	 *//*
	private void setDescription(OptionsProperty op, String descr) 
	{
		if (descr.contains(":")) {
			Map<String, String> descrMap = new LinkedHashMap<String, String>();
			String[] entries = descr.split(",");
			for (int i = 0; i < entries.length; i++) {
				String[] entry = entries[i].split(":");
				descrMap.put(entry[0], entry[1]);
			}
			op.setDescription(descrMap);
		} else {
			op.setDescription(descr);
		}
	}
	
	*//**
	 * Checks if maxLength defined
	 * 
	 * @param rp
	 * @return boolean
	 *//*
	private boolean isMaxLength(RestProperty rp) {
		return 	rp.maxLength() != Integer.MAX_VALUE;	
	}
	
	*//**
	 * Check if enumeration defined (takes precedence over AVM core values)
	 * 
	 * @param rp
	 * @return boolean
	 *//*
	private boolean isEnumeration(RestProperty rp) {
		return rp.enumeration().length() != 0;
	}
	
	*//**
	 * Checks if a field should be processed
	 * 
	 * @param rp
	 * @param serviceId
	 * @return boolean
	 *//*
	private boolean isApplicable(RestProperty rp, long serviceId) {
		return rp != null && rp.propertyType() != PropertyType.UNDEFINED && ((rp.applicable() & serviceId) != 0);
	}

	*//**
	 * Build the description map
	 * 
	 * @param coreValues
	 * @param displayValues
	 * @return Description map
	 *//*
	private Map<String, String> buildDescription(List<String> coreValues, List<?> displayValues) 
	{
		Map<String, String> descrMap = new LinkedHashMap<String, String>();
		String descr = (String) displayValues.get(0);
		String core = coreValues.get(0);
		boolean removeCore = descr.startsWith(core) && descr.contains("-");
		for (int i = 0; i < coreValues.size(); i++) {
			if (coreValues.get(i).trim().length() != 0) {
				if (removeCore) {
					String item = (String) displayValues.get(i);
					int start = item.indexOf("-");
					if (start != -1)
						descrMap.put(coreValues.get(i), item.substring(start+1).trim());
				} else {
					descrMap.put(coreValues.get(i), (String) displayValues.get(i));
				}
			}
		}
		return descrMap;
	}
	
	*//**
	 * Filter out blank values
	 * 
	 * @param coreValues
	 * @return 
	 *//*
	private List<String> filterAllowableValues(List<String> values) {
		for (int i = 0; i < values.size(); i++) {
			if (values.get(i) == null || values.get(i).trim().length() == 0)
				values.remove(i);
		}
		return values;
	}*/
	
	/**
	 * Set product code
	 * 
	 * @param contractId
	 * @return
	 */
	protected String getProductCode() {
		return "ALL";
	}

}
