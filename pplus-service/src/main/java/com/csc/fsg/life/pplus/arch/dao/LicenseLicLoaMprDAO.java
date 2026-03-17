package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import org.springframework.dao.DataAccessException;

import com.csc.fsg.life.pplus.arch.bo.LicenseLicLoaMprModel;

/* Modifications: ENH1246 */

public interface LicenseLicLoaMprDAO {

	public List<LicenseLicLoaMprModel> selectListFromLicenseLicLoaAprMpr(
			LicenseLicLoaMprModel model) throws DataAccessException;

}
