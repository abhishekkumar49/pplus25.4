package com.csc.fsg.life.rest.annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

import com.csc.fsg.life.rest.businessrules.BusinessRulesAvSourceFactory.AvSourceType;

/* Modifications: ENH1332 */

@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
public @interface RestProperty
{
	public int minLength() default 0;

	public int maxLength() default Integer.MAX_VALUE;

	public String description() default "";

	public boolean required() default false;

	public boolean readOnly() default false;
	
	public AvSourceType businessRulesAvSource() default AvSourceType.NOT_APPLICABLE;
	
	public boolean nestedObject() default false;
	
	public String trxCode() default "";

	public String allowedValues() default "";

	public int minItems() default 0;

	public int maxItems() default Integer.MAX_VALUE;
}
