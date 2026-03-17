package com.csc.fsg.life.pw.web.io;

import java.util.Hashtable;

import com.csc.fsg.life.pw.web.io.descriptor.cd.TOB1ODescriptor;
import com.csc.fsg.life.pw.web.io.descriptor.cd.TOB2ODescriptor;
import com.csc.fsg.life.pw.web.io.descriptor.cd.TOB3ODescriptor;
import com.csc.fsg.life.pw.web.io.descriptor.cd.TOB4ODescriptor;
import com.csc.fsg.life.pw.web.io.descriptor.cd.TOB5ODescriptor;
import com.csc.fsg.life.pw.web.io.descriptor.cd.TOB6ODescriptor;
import com.csc.fsg.life.pw.web.io.descriptor.cd.TOB7ODescriptor;
import com.csc.fsg.life.pw.web.io.descriptor.cd.TOB8ODescriptor;
import com.csc.fsg.life.pw.web.io.descriptor.cd.TOB9ODescriptor;
import com.csc.fsg.life.pw.web.io.descriptor.cd.TOBAODescriptor;
import com.csc.fsg.life.pw.web.io.descriptor.cd.TOBBODescriptor;
import com.csc.fsg.life.pw.web.io.descriptor.cd.TOBCODescriptor;
import com.csc.fsg.life.pw.web.io.descriptor.cd.TOBDODescriptor;
import com.csc.fsg.life.pw.web.io.descriptor.cd.TOBEODescriptor;
import com.csc.fsg.life.pw.web.io.descriptor.cd.TOBFODescriptor;
import com.csc.fsg.life.pw.web.io.descriptor.cd.TOBGODescriptor;
import com.csc.fsg.life.pw.web.io.descriptor.cd.TOBHODescriptor;
import com.csc.fsg.life.pw.web.io.descriptor.cd.TOBIODescriptor;
import com.csc.fsg.life.pw.web.io.descriptor.cd.TOBJODescriptor;
import com.csc.fsg.life.pw.web.io.descriptor.cd.TOBKODescriptor;
import com.csc.fsg.life.pw.web.io.descriptor.cd.TOBLODescriptor;
import com.csc.fsg.life.pw.web.io.descriptor.cd.TOBMODescriptor;
import com.csc.fsg.life.pw.web.io.descriptor.cd.TOBNODescriptor;
import com.csc.fsg.life.pw.web.io.descriptor.cd.TOBPODescriptor;
import com.csc.fsg.life.pw.web.io.descriptor.cd.TOBQODescriptor;
import com.csc.fsg.life.pw.web.io.descriptor.cd.TOBRODescriptor;
import com.csc.fsg.life.pw.web.io.descriptor.cd.TOBSODescriptor;
import com.csc.fsg.life.pw.web.io.descriptor.cd.TOBTODescriptor;
import com.csc.fsg.life.pw.web.io.descriptor.cd.TOBUODescriptor;
import com.csc.fsg.life.pw.web.io.descriptor.cd.TOBVRDescriptor;
import com.csc.fsg.life.pw.web.io.descriptor.cd.TOBWODescriptor;
import com.csc.fsg.life.pw.web.io.descriptor.cd.TOBXODescriptor;

/* Modifications: ENH1146,ENH1261, ENH1243, ENH1152 */

public class CDTableDescriptorManager extends TableDescriptorManager {

    public void initialize() {
		super.initialize();
		tableDescriptors = new Hashtable<String, TableDescriptor>();
		initializeTableDescriptors();
	}

	public void initializeTableDescriptors() {
		initializeCommonDescriptors();
	}

	private void initializeCommonDescriptors() {
		addTableDescriptor(new TOB1ODescriptor());
		addTableDescriptor(new TOB2ODescriptor());
		addTableDescriptor(new TOB3ODescriptor());
		addTableDescriptor(new TOB4ODescriptor());
		addTableDescriptor(new TOB5ODescriptor());
		addTableDescriptor(new TOB6ODescriptor());
		addTableDescriptor(new TOB7ODescriptor());
		addTableDescriptor(new TOB8ODescriptor());
		addTableDescriptor(new TOB9ODescriptor());
		addTableDescriptor(new TOBAODescriptor());
		addTableDescriptor(new TOBBODescriptor());
		addTableDescriptor(new TOBCODescriptor());
		addTableDescriptor(new TOBDODescriptor());
		addTableDescriptor(new TOBEODescriptor());
		addTableDescriptor(new TOBFODescriptor());
		addTableDescriptor(new TOBGODescriptor());
		addTableDescriptor(new TOBHODescriptor());
		addTableDescriptor(new TOBIODescriptor());
		addTableDescriptor(new TOBJODescriptor());
		addTableDescriptor(new TOBKODescriptor());
		addTableDescriptor(new TOBLODescriptor());
		addTableDescriptor(new TOBMODescriptor());
		addTableDescriptor(new TOBNODescriptor());
		addTableDescriptor(new TOBPODescriptor());
		addTableDescriptor(new TOBQODescriptor());
		addTableDescriptor(new TOBRODescriptor());
		addTableDescriptor(new TOBSODescriptor());
		addTableDescriptor(new TOBTODescriptor());
		addTableDescriptor(new TOBUODescriptor());
		addTableDescriptor(new TOBWODescriptor());
		addTableDescriptor(new TOBVRDescriptor());
		addTableDescriptor(new TOBXODescriptor());
	}
}