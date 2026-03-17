package com.csc.fsg.life.rest.annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Repeatable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Repeatable(RestPropertyProductInfoArray.class)
@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
public @interface RestPropertyProductInfo
{
	public enum Product {
		UNSPECIFIED, ANNUITY, PAYOUT, TRADITIONAL, UNIVERSAL_LIFE
	};

	public Product product() default Product.UNSPECIFIED;

	public String avRef() default "";

	public Class<?> refClass() default Void.class;

	public String refProperty() default "";
}
