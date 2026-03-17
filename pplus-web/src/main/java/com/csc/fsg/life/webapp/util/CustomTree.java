package com.csc.fsg.life.webapp.util;

import jakarta.faces.event.AjaxBehaviorEvent;
import jakarta.faces.event.FacesEvent;

import org.primefaces.component.tree.Tree;

/* Modifications: T0180 */

public class CustomTree extends Tree {
	
	@Override
    public void queueEvent(FacesEvent event) {
		// If the event is of type AjaxBehaviorEvent, then only queue the event
		// otherwise skip queuing of the event.
		if (event instanceof AjaxBehaviorEvent)
			super.queueEvent(event);
		
	}
}
