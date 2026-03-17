package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import com.csc.fsg.life.pplus.arch.bo.NiprAppointment;
import com.csc.fsg.life.pplus.arch.bo.NiprLicense;
import com.csc.fsg.life.pplus.arch.bo.NiprLoa;
import com.csc.fsg.life.pplus.arch.bo.NiprModel;

/* Modifications:  ENH1382 */

public interface NiprDAO {

	public void addNiprDetails(NiprModel model);
	
	public NiprModel selectXmlDataFromNipr(String npnNumber);
	
	public List<NiprModel> selectListXmlDataFromNipr(String npnNumber);
	
	public List<NiprModel> selectListXmlDataWithDate(String npnNumber);
	
	public NiprLicense selectDataFromNiprLicense(Integer licenseClassCode);
	
	public NiprLoa selectDataFromNiprLoa(String licenseClassCode);
	
	public List<NiprAppointment> selectDataFromNiprAppt(String statCompCode);
}
