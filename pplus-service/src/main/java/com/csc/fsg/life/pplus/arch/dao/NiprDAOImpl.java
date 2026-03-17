package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import com.csc.fsg.life.biz.dao.BaseSqlSessionSupport;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.NiprAppointment;
import com.csc.fsg.life.pplus.arch.bo.NiprLicense;
import com.csc.fsg.life.pplus.arch.bo.NiprLoa;
import com.csc.fsg.life.pplus.arch.bo.NiprModel;

/* Modifications:  ENH1382 */

public class NiprDAOImpl extends BaseSqlSessionSupport implements NiprDAO{

	public NiprDAOImpl(UserContext context) {
		super(context);
	}

	@Override
	public void addNiprDetails(NiprModel model) {
		getSqlSession().insert("insertNiprData", model);
	}

	@Override
	public NiprModel selectXmlDataFromNipr(String npnNumber) {
		return getSqlSession().selectOne("selectXmlDataFromNipr", npnNumber);
	}
	
	@Override
	public List<NiprModel> selectListXmlDataFromNipr(String npnNumber) {
		return getSqlSession().selectList("selectXmlDataFromNipr", npnNumber);
	}
	
	@Override
	public NiprLicense selectDataFromNiprLicense(Integer licenseClassCode) {
		return getSqlSession().selectOne("selectDataFromNiprLicense", licenseClassCode);
	}
	
	@Override
	public NiprLoa selectDataFromNiprLoa(String licenseClassCode) {
		return getSqlSession().selectOne("selectDataFromNiprLoa", licenseClassCode);
	}

	@Override
	public List<NiprModel> selectListXmlDataWithDate(String npnNumber) {
		return getSqlSession().selectList("selectListXmlDataWithDate", npnNumber);
	}

	@Override
	public List<NiprAppointment> selectDataFromNiprAppt(String statCompCode) {
		return getSqlSession().selectList("selectListDataFromNiprAppt", statCompCode);
	}

}
