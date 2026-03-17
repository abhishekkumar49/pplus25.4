package com.csc.fsg.life.pplus.arch.dao;

import java.util.List;

import com.csc.fsg.life.biz.dao.BaseSqlSessionSupport;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.Toc2oModel;

/* Modifications: ENH1319 */

public class Toc2oDAOImpl extends BaseSqlSessionSupport implements Toc2oDAO {

	/**
	 * Creates a new Toc2oDAOImpl for the specified user context.
	 * 
	 * @param context
	 *            The user context.
	 */
	public Toc2oDAOImpl(UserContext context) {
		super(context);
	}

	/**
	 * Query TOC2O for 1 or many records. The query will be dynamically created
	 * based upon the populated attributes in the given model, with
	 * consideration of all valid wildcard values in key fields.
	 * 
	 * @param model
	 *            The object containing values to query on.
	 * @return the list of rows that matched the query.
	 */
	public List<Toc2oModel> selectWildCardListFromTOC2O(Toc2oModel model) {
		fixupSelectColumns(model);

		return  getSqlSession().selectList("selectWildcardListFromTOC2O", model);
	}

	/**
	 * Prepare key columns for the inquiry.
	 */
	private void fixupSelectColumns(Toc2oModel model) {

		String companyCode = model.getCompanyCode();
		if (companyCode != null)
			model.setCompanyCode(companyCode.trim().toUpperCase());

		String variationCode1 = model.getVariationCode1();
		if (variationCode1 != null)
			model.setVariationCode1(variationCode1.trim().toUpperCase());

		String variationCode2 = model.getVariationCode1();
		if (variationCode2 != null)
			model.setVariationCode1(variationCode2.trim().toUpperCase());

		String planCode = model.getPlanCode();
		if (planCode != null)
			model.setPlanCode(planCode.trim().toUpperCase());

		String userArea = model.getUserArea();
		if (userArea != null)
			model.setUserArea(userArea.trim().toUpperCase());
	}

}
