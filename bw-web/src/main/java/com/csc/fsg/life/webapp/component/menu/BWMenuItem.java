package com.csc.fsg.life.webapp.component.menu;

/* Modifications: T0180 */

/**
 * Representation of one menu item in the custom context menu.
 */
public class BWMenuItem extends MenuItem
{
	private static final long serialVersionUID = 6097290623733015420L;
	private String update = null;
	private String oncomplete = null;
	
	public String getUpdate()
	{
		return (update == null) ? "@form" : update;
	}

	public void setUpdate(String update)
	{
		this.update = update;
	}
	
	public String getOncomplete()
	{
		return (oncomplete == null) ? "" : oncomplete;
	}

	public void setOncomplete(String oncomplete)
	{
		this.oncomplete = oncomplete;
	}
	
}
