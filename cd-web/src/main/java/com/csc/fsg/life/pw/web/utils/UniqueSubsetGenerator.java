package com.csc.fsg.life.pw.web.utils;

import java.util.*;

import org.apache.commons.logging.Log;
import com.csc.fsg.life.pw.web.log.PWServerLogManager;

/* Modifications: T0091, T0129, ENH761, WMA-354 */

public class UniqueSubsetGenerator {
	
	private static Log _log = PWServerLogManager.getLog(UniqueSubsetGenerator.class.getPackage().getName());

	private static Map<String,String> map = new HashMap<String,String>();
	
	public static synchronized String getUniqueSubset(String nodeId) 
	{
		String newSubset = System.currentTimeMillis() + nodeId;
		while (map.get(nodeId)!=null && map.get(nodeId).equals(newSubset))
			newSubset =  (System.currentTimeMillis() + 1) + nodeId;
		map.put(nodeId,newSubset);
			
		_log.debug("SubsetGenerator: new subset is " + newSubset);
		return newSubset;
	}
	
	

}