package com.csc.fsg.life.tools.pplusgen.model;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import com.csc.fsg.life.tools.xgen2.model.AbstractCodeSpec;
import com.csc.fsg.life.tools.xgen2.model.ButtonFieldSpec;
import com.csc.fsg.life.tools.xgen2.model.LayoutFieldSpec;
import com.csc.fsg.life.tools.xgen2.model.PresentationGroupSpec;
import com.csc.fsg.life.tools.xgen2.model.PreservePageStateSpec;
import com.csc.fsg.life.tools.xgen2.model.UseCaseSpec;
import com.csc.fsg.life.tools.xgen2.parser.ParseException;


public class PPlusUseCaseSpec
	extends UseCaseSpec
{
	private String m_menu = "";
	private String m_bannerType = "";
	private String m_searchType = "";
	private boolean m_resetSearch = false;
	private boolean m_errorEventApplicable = false;
	private boolean m_errorEventReturnNavigation = false;
	private boolean m_pendingEventApplicable = false;
	private boolean m_pendingEventUpdateable = false;
	private boolean m_pendingEventReturnNavigation = false;
	private boolean m_trxHistoryReversable = false;
	private boolean m_indexDetailPage = false;
	private String m_noOfTabRow = "";
	private List<PreservePageStateSpec> preservePageStateSpecs = new ArrayList<PreservePageStateSpec>();
	
	
	public String getRootElement()
	{
		return "pplususecase";
	}

	public String getMenu()
	{
		return m_menu;
	}
	
	public String getBannerType()
	{
		return m_bannerType;
	}
	
	public boolean isPendingEventApplicable()
	{
		return m_pendingEventApplicable;
	}
	
	public boolean isPendingEventUpdateable()
	{
		return m_pendingEventUpdateable;
	}
	
	public boolean isTrxHistoryReversable()
	{
		return m_trxHistoryReversable;
	}
	
	public boolean isIndexDetailPage()
	{
		return m_indexDetailPage;
	}

    public boolean isErrorEventApplicable()
	{
		return m_errorEventApplicable;
	}
	
	public String getNoOfTabRow()
	{
		if (m_noOfTabRow.length() == 0)
			return "1";
		return m_noOfTabRow;
	}

	public void setMenu(String val)
	{
		m_menu = val;
	}
	
	public void setBannerType(String val)
	{
		m_bannerType = val;
	}
	
	public String getSearchType()
	{
		return m_searchType;
	}

	public void setSearchType(String val)
	{
		m_searchType = val;
	}
	
	public boolean getResetSearch()
	{
		return m_resetSearch;
	}

	public void setResetSearch(boolean val)
	{
		m_resetSearch = val;
	}
	
	public void setPendingEventApplicable(boolean val)
	{
		m_pendingEventApplicable = val;
	}
	
	public void setPendingEventUpdateable(boolean val)
	{
		m_pendingEventUpdateable = val;
	}
	
	public void setTrxHistoryReversable(boolean val)
	{
		m_trxHistoryReversable = val;
	}
	
	public void setIndexDetailPage(boolean val)
	{
		m_indexDetailPage = val;
	}
	
	public void setNoOfTabRow(String val)
	{
		m_noOfTabRow = val;
	}
	
	public void setErrorEventApplicable(boolean val)
	{
		m_errorEventApplicable = val;
	}

	public boolean isErrorEventReturnNavigation()
	{
		return m_errorEventReturnNavigation;
	}

	public void setErrorEventReturnNavigation(boolean eventReturnNavigation)
	{
		m_errorEventReturnNavigation = eventReturnNavigation;
	}

	public boolean isPendingEventReturnNavigation()
	{
		return m_pendingEventReturnNavigation;
	}

	public void setPendingEventReturnNavigation(boolean eventReturnNavigation)
	{
		m_pendingEventReturnNavigation = eventReturnNavigation;
	}

	public boolean isReturnNavigation()
	{
		return isErrorEventReturnNavigation() 
		    || isPendingEventReturnNavigation(); 
	}
	
	public boolean isSuccessfulEventCallbackSupported()
	{
		return hasDefaultCompanyField()
		    || isReturnNavigation(); 
	}
	
	public void addPreservePageStateSpec(PreservePageStateSpec spec)
	{
		preservePageStateSpecs.add(spec);
	}
	
	public List<PreservePageStateSpec> getPreservePageStateSpec()
	{
		return preservePageStateSpecs;
	}
	@Override
	public void addSecuredFieldNames(Collection<String> securedFieldNames)
	{
		List<?> fieldSpecs = getAllFields();
		for (Object fieldSpec : fieldSpecs) {
			if ((fieldSpec instanceof LayoutFieldSpec) && !(fieldSpec instanceof ButtonFieldSpec)) {
				LayoutFieldSpec field = (LayoutFieldSpec) fieldSpec;
				field.setSecured(true);
			}
		}
	}
 
	@Override
	public void addSecuredButtonNames(Collection<String> securedButtonNames)
		throws ParseException
	{
		List<PresentationGroupSpec> pgroups = getAllPresentationGroups();
		for (PresentationGroupSpec pgroup : pgroups) {
			@SuppressWarnings("unchecked")
			List<AbstractCodeSpec> fields = pgroup.getAllFields();
			for (AbstractCodeSpec field : fields) {
				if (field instanceof ButtonFieldSpec) {
					ButtonFieldSpec button = (ButtonFieldSpec) field;
					button.setSecured(true);
				}
			}
		}
	}
 
	@Override
	public boolean isUniversalMaskingSupported()
	{
		return true;
	}
}
