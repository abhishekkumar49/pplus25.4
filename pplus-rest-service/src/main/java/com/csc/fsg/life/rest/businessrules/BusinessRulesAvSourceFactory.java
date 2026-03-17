package com.csc.fsg.life.rest.businessrules;

public class BusinessRulesAvSourceFactory
{
	public enum AvSourceType {
		NOT_APPLICABLE, LINE_OF_BUSINESS, COVERAGE_TYPE
	};

	private BusinessRulesAvSourceFactory()
	{
	}

	static public BusinessRulesAvSource getBusinessRulesAvSource(AvSourceType sourceType)
	{
		switch (sourceType) {
			/*case LINE_OF_BUSINESS: {
				return new LineOfBusinessAvSource();
			}
			case COVERAGE_TYPE: {
				return new CoverageTypeAvSource();
			}*/
			default: {
				// The default clause includes the case of NOT_APPLICABLE
				return null;
			}
		}
	}
}
