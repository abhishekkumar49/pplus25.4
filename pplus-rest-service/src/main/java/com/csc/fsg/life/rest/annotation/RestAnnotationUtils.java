package com.csc.fsg.life.rest.annotation;

import java.lang.reflect.Method;

import org.springframework.util.StringUtils;

import com.csc.fsg.life.avm.api.AccessKeys;
import com.csc.fsg.life.rest.annotation.RestPropertyProductInfo.Product;
import com.fasterxml.jackson.databind.BeanProperty;

public class RestAnnotationUtils
{
	static public RestProperty getRestProperty(BeanProperty prop)
	{
		return prop.getAnnotation(RestProperty.class);
	}

	static public RestProperty getRestProperty(Method method)
	{
		return method.getAnnotation(RestProperty.class);
	}

	static public RestPropertyProductInfo getPropertyProductInfo(BeanProperty prop, String productCode)
	{
		Product product = getProduct(productCode);
		RestPropertyProductInfo productInfo = null;

		RestPropertyProductInfoArray infoArray = prop.getAnnotation(RestPropertyProductInfoArray.class);
		if (infoArray != null) {
			productInfo = selectApplicablePropInfo(product, infoArray.value());
		}
		else {
			RestPropertyProductInfo info = prop.getAnnotation(RestPropertyProductInfo.class);
			productInfo = selectApplicablePropInfo(product, info);
		}

		return productInfo;
	}

	static public RestPropertyProductInfo getPropertyProductInfo(Method method, String productCode)
	{
		Product product = getProduct(productCode);
		RestPropertyProductInfo productInfo = null;

		RestPropertyProductInfoArray infoArray = method.getAnnotation(RestPropertyProductInfoArray.class);
		if (infoArray != null) {
			productInfo = selectApplicablePropInfo(product, infoArray.value());
		}
		else {
			RestPropertyProductInfo info = method.getAnnotation(RestPropertyProductInfo.class);
			productInfo = selectApplicablePropInfo(product, info);
		}

		return productInfo;
	}

	static private Product getProduct(String productCode)
	{
		if (StringUtils.hasText(productCode)) {
			productCode = productCode.trim().toUpperCase();
			if (productCode.equals(AccessKeys.AllProductKey))
				return Product.UNSPECIFIED;
			if (productCode.equals("A5"))
				return Product.PAYOUT;
			if (productCode.startsWith("A"))
				return Product.ANNUITY;
			if (productCode.startsWith("T"))
				return Product.TRADITIONAL;
			if (productCode.startsWith("U"))
				return Product.UNIVERSAL_LIFE;
		}

		return Product.UNSPECIFIED;
	}

	static private RestPropertyProductInfo selectApplicablePropInfo(Product product, RestPropertyProductInfo... infoArray)
	{
		RestPropertyProductInfo matchingProductInfo = null;
		RestPropertyProductInfo unspecifiedProductInfo = null;

		if (infoArray.length > 0) {
			for (RestPropertyProductInfo info : infoArray) {
				if (info != null) {
					if (info.product() == product)
						matchingProductInfo = info;
					if (info.product() == Product.UNSPECIFIED)
						unspecifiedProductInfo = info;
				}
			}
		}

		if (matchingProductInfo != null)
			return matchingProductInfo;
		else
			return unspecifiedProductInfo;
	}
}
