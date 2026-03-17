package com.csc.fsg.life.tools.pplusgen.gen;

import java.util.Iterator;

import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.csc.fsg.life.dataaccess.config.GeneratorDataAccessConfigBean;
import com.csc.fsg.life.tools.pplusgen.parser.PPlusParserHandler;
import com.csc.fsg.life.tools.xgen2.MasterCodeGenerator;
import com.csc.fsg.life.tools.xgen2.UseCaseGenerator;
import com.csc.fsg.life.tools.xgen2.common.GenException;
import com.csc.fsg.life.tools.xgen2.common.GeneratorOutput;
import com.csc.fsg.life.tools.xgen2.common.XGenProperties;
import com.csc.fsg.life.tools.xgen2.gen.PageFieldMaskDataBucket;
import com.csc.fsg.life.tools.xgen2.parser.ParserHandlerFactory;

/* Modifications: ENH1220P */

public class PPlusUseCaseGenerator
	extends UseCaseGenerator
{
	private MasterCodeGenerator codeGenerator = null;
	private ClassPathXmlApplicationContext applicationContext = null;

	/**
	 * @param argv
	 *            Description of Parameter
	 */
	public static void main(String argv[])
		throws GenException
	{
		PPlusUseCaseGenerator gen = new PPlusUseCaseGenerator(argv);
		GeneratorOutput genOutput = gen.generate();

		if (genOutput.getHasErrors())
			System.exit(1);
		else
			System.exit(0); // reqd to shutdown Swing (tab generator)
	}

	public PPlusUseCaseGenerator()
	{
		super();
	}

	public PPlusUseCaseGenerator(String[] argv)
	{
		super(argv);
	}

	private GeneratorOutput generate()
		throws GenException
	{
		try {
			applicationContext
				= new ClassPathXmlApplicationContext("/com/csc/fsg/life/dataaccess/config/GeneratorContext.xml",
													 "/com/csc/fsg/life/dataaccess/*config/GeneratorContext.xml");
			
			GeneratorOutput genOutput = processUseCases();

			if (genOutput.getHasErrors() || genOutput.getHasWarnings())
				System.out.println(genOutput.toString(isDebug()));

			return genOutput;
		}
		finally {
			if (applicationContext != null)
				applicationContext.close();
		}
	}

	public GeneratorOutput processUseCases()
		throws GenException
	{
		XGenProperties genProperties = getProps();
		GenerationStatistics stats = new GenerationStatistics();

		for (Iterator<String> itt = genProperties.getUseCaseInputs(); itt.hasNext();) {
			stats.useCaseCount++;
			String useCaseName = itt.next();
			String useCaseRoot = getUseCaseRoot();
			String useCasePath = useCasePath(useCaseRoot, useCaseName);
			System.out.println(stats.useCaseCount + ". Generating for " + useCasePath);

			if (applicationContext != null && applicationContext.containsBean("generatorDataAccessConfigBean")) {
				GeneratorDataAccessConfigBean dataAccessConfig = applicationContext.getBean(GeneratorDataAccessConfigBean.class);

				if (dataAccessConfig.isMaskSupportGenerated()) {
					PageFieldMaskDataBucket maskDataBucket = applicationContext.getBean(PageFieldMaskDataBucket.class);
					String[] rootComponents = getUseCaseRoot().split("[/\\\\]");
					maskDataBucket.setUsecaseName(rootComponents[rootComponents.length - 1] + '/' + useCaseName);
				}
			}

			long useCaseGenBeginTime = System.currentTimeMillis();
			codeGenerator = _process(useCasePath, codeGenerator);

			long useCaseGenElapsedTime = System.currentTimeMillis() - useCaseGenBeginTime;
			if (useCaseGenElapsedTime < stats.min)
				stats.min = useCaseGenElapsedTime;
			if (useCaseGenElapsedTime > stats.max)
				stats.max = useCaseGenElapsedTime;
		}
		
		if ((genProperties.getGenerateHtml() == null) && (codeGenerator != null))
			codeGenerator.finish();
		
		long elapsed = System.currentTimeMillis() - stats.beginTime;
		System.out.println("\nProcessed " + stats.useCaseCount + " usecase(s) in "
						+ elapsed / 1000.0 + " seconds " + "(min:" + stats.min / 1000.0
						+ " max:" + stats.max / 1000.0 + " avg:"
						+ (elapsed / (1000.0 * stats.useCaseCount)) + ")");


		return genProperties.getGenOutput();
	}
	
	@Override
	protected void initializeMasterGenerator(MasterCodeGenerator codeGen)
	{
		PPlusCodeGenerator pplusCodeGen = (PPlusCodeGenerator) codeGen;
		pplusCodeGen.setApplicationContext(applicationContext);
	}

	/**
	 * This method extends the original implementation by injecting a reference
	 * to {@code ApplicationContext}
	 */
	@Override
	protected ParserHandlerFactory getProjectParserHandler(String rootElement, XGenProperties props)
		throws GenException
	{
		ParserHandlerFactory factory = super.getProjectParserHandler(rootElement, props);
		if (factory instanceof PPlusParserHandler)
			((PPlusParserHandler) factory).setApplicationContext(applicationContext);

		return factory;
	}

	/**
	 * Container for information about the generation process.
	 */
	private class GenerationStatistics
	{
		private long beginTime = System.currentTimeMillis();
		private long min = Long.MAX_VALUE;
		private long max = 0L;
		private int useCaseCount = 0;
	}
}
