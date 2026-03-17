package com.csc.fsg.life.rest.type;

public class Currency
	extends DecimalValue
{
	static private final long serialVersionUID = -6207702543363910976L;

	public Currency(double value)
	{
		super(value, 2);
	}

	public Currency(Double value)
	{
		super(value.doubleValue(), 2);
	}
}
