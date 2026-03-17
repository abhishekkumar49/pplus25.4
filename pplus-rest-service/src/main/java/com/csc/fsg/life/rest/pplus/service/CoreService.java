package com.csc.fsg.life.rest.pplus.service;

public interface CoreService
{
	/*static public final List<String> INSURED_ROLE_CODES 
		= Collections.unmodifiableList(Arrays.asList(
			Role.INSURED, Role.ADDITIONAL_INSURED, Role.ADDITIONAL_INSURED_SPOUSE,
			Role.SPOUSE, Role.CHILD, Role.FAMILY, Role.JOINT_INSURED));*/


	public Object getBean(String name);

	public <T> T getBean(Class<T> requiredType);

	public boolean isEqual(Object o1, Object o2);

}
