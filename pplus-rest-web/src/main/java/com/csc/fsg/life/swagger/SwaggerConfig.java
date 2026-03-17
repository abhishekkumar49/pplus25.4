package com.csc.fsg.life.swagger;

import java.util.List;

import org.springdoc.core.properties.SwaggerUiConfigProperties;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;

import com.csc.fsg.life.rest.security.SecurityConfig;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;


/* Modifications: T0230, WMA-2734, T0243, T0256, T0258, T0261, T0263 */

@Configuration
@PropertySource(value = { "classpath:/config/openapi.properties" })
public class SwaggerConfig
{
	private String authHeaderName = null;
	private String callerRoleHeaderName = null;

	@Autowired
//	@Qualifier("cognitoSecurityConfig")
	private void init(SecurityConfig securityConfig)
	{
		authHeaderName = securityConfig.getPplusAuthTokenHeaderName();
		callerRoleHeaderName = securityConfig.getDefaultCallerRole();

	}

	@Bean
	public OpenAPI openApi()
	{
		return new OpenAPI()
				  .components(new Components()
								  .addSecuritySchemes(authHeaderName,
													  new SecurityScheme()
														 .type(SecurityScheme.Type.APIKEY)
														 .in(SecurityScheme.In.HEADER)
														 .name(authHeaderName)
														 .description("Authorization Token"))
//								  .addSecuritySchemes(callerRoleHeaderName,
//													  new SecurityScheme()
//														 .type(SecurityScheme.Type.APIKEY)
//														 .in(SecurityScheme.In.HEADER)
//														 .name(callerRoleHeaderName)
//														 .description("Caller Role"))
								  )
				  .security(List.of(new SecurityRequirement().addList(authHeaderName)
//						  ,new SecurityRequirement().addList(callerRoleHeaderName)
						  ))
						  
				  .info(new Info()
						   .title("PPlus REST Services Swagger Documentation")
						   .description("PPlus REST Services Swagger Documentation")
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
		uiConfig.setDocExpansion("none");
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