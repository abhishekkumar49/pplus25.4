package com.csc.fsg.life.webapp.csvimport.structure;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.webapp.csvimport.engine.CsvEntity;
import com.csc.fsg.life.webapp.csvimport.engine.CsvEntityPointer;
import com.csc.fsg.life.webapp.csvimport.engine.CsvEntityStructuralizer;
import com.csc.fsg.life.webapp.csvimport.engine.CsvEntityType;

public class CsvAgentPersonalStructuralizer
	implements CsvEntityStructuralizer
{
	private static final long serialVersionUID = -7784393802451274044L;

	/**
	 * Create structural connections between Producer Add objects stored in the
	 * <em>columnData</em>.
	 * 
	 * @param columnData
	 *        A map of associations between entity types, and lists of
	 *        corresponding import data.
	 * 
	 * @return A map used to associate each new occurrence of an external group
	 *         copy object, added to the copybook representing Agent Personal,
	 *         to corresponding instances of CsvEntity.
	 * 
	 * @exception BusinessException
	 */
	public HashMap<CsvEntityPointer, CsvEntityPointer> structuralize(Map<CsvEntityType, List<CsvEntity>> columnData)
		throws BusinessException
	{
		HashMap<CsvEntityPointer, CsvEntityPointer> structureMap = new HashMap<CsvEntityPointer, CsvEntityPointer>();

		return structureMap;
	}

}
