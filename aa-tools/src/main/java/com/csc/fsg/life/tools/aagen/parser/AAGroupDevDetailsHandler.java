package com.csc.fsg.life.tools.aagen.parser;

import org.w3c.dom.*;

import com.csc.fsg.life.tools.xgen2.model.*;
import com.csc.fsg.life.tools.xgen2.parser.*;

public class AAGroupDevDetailsHandler
   extends GroupDevDetailsHandler
{

	public AAGroupDevDetailsHandler(ParserHandlerFactory factory)
	{
		super(factory);
	}

	public void handle(Element tag, Object userData)
	   throws ParseException
	{
		// Do all the base work first.
		super.handle(tag, userData);
		
		if (userData instanceof GroupSpec)
		{
			GroupSpec group = (GroupSpec)userData;
			GroupDetails details = (GroupDetails)group.getUserObject();
			if (details == null) {
				details = new GroupDetails();
				group.setUserObject(details);
			}

			details.setViewTable(getOptionalValue(tag, "viewTable"));
			details.setRequiredEditMode(getOptionalValue(tag, "requiredEditMode"));
			details.setAdd(getOptionalBooleanValue(tag, "add", false));
			details.setDelete(getOptionalBooleanValue(tag, "delete", false));
			details.setClone(getOptionalBooleanValue(tag, "clone", false));
		}
	}	
}
