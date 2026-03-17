package com.csc.fsg.life.rest.type;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.MathContext;
import java.math.RoundingMode;

public class DecimalValue
	extends BigDecimal
{
	static private final long serialVersionUID = 8485905613383211863L;

	private Double originalDoubleValue = null;

	public DecimalValue(double value, int decimalPlaces)
	{
		super(new BigInteger(String.valueOf(Math.round(value * (Math.pow(10, decimalPlaces))))), decimalPlaces, new MathContext(0, RoundingMode.HALF_UP));
		originalDoubleValue = Double.valueOf(value);
	}

	public DecimalValue(Double value, int decimalPlaces)
	{
		super(new BigInteger(String.valueOf(Math.round(value.doubleValue() * (Math.pow(10, decimalPlaces))))), decimalPlaces, new MathContext(0, RoundingMode.HALF_UP));
		originalDoubleValue = value;
	}

	/**
	 * This method returns the original {@code Double} value used to initialize
	 * {@code this} instance of {@code DecimalValue}.
	 * <p>
	 * This is in contrast to the method {@code doubleValue} inherited from
	 * {@code BigDecimal}, which returns a {@code Double} representation of this
	 * number, after conversion to {@code BigDecimal}.
	 */
	public Double originalDoubleValue()
	{
		return originalDoubleValue;
	}
}
