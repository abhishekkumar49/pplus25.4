/*Modifications: T0180*/
package com.csc.fsg.life.bw.formulabuilder.bo;

import java.io.Serializable;

import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "Notes")
public class FormulaNotes implements Serializable, Cloneable {
	private FormulaNote formulaNote;
	
	/**
	 * @return the note
	 */
	public FormulaNote getFormulaNote() {
		return formulaNote;
	}

	/**
	 * @param note
	 *            the note to set
	 */
	@XmlElement(name = "Note")
	public void setFormulaNote(FormulaNote formulaNote) {
		this.formulaNote = formulaNote;
	}

    /**
	 * To create the clone of the current object.
	 * 
	 * @return Cloned object.
	 * 
	 * @throws CloneNotSupportedException
	 *             If there is an exception during cloning.
	 */
    public Object clone() throws CloneNotSupportedException {
    	FormulaNotes newFormulaNotes = (FormulaNotes)super.clone();
    	return newFormulaNotes;
	}
}
