package com.csc.fsg.life.rest.type;

public class Units
	extends DecimalValue
{
	static private final long serialVersionUID = -6207702543363910976L;

	public Units(double value)
	{
		super(value, 4);
	}

	public Units(Double value)
	{
		super(value.doubleValue(), 4);
	}
}
