package com.csc.fsg.life.swagger;

import org.springdoc.core.properties.SwaggerUiConfigProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;

/* Modifications: ENH1286, T0230, WMA-2734, T0256, T0258, T0261, T0263 */

@Configuration
@PropertySource(value = { "classpath:/config/openapi.properties" })
public class SwaggerConfig
{
	@Bean
	public OpenAPI openApi()
	{
		return new OpenAPI()
				  .components(new Components())
				  .info(new Info()
						   .title("PPlus REST Authentication Service Swagger Documentation")
						   .description("PPlus REST Authentication Service Swagger Documentation")
						   .version("WV-25.1"));
	}

	@Bean
	public SwaggerUiConfigProperties uiConfig()
	{
		SwaggerUiConfigProperties uiConfig = new SwaggerUiConfigProperties();
		uiConfig.setDeepLinking(Boolean.TRUE);
		uiConfig.setDisplayOperationId(Boolean.FALSE);
		uiConfig.setDefaultModelsExpandDepth(Integer.valueOf(1));
		uiConfig.setDefaultModelExpandDepth(Integer.valueOf(1));
		uiConfig.setDefaultModelRendering("example");
		uiConfig.setDisplayRequestDuration(Boolean.FALSE);
		uiConfig.setDocExpansion("list");
		uiConfig.setFilter(Boolean.FALSE.toString());
		uiConfig.setMaxDisplayedTags(null);
		uiConfig.setOperationsSorter("alpha");
		uiConfig.setShowExtensions(Boolean.FALSE);
		uiConfig.setTagsSorter("alpha");
		uiConfig.setValidatorUrl(null);
		uiConfig.setLayout("BaseLayout");
		uiConfig.setVersion("5.17.14");
		return uiConfig;
	}
}