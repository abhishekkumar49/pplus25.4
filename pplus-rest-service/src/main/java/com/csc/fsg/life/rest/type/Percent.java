package com.csc.fsg.life.rest.type;

public class Percent
	extends DecimalValue
{
	static private final long serialVersionUID = -6207702543363910976L;

	public Percent(double value)
	{
		super(value, 2);
	}

	public Percent(Double value)
	{
		super(value.doubleValue(), 2);
	}
}
