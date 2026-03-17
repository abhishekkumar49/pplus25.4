package com.csc.fsg.life.tools.pplusgen.parser;

import java.util.List;

import org.springframework.context.ApplicationContext;
import org.springframework.dao.DataAccessException;
import org.w3c.dom.Element;

import com.csc.fsg.life.dataaccess.bo.PageFieldMaskClassModel;
import com.csc.fsg.life.dataaccess.config.GeneratorDataAccessConfigBean;
import com.csc.fsg.life.dataaccess.dao.PageFieldMaskClassDAO;
import com.csc.fsg.life.tools.pplusgen.model.PPlusUseCaseSpec;
import com.csc.fsg.life.tools.xgen2.gen.PageFieldMaskDataBucket;
import com.csc.fsg.life.tools.xgen2.parser.AbstractTagHandler;
import com.csc.fsg.life.tools.xgen2.parser.ParseException;
import com.csc.fsg.life.tools.xgen2.parser.ParserHandlerFactory;

/* Modifications: ENH1220P */

public class PPlusUseCaseHandler extends AbstractTagHandler {
	
	private ApplicationContext applicationContext = null;

	public PPlusUseCaseHandler(ParserHandlerFactory factory, ApplicationContext applicationContext) {
		super(factory);
		this.applicationContext = applicationContext;
	}

	public void handle(Element tag, Object userData) throws ParseException {
		PPlusUseCaseSpec spec = (PPlusUseCaseSpec) userData;

		// handle pplus specific attributes.
		spec.setBannerType(getOptionalValue(tag, "bannerType"));
		spec.setSearchType(getOptionalValue(tag, "searchType"));
		spec.setResetSearch(getOptionalBooleanValue(tag, "resetSearch", false));
		spec.setIndexDetailPage(getOptionalBooleanValue(tag, "indexDetailPage", false));
		spec.setNoOfTabRow(getOptionalValue(tag, "noOfTabRow"));
		spec.setMenu(getOptionalValue(tag, "menu"));

		if (applicationContext == null || !applicationContext.containsBean("generatorDataAccessConfigBean")
				|| !applicationContext.getBean(GeneratorDataAccessConfigBean.class).isMaskSupportGenerated())
			return;

		PageFieldMaskDataBucket maskDataBucket = applicationContext.getBean(PageFieldMaskDataBucket.class);

		PageFieldMaskClassModel model = applicationContext.getBean(PageFieldMaskClassModel.class);
		model.setPageUsecaseName(maskDataBucket.getUsecaseName());
		model.setSupportOption("S");

		try {
			PageFieldMaskClassDAO dao = applicationContext.getBean(PageFieldMaskClassDAO.class);
			List<PageFieldMaskClassModel> maskDataItems = dao.selectPageFieldMaskData(model);
			for (PageFieldMaskClassModel maskDataItem : maskDataItems) {
				maskDataItem.setPageName("");
				maskDataBucket.put(maskDataItem);
			}
		} catch (DataAccessException e) {
			throw new ParseException(e.getMostSpecificCause().getMessage());
		}
	}
}
