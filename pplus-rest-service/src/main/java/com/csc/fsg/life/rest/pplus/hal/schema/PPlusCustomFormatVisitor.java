package com.csc.fsg.life.rest.pplus.hal.schema;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.util.StringUtils;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.meta.MetaData;
import com.csc.fsg.life.biz.meta.MetaDataHelper;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.rest.annotation.RestAnnotationUtils;
import com.csc.fsg.life.rest.annotation.RestProperty;
import com.csc.fsg.life.rest.annotation.RestPropertyProductInfo;
import com.csc.fsg.life.rest.businessrules.BusinessRulesAvSource;
import com.csc.fsg.life.rest.businessrules.BusinessRulesAvSourceFactory;
import com.csc.fsg.life.rest.businessrules.BusinessRulesAvSourceFactory.AvSourceType;
import com.csc.fsg.life.rest.param.RestServiceParam;
import com.csc.fsg.life.rest.util.AvHelper;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.PropertyAccessor;
import com.fasterxml.jackson.core.Version;
import com.fasterxml.jackson.databind.BeanProperty;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.jsonFormatVisitors.JsonFormatTypes;
import com.fasterxml.jackson.databind.module.SimpleModule;
import com.fasterxml.jackson.module.jsonSchema.JsonSchema;
import com.fasterxml.jackson.module.jsonSchema.factories.ObjectVisitor;
import com.fasterxml.jackson.module.jsonSchema.factories.SchemaFactoryWrapper;
import com.fasterxml.jackson.module.jsonSchema.factories.VisitorContext;
import com.fasterxml.jackson.module.jsonSchema.factories.WrapperFactory;
import com.fasterxml.jackson.module.jsonSchema.types.ArraySchema;
import com.fasterxml.jackson.module.jsonSchema.types.BooleanSchema;
import com.fasterxml.jackson.module.jsonSchema.types.IntegerSchema;
import com.fasterxml.jackson.module.jsonSchema.types.NumberSchema;
import com.fasterxml.jackson.module.jsonSchema.types.ObjectSchema;
import com.fasterxml.jackson.module.jsonSchema.types.StringSchema;

/* Modifications: ENH1332 */

