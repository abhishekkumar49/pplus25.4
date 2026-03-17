package com.csc.fsg.life.rest.options;

import java.io.IOException;
import java.lang.reflect.Type;
import java.util.List;

import org.springframework.hateoas.MediaTypes;

import com.csc.fsg.life.rest.model.JsonSchemaAwareContainer;
import com.csc.fsg.life.rest.options.OptionsConstants.OptionsParams;
import com.csc.fsg.life.rest.param.RestServiceParam;
import com.csc.fsg.life.rest.pplus.hal.schema.PPlusJsonSchema;
import com.csc.fsg.life.rest.pplus.hal.service.SchemaService;
import com.csc.fsg.life.rest.pplus.hal.service.SchemaServiceImpl;
import com.fasterxml.jackson.module.jsonSchema.JsonSchema;
import com.fasterxml.jackson.module.jsonSchema.types.ObjectSchema;

/* Modifications: ENH1332 */

public class OptionsFactory 
	extends PPlusBaseOptions
{
	
	private Options options = null;
	private JsonSchema responseSchema = null;

	public OptionsFactory(RestServiceParam restParam, 
									String href, 
									String method, 
									List<String> methods, 
									Class<? extends JsonSchemaAwareContainer> modelClass, 
									OptionsParams params)
		throws ClassNotFoundException, IOException
	{
		super();
		buildOptions(restParam, href, method, methods, modelClass, params);
	}

	public OptionsFactory(RestServiceParam restParam, 
									String href, 
									String method, 
									List<String> methods, 
									Class<? extends JsonSchemaAwareContainer> modelClass, 
									OptionsParams params,
									boolean isOptionsIncluded,
									boolean isSchemaGenerated)
		throws ClassNotFoundException, IOException
	{
		super();
		if (isOptionsIncluded) {
			buildOptions(restParam, href, method, methods, modelClass, params);
		} else if (isSchemaGenerated) { 
			SchemaService schemaService = new SchemaServiceImpl();
			responseSchema = params.isCollection() ? schemaService.getCollectionResourceSchema(restParam, modelClass, false) : schemaService.getDocumentResourceSchema(restParam, modelClass);
		}
	}

	private void buildOptions(RestServiceParam restParam, 
									String href, 
									String method, 
									List<String> methods, 
									Class<? extends JsonSchemaAwareContainer> modelClass, 
									OptionsParams params)
		throws ClassNotFoundException, IOException
	{
		options = new Options();
		options.setTitle(params.getOptionsTitle());

		SchemaService schemaService = new SchemaServiceImpl();
		OptionsLink optionsLink = new OptionsLink();
		JsonSchema schema = params.isCollection() ? schemaService.getCollectionResourceSchema(restParam, modelClass, false) : schemaService.getDocumentResourceSchema(restParam, modelClass); 
		
		ObjectSchema objectSchema = schema.asObjectSchema();
		if (params.isCollection()) {
			options.setProperties(objectSchema.getProperties().get("_links").asObjectSchema().getProperties().get("item").asArraySchema().
					getItems().asSingleItems().getSchema().asObjectSchema().getProperties().get("summary").asObjectSchema().getProperties());
			
			ObjectSchema reqSchema = objectSchema.getProperties().get("_links").asObjectSchema().getProperties().get("item").asArraySchema().
					getItems().asSingleItems().getSchema().asObjectSchema().getProperties().get("summary").asObjectSchema();
			if (reqSchema instanceof PPlusJsonSchema) 
				options.setRequired(((PPlusJsonSchema)reqSchema).getRequiredFields());
		} else {
			options.setProperties(objectSchema.getProperties());
			if (objectSchema instanceof PPlusJsonSchema)
				options.setRequired(((PPlusJsonSchema)objectSchema).getRequiredFields());
		}
		
		optionsLink.setRel(params.getLinksRel());
		optionsLink.setTitle(params.getLinksTitle());
		optionsLink.setHref(href);
		optionsLink.setMethod(method);
		optionsLink.setMethods(methods);
		optionsLink.setMediaType(MediaTypes.HAL_JSON_VALUE);
		optionsLink.setSchema(schema);
		options.addOptionsLink(optionsLink);
	}
	
	public OptionsFactory(RestServiceParam restParam, 
				String href, 
				String method, 
				List<String> methods, 
				Class<? extends JsonSchemaAwareContainer> modelClass, 
				OptionsParams params,
				Type collectionClass) 
			throws ClassNotFoundException, IOException
	{
		super();
		buildOptions(restParam, href, method, methods, modelClass, params, collectionClass);
	}
	
	public OptionsFactory(RestServiceParam restParam, 
				String href, 
				String method, 
				List<String> methods, 
				Class<? extends JsonSchemaAwareContainer> modelClass, 
				OptionsParams params,
				Type collectionClass,
				boolean isOptionsIncluded,
				boolean isSchemaGenerated)
			throws ClassNotFoundException, IOException
	{
		super();
		if (isOptionsIncluded) {
			buildOptions(restParam, href, method, methods, modelClass, params, collectionClass);
		} else if (isSchemaGenerated) {
			SchemaService schemaService = new SchemaServiceImpl();
			if (params.isCollection()) {
				if (collectionClass == null)
					responseSchema = schemaService.getCollectionResourceSchema(restParam, modelClass, false);
				else
					responseSchema = schemaService.getCollectionResourceSchema(restParam, modelClass, collectionClass, false);
			} else
				responseSchema = schemaService.getDocumentResourceSchema(restParam, modelClass);
		}
	}

	private void buildOptions(RestServiceParam restParam, 
				String href, 
				String method, 
				List<String> methods, 
				Class<? extends JsonSchemaAwareContainer> modelClass, 
				OptionsParams params,
				Type collectionClass) 
			throws ClassNotFoundException, IOException
	{
		options = new Options();
		options.setTitle(params.getOptionsTitle());
		
		SchemaService schemaService = new SchemaServiceImpl();
		OptionsLink optionsLink = new OptionsLink();
		JsonSchema schema = null;
		if (params.isCollection()) {
			if (collectionClass == null)
				schema = schemaService.getCollectionResourceSchema(restParam, modelClass, false);
			else
				schema = schemaService.getCollectionResourceSchema(restParam, modelClass, collectionClass, false);
		} else
			schema = schemaService.getDocumentResourceSchema(restParam, modelClass);
		
		ObjectSchema objectSchema = schema.asObjectSchema();
		if (params.isCollection()) {
		options.setProperties(objectSchema.getProperties().get("_links").asObjectSchema().getProperties().get("item").asArraySchema().
		getItems().asSingleItems().getSchema().asObjectSchema().getProperties().get("summary").asObjectSchema().getProperties());
		
		ObjectSchema reqSchema = objectSchema.getProperties().get("_links").asObjectSchema().getProperties().get("item").asArraySchema().
		getItems().asSingleItems().getSchema().asObjectSchema().getProperties().get("summary").asObjectSchema();
		if (reqSchema instanceof PPlusJsonSchema) 
		options.setRequired(((PPlusJsonSchema)reqSchema).getRequiredFields());
		} else {
		options.setProperties(objectSchema.getProperties());
		if (objectSchema instanceof PPlusJsonSchema)
		options.setRequired(((PPlusJsonSchema)objectSchema).getRequiredFields());
		}
		
		optionsLink.setRel(params.getLinksRel());
		optionsLink.setTitle(params.getLinksTitle());
		optionsLink.setHref(href);
		optionsLink.setMethod(method);
		optionsLink.setMethods(methods);
		optionsLink.setMediaType(MediaTypes.HAL_JSON_VALUE);
		optionsLink.setSchema(schema);
		options.addOptionsLink(optionsLink);
	}
	
	
	public OptionsFactory(RestServiceParam restParam, 
							String href, 
							List<String> singleMethods, 
							List<List<String>> multipleMethods, 
							List<Class<? extends JsonSchemaAwareContainer>> modelClassList, 
							List<OptionsParams> paramList)
		throws ClassNotFoundException, IOException
	{
		super();
		buildOptions(restParam, href, singleMethods, multipleMethods, modelClassList, paramList);
	}

	public OptionsFactory(RestServiceParam restParam, 
							String href, 
							List<String> singleMethods, 
							List<List<String>> multipleMethods, 
							List<Class<? extends JsonSchemaAwareContainer>> modelClassList, 
							List<OptionsParams> paramList,
							boolean isOptionsIncluded,
							boolean isSchemaGenerated)
		throws ClassNotFoundException, IOException
	{
		super();
		if (isOptionsIncluded) {
			buildOptions(restParam, href, singleMethods, multipleMethods, modelClassList, paramList);
		} else if (isSchemaGenerated) {
			SchemaService schemaService = new SchemaServiceImpl();
			responseSchema = paramList.get(0).isCollection() ? schemaService.getCollectionResourceSchema(restParam, modelClassList.get(0), false) : schemaService.getDocumentResourceSchema(restParam, modelClassList.get(0));
		}
	}
	
	private void buildOptions(RestServiceParam restParam, 
							String href, 
							List<String> singleMethods, 
							List<List<String>> multipleMethods, 
							List<Class<? extends JsonSchemaAwareContainer>> modelClassList, 
							List<OptionsParams> paramList)
		throws ClassNotFoundException, IOException
	{
		options = new Options();
		options.setTitle(paramList.get(0).getOptionsTitle());

		int i = 0;
		for (OptionsParams params : paramList) {
			String method = singleMethods.get(i);
			List<String> methods = multipleMethods.get(i);
			Class<? extends JsonSchemaAwareContainer> modelClass = modelClassList.get(i);

			SchemaService schemaService = new SchemaServiceImpl();
			OptionsLink optionsLink = new OptionsLink();
			JsonSchema schema = params.isCollection() ? schemaService.getCollectionResourceSchema(restParam, modelClass, false) : schemaService.getDocumentResourceSchema(restParam, modelClass); 
			
			ObjectSchema objectSchema = schema.asObjectSchema();
			if (i == 0) {
				if (params.isCollection()) {
					options.setProperties(objectSchema.getProperties().get("_links").asObjectSchema().getProperties().get("item").asArraySchema().
							getItems().asSingleItems().getSchema().asObjectSchema().getProperties().get("summary").asObjectSchema().getProperties());
					ObjectSchema reqSchema = objectSchema.getProperties().get("_links").asObjectSchema().getProperties().get("item").asArraySchema().
							getItems().asSingleItems().getSchema().asObjectSchema().getProperties().get("summary").asObjectSchema();
					if (reqSchema instanceof PPlusJsonSchema) 
						options.setRequired(((PPlusJsonSchema)reqSchema).getRequiredFields());
				} else {
					options.setProperties(objectSchema.getProperties());
					if (objectSchema instanceof PPlusJsonSchema)
						options.setRequired(((PPlusJsonSchema)objectSchema).getRequiredFields());
				}
				
			}
			
			optionsLink.setRel(params.getLinksRel());
			optionsLink.setTitle(params.getLinksTitle());
			optionsLink.setHref(href);
			optionsLink.setMethod(method);
			optionsLink.setMethods(methods);
			optionsLink.setMediaType(MediaTypes.HAL_JSON_VALUE);
			optionsLink.setSchema(schema);
			options.addOptionsLink(optionsLink);
			i++;
		}
	}
	
	public OptionsFactory(RestServiceParam restParam, 
							String href, 
							List<String> singleMethods, 
							List<List<String>> multipleMethods, 
							List<Class<? extends JsonSchemaAwareContainer>> modelClassList, 
							List<OptionsParams> paramList,
							List<Type> collectionClassList) 
		throws ClassNotFoundException, IOException
	{
		super();
		buildOptions(restParam, href, singleMethods, multipleMethods, modelClassList, paramList, collectionClassList);
	}
	
	public OptionsFactory(RestServiceParam restParam, 
							String href, 
							List<String> singleMethods, 
							List<List<String>> multipleMethods, 
							List<Class<? extends JsonSchemaAwareContainer>> modelClassList, 
							List<OptionsParams> paramList,
							List<Type> collectionClassList,
							boolean isOptionsIncluded,
							boolean isSchemaGenerated)
		throws ClassNotFoundException, IOException
	{
		super();
		if (isOptionsIncluded) {
			buildOptions(restParam, href, singleMethods, multipleMethods, modelClassList, paramList, collectionClassList);
		} else if (isSchemaGenerated) {
			SchemaService schemaService = new SchemaServiceImpl();
			Type collectionClass = collectionClassList == null ? null : collectionClassList.get(0);
			Class<? extends JsonSchemaAwareContainer> modelClass = modelClassList.get(0);
			if (paramList.get(0).isCollection()) {
				if (collectionClass == null)
					responseSchema = schemaService.getCollectionResourceSchema(restParam, modelClass, false);
				else
					responseSchema = schemaService.getCollectionResourceSchema(restParam, modelClass, collectionClass, false);
			} else
				responseSchema = schemaService.getDocumentResourceSchema(restParam, modelClass);
		}
	}
	
	
	private void buildOptions(RestServiceParam restParam, 
							String href, 
							List<String> singleMethods, 
							List<List<String>> multipleMethods, 
							List<Class<? extends JsonSchemaAwareContainer>> modelClassList, 
							List<OptionsParams> paramList,
							List<Type> collectionClassList) 
		throws ClassNotFoundException, IOException
	{
		options = new Options();
		options.setTitle(paramList.get(0).getOptionsTitle());

		int i = 0;
		for (OptionsParams params : paramList) {
			String method = singleMethods.get(i);
			List<String> methods = multipleMethods.get(i);
			Class<? extends JsonSchemaAwareContainer> modelClass = modelClassList.get(i);
			Type collectionClass = collectionClassList == null ? null : collectionClassList.get(i);

			SchemaService schemaService = new SchemaServiceImpl();
			OptionsLink optionsLink = new OptionsLink();
			
			JsonSchema schema = null;
			if (params.isCollection()) {
				if (collectionClass == null)
					schema = schemaService.getCollectionResourceSchema(restParam, modelClass);
				else
					schema = schemaService.getCollectionResourceSchema(restParam, modelClass, collectionClass);
			} else
				schema = schemaService.getDocumentResourceSchema(restParam, modelClass);
			
			ObjectSchema objectSchema = schema.asObjectSchema();
			if (i == 0) {
				if (params.isCollection()) {
					options.setProperties(objectSchema.getProperties().get("_links").asObjectSchema().getProperties().get("item").asArraySchema().
							getItems().asSingleItems().getSchema().asObjectSchema().getProperties().get("summary").asObjectSchema().getProperties());
					ObjectSchema reqSchema = objectSchema.getProperties().get("_links").asObjectSchema().getProperties().get("item").asArraySchema().
							getItems().asSingleItems().getSchema().asObjectSchema().getProperties().get("summary").asObjectSchema();
					if (reqSchema instanceof PPlusJsonSchema) 
						options.setRequired(((PPlusJsonSchema)reqSchema).getRequiredFields());
				} else {
					options.setProperties(objectSchema.getProperties());
					if (objectSchema instanceof PPlusJsonSchema)
						options.setRequired(((PPlusJsonSchema)objectSchema).getRequiredFields());
				}
				
			}
			
			optionsLink.setRel(params.getLinksRel());
			optionsLink.setTitle(params.getLinksTitle());
			optionsLink.setHref(href);
			optionsLink.setMethod(method);
			optionsLink.setMethods(methods);
			optionsLink.setMediaType(MediaTypes.HAL_JSON_VALUE);
			optionsLink.setSchema(schema);
			options.addOptionsLink(optionsLink);
			i++;
		}
	}
	
	public Options getOptions() {
		return options;
	}

	public void setOptions(Options options) {
		this.options = options;
	}

	public JsonSchema getResponseSchema() {
		return responseSchema;
	}

	public void setResponseSchema(JsonSchema responseSchema) {
		this.responseSchema = responseSchema;
	}

}