public class PPlusCustomFormatVisitor
	extends ObjectVisitor
{
	private RestServiceParam restParam = null;
	private VisitorContext visitorContext = null;
	private boolean isAvSupportDisabled = false;

	static private final String DATE = "^(|9999-12-31|((19|20|21)[0-9]{2}-(0[1-9]|1[0-2])-(0[1-9]|[1-2][0-9]|3[0-1])))$";

	protected PPlusCustomFormatVisitor(RestServiceParam restParam, boolean isAvSupportDisabled, SerializerProvider provider, ObjectSchema schema, WrapperFactory wrapperFactory)
	{
		super(provider, schema, wrapperFactory);
		this.restParam = restParam;
		this.isAvSupportDisabled = isAvSupportDisabled;
		this.visitorContext = new VisitorContext();
		setVisitorContext(visitorContext);
	}

	@Override
	protected JsonSchema propertySchema(BeanProperty prop)
		throws JsonMappingException
	{
		if (prop == null)
			throw new IllegalArgumentException("Null property");

		RestProperty restProperty = RestAnnotationUtils.getRestProperty(prop);
		Class<?> rawClass = prop.getType().getRawClass();

		if (restProperty != null && restProperty.nestedObject()) {
			return processNestedObject(restProperty, rawClass);
		}

		if (restProperty != null && restProperty.allowedValues().length() != 0) {
			return buildOneOfSchemaFromDeclaration(restProperty, rawClass);
		}
		
		if (LocalDate.class.equals(rawClass)) {
			return buildLocalDateStringSchema(restProperty);
		}

		if (!isAvSupportDisabled && restProperty != null) {
			JsonSchema schema = buildOneOfSchemaFromBusinessRules(restProperty, rawClass);
			if (schema != null)
				return schema;
		}

		UserContext userContext = restParam.getUserContext();
		String productCode = userContext.getProductCode();
		RestPropertyProductInfo propertyInfo = RestAnnotationUtils.getPropertyProductInfo(prop, productCode);

		MetaData metadata = null;
		if (propertyInfo != null)
			metadata = getMetadata(propertyInfo);

		if (!isAvSupportDisabled && propertyInfo != null) {
			JsonSchema schema = buildOneOfSchemaFromAvm(propertyInfo, metadata, restProperty, rawClass);
			if (schema != null)
				return schema;
		}

		if (String.class.equals(rawClass)) {
			JsonSchema schema = buildCustomStringSchema(restProperty, metadata);
			if (schema != null)
				return schema;
		}

		JsonSchema propertySchema = super.propertySchema(prop);

		if (propertySchema instanceof IntegerSchema) {
			propertySchema = new CustomIntegerSchema();
			addRestPropertiesToSchema(propertySchema, restProperty);
			return propertySchema;
		}

		if (propertySchema instanceof NumberSchema) {
			propertySchema = new CustomNumberSchema();
			addRestPropertiesToSchema(propertySchema, restProperty);
			return propertySchema;
		}

		if (propertySchema instanceof BooleanSchema) {
			propertySchema = new CustomBooleanSchema();
			addRestPropertiesToSchema(propertySchema, restProperty);
			return propertySchema;
		}

		if (propertySchema instanceof ArraySchema) {
			return processArray(propertySchema, restProperty, prop.getType().getContentType());
		}

		return propertySchema;
	}

	private JsonSchema processNestedObject(RestProperty restProperty, Class<?> nestedClass) 
		throws JsonMappingException
	{
		ObjectMapper mapper = new ObjectMapper();
		mapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
		mapper.setVisibility(PropertyAccessor.FIELD, Visibility.ANY);
		mapper.disable(SerializationFeature.FAIL_ON_EMPTY_BEANS);
		SimpleModule module = new SimpleModule("JSONModule", new Version(2, 0, 0, null, null, null));
		mapper.registerModule(module);
		SchemaFactoryWrapper factoryWrapper = new PPlusCustomSchemaFactoryWrapper(restParam, isAvSupportDisabled);
		mapper.acceptJsonFormatVisitor(mapper.constructType(nestedClass), factoryWrapper);

		JsonSchema propertySchema = processRequiredFields(factoryWrapper.finalSchema());
		if (restProperty != null) {
			String descr = restProperty.description();
			if (StringUtils.hasText(descr)) {
				propertySchema.setDescription(descr);
			}
			boolean required = restProperty.required();
			if (required) {
				propertySchema.setRequired(Boolean.valueOf(required));
			}
			
		}
		return propertySchema;
	}
	
	private JsonSchema processArray(JsonSchema propertySchema, RestProperty restProperty, JavaType type) 
		throws JsonMappingException
	{
		propertySchema = new CustomArraySchema(propertySchema);
		ObjectMapper mapper = new ObjectMapper();
		mapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
		mapper.setVisibility(PropertyAccessor.FIELD, Visibility.ANY);
		mapper.disable(SerializationFeature.FAIL_ON_EMPTY_BEANS);
		SimpleModule module = new SimpleModule("JSONModule", new Version(2, 0, 0, null, null, null));
		mapper.registerModule(module);
		SchemaFactoryWrapper factoryWrapper = new PPlusCustomSchemaFactoryWrapper(restParam, isAvSupportDisabled);
		mapper.acceptJsonFormatVisitor(mapper.constructType(type), factoryWrapper);
		JsonSchema properties =  processRequiredFields(factoryWrapper.finalSchema());
	
		propertySchema.asArraySchema().setItemsSchema(properties);
		if (restProperty != null) {
			String descr = restProperty.description();
			if (StringUtils.hasText(descr)) {
				propertySchema.setDescription(descr);
			}
			boolean required = restProperty.required();
			if (required) {
				propertySchema.setRequired(Boolean.valueOf(required));
			}
			
			int minItems = restProperty.minItems();
			if (minItems > 0)
				propertySchema.asArraySchema().setMinItems(Integer.valueOf(minItems));
			
			int maxItems = restProperty.maxItems();
			if (maxItems > 0 && maxItems < Integer.MAX_VALUE)
				propertySchema.asArraySchema().setMaxItems(Integer.valueOf(maxItems));
			
		}
		return propertySchema;
	}
	
	protected JsonSchema buildLocalDateStringSchema(RestProperty restProperty)
	{
		PropertiesSchema schema = new PropertiesSchema();
		schema.setPattern(DATE);

		return buildRestPropertiesSchema(schema, restProperty, null);
	}

	protected JsonSchema buildCustomStringSchema(RestProperty restProperty, MetaData metadata)
	{
		return buildRestPropertiesSchema(null, restProperty, metadata);
	}

	private MetaData getMetadata(RestPropertyProductInfo propertyInfo)
	{
		Class<?> refClass = propertyInfo.refClass();
		String refProperty = propertyInfo.refProperty();

		if (refClass != null && !Void.class.equals(refClass) && StringUtils.hasText(refProperty))
			return MetaDataHelper.getMetaData(refClass, refProperty);

		return null;
	}

	
	protected JsonSchema buildOneOfSchemaFromDeclaration(RestProperty restProperty, Class<?> propClass)
	{
		OneOfSchema<?> schema = null;
		Map<String, String> valueMap = Arrays.stream(restProperty.allowedValues().split("\\s*,\\s*")).map(i -> i.split("\\s*-\\s*")).collect(Collectors.toMap(a -> a[0], a -> a[1]));
		/*
		 * Map<String, String> valueMap =
		 * Arrays.stream(restProperty.allowedValues().split("\\s*,\\s*")) .map(i ->
		 * i.split("\\s*-\\s*")) .collect(Collectors.toMap( parts -> parts[0], parts ->
		 * parts.length > 1 ? parts[1] : null // Handle missing values safely ));
		 */
		if (valueMap != null)
			schema = (OneOfSchema<?>) buildOneOfSchemaFromMap(valueMap, propClass);
		
		if (schema == null)
			return null;

		return buildRestPropertiesSchema(schema, restProperty, null);
	}
	
	protected JsonSchema buildOneOfSchemaFromBusinessRules(RestProperty restProperty, Class<?> propClass) 
	{
		OneOfSchema<?> schema = null;
		AvSourceType sourceType = restProperty.businessRulesAvSource();
		if (sourceType != AvSourceType.NOT_APPLICABLE) {
			try {
				BusinessRulesAvSource source = BusinessRulesAvSourceFactory.getBusinessRulesAvSource(sourceType);
				Map<String, String> valueMap = source.getCoreAndDisplayValues(restParam, restProperty);
				if (valueMap != null)
					schema = (OneOfSchema<?>) buildOneOfSchemaFromMap(valueMap, propClass);
			}
			catch (BusinessException e) {
				return null;
			}
		}

		if (schema == null)
			return null;

		return buildRestPropertiesSchema(schema, restProperty, null);
	}

	protected JsonSchema buildOneOfSchemaFromAvm(RestPropertyProductInfo propertyInfo, MetaData metadata, RestProperty restProperty, Class<?> propClass)
	{
		OneOfSchema<?> schema = (OneOfSchema<?>) buildOneOfSchemaUsingPropertyInfo(propertyInfo, propClass);
		if (schema == null && metadata != null) {
			String avRef = metadata.avref();
			if (StringUtils.hasText(avRef))
				schema = (OneOfSchema<?>) buildOneOfSchemaUsingAvRef(avRef, propClass);
		}

		if (schema == null)
			return null;

		return buildRestPropertiesSchema(schema, restProperty, metadata);
	}

	private JsonSchema buildOneOfSchemaUsingPropertyInfo(RestPropertyProductInfo propertyInfo, Class<?> propClass)
	{
		String avRef = propertyInfo.avRef();
		if (StringUtils.hasText(avRef))
			return buildOneOfSchemaUsingAvRef(avRef, propClass);

		return null;
	}

	private JsonSchema buildOneOfSchemaUsingAvRef(String avRef, Class<?> propClass)
	{
		UserContext userContext = restParam.getUserContext();
		Map<String, String> valueMap = AvHelper.getCoreAndDisplayValues(userContext, avRef);
		return buildOneOfSchemaFromMap(valueMap, propClass);
	}

	private JsonSchema buildOneOfSchemaFromMap(Map<String, String> valueMap, Class<?> propClass)
	{
		if (propClass.equals(String.class)) {
			OneOfSchema<String> schema = new OneOfSchema<String>(JsonFormatTypes.STRING);
			for (Entry<String, String> entry : valueMap.entrySet())
				schema.getOneOfModelList().add(new OneOfModel<String>(Arrays.asList(entry.getKey()), entry.getValue()));
			return schema;
		}
		else if (propClass.equals(Integer.class)) {
			OneOfSchema<Integer> schema = new OneOfSchema<Integer>(JsonFormatTypes.INTEGER);
			for (Entry<String, String> entry : valueMap.entrySet())
				if (entry.getKey().length() != 0)
					schema.getOneOfModelList().add(new OneOfModel<Integer>(Arrays.asList(Integer.valueOf(entry.getKey())), entry.getValue()));
			return schema;
		}
		else if (propClass.equals(Long.class)) {
			OneOfSchema<Long> schema = new OneOfSchema<Long>(JsonFormatTypes.INTEGER);
			for (Entry<String, String> entry : valueMap.entrySet()) {
				if (entry.getKey().length() != 0)
					schema.getOneOfModelList().add(new OneOfModel<Long>(Arrays.asList(Long.valueOf(entry.getKey())), entry.getValue()));
			}
				
			return schema;
		}
		else {
			throw new IllegalArgumentException("Unhandled OneOf type");
		}
	}

	protected JsonSchema buildCustomStringSchema(RestProperty restProperty)
	{
		int minLength = 0;
		int maxLength = Integer.MAX_VALUE;
		if (restProperty != null) {
			maxLength = restProperty.maxLength();
			minLength = restProperty.minLength();
		}

		if (maxLength > 0 && maxLength < Integer.MAX_VALUE)
			return buildCustomStringSchemaMax(maxLength);

		if (minLength > 0)
			return buildCustomStringSchemaMin(minLength);
		
		return null;
	}

	private JsonSchema buildCustomStringSchemaMax(int maxLength)
	{
		StringSchema schema = new StringSchema();
		schema.setMaxLength(Integer.valueOf(maxLength));
		return schema;
	}

	private JsonSchema buildCustomStringSchemaMin(int minLength)
	{
		StringSchema schema = new StringSchema();
		schema.setMinLength(Integer.valueOf(minLength));
		return schema;
	}

	private JsonSchema buildRestPropertiesSchema(PropertiesSchema schema, RestProperty restProperty, MetaData metadata)
	{
		int minLength = 0;
		int maxLength = Integer.MAX_VALUE;
		String descr = null;
		boolean required = false;
		boolean readOnly = false;
		if (restProperty != null) {
			minLength = restProperty.minLength();
			if (minLength > 0) {
				if (schema == null)
					schema = new PropertiesSchema();
				schema.setMinLength(Integer.valueOf(minLength));
			}
			maxLength = restProperty.maxLength();
			if (maxLength > 0 && maxLength < Integer.MAX_VALUE) {
				if (schema == null)
					schema = new PropertiesSchema();
				schema.setMaxLength(Integer.valueOf(maxLength));
			}

			descr = restProperty.description();
			if (StringUtils.hasText(descr)) {
				if (schema == null)
					schema = new PropertiesSchema();
				schema.setPropertyDescription(descr);
			}

			required = restProperty.required();
			if (required) {
				if (schema == null)
					schema = new PropertiesSchema();
				schema.setRequired(Boolean.valueOf(required));
			}

			readOnly = restProperty.readOnly();
			if (readOnly) {
				if (schema == null)
					schema = new PropertiesSchema();
				schema.setReadonly(Boolean.valueOf(readOnly));
			}
		}

		if (metadata != null && maxLength == Integer.MAX_VALUE) {
			maxLength = metadata.size();
			if (maxLength > 0 && maxLength < Integer.MAX_VALUE) {
				if (schema == null)
					schema = new PropertiesSchema();
				schema.setMaxLength(Integer.valueOf(maxLength));
			}
		}

		if (minLength > 0) {
			if (minLength > 0 && minLength > 0) {
				if (schema == null)
					schema = new PropertiesSchema();
				schema.setMinLength(Integer.valueOf(minLength));
			}
		}
		return schema;
	}

	private void addRestPropertiesToSchema(JsonSchema propertySchema, RestProperty restProperty)
	{
		if (restProperty != null) 
		{
			String description = restProperty.description();
			if (StringUtils.hasText(description))
				propertySchema.setDescription(description);

			boolean readOnly = restProperty.readOnly();
			if (readOnly)
				propertySchema.setReadonly(Boolean.valueOf(readOnly));

			boolean required = restProperty.required();
			if (required)
				propertySchema.setRequired(Boolean.valueOf(required));
		}
	}

	private JsonSchema processRequiredFields(JsonSchema schema)
	{
    	ObjectSchema objectSchema = schema.asObjectSchema();
    	if (objectSchema == null)
    		return schema;
    	Map<String, JsonSchema> properties = objectSchema.getProperties();
    	PPlusJsonSchema pplusSchema = new PPlusJsonSchema(schema);
    	Set<String> required = getRequired(properties);
    	pplusSchema.setRequired(required);
    	return pplusSchema;
	}

	private Set<String> getRequired(Map<String, JsonSchema> properties)
	{
		Set<String> required = new HashSet<>();
		for (Entry<String, JsonSchema> property : properties.entrySet()) {
			JsonSchema propSchema = property.getValue();
			if (propSchema.getRequired() != null && propSchema.getRequired().booleanValue()) {
				propSchema.setRequired(null);
				required.add(property.getKey());
			}
		}
	
		return required.size() == 0 ? null : required;
	}
	
}

