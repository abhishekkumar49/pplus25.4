package com.csc.fsg.life.tools.pplusgen.gen;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.apache.velocity.app.VelocityEngine;
import org.springframework.beans.factory.NoSuchBeanDefinitionException;
import org.springframework.context.ApplicationContext;
import org.springframework.dao.DataAccessException;
import org.springframework.security.acls.domain.GrantedAuthoritySid;
import org.springframework.security.acls.domain.ObjectIdentityImpl;
import org.springframework.security.acls.model.Acl;
import org.springframework.security.acls.model.AclDataAccessException;
import org.springframework.security.acls.model.AclService;
import org.springframework.security.acls.model.ObjectIdentity;
import org.springframework.security.acls.model.Sid;

import com.csc.fsg.life.dataaccess.bo.UseCaseButtonAuthorizationModel;
import com.csc.fsg.life.dataaccess.bo.UseCaseFieldAuthorizationModel;
import com.csc.fsg.life.dataaccess.config.GeneratorDataAccessConfigBean;
import com.csc.fsg.life.dataaccess.dao.UseCaseButtonAuthorizationDAO;
import com.csc.fsg.life.dataaccess.dao.UseCaseFieldAuthorizationDAO;
import com.csc.fsg.life.security.authorization.bo.EnvironmentCompanyModel;
import com.csc.fsg.life.security.authorization.common.AuthorityCache;
import com.csc.fsg.life.security.authorization.common.AuthorityKey;
import com.csc.fsg.life.security.authorization.dao.AuthorizationDAO;
import com.csc.fsg.life.security.authorization.permissions.PermissionsList;
import com.csc.fsg.life.security.authorization.resourceidentity.AclIdentity;
import com.csc.fsg.life.security.authorization.resourceidentity.ButtonAclIdentity;
import com.csc.fsg.life.security.authorization.resourceidentity.FieldAclIdentity;
import com.csc.fsg.life.tools.xgen2.MasterCodeGenerator;
import com.csc.fsg.life.tools.xgen2.UseCaseGenerator;
import com.csc.fsg.life.tools.xgen2.common.GenException;
import com.csc.fsg.life.tools.xgen2.common.XGenProperties;
import com.csc.fsg.life.tools.xgen2.gen.AbstractCodeGenerator;
import com.csc.fsg.life.tools.xgen2.gen.BackingBeanGenerator;
import com.csc.fsg.life.tools.xgen2.gen.BaseViewGenerator;
import com.csc.fsg.life.tools.xgen2.gen.BusinessObjectGenerator;
import com.csc.fsg.life.tools.xgen2.gen.ExistingBusinessObjectInterfaceGenerator;
import com.csc.fsg.life.tools.xgen2.gen.FieldMetaDataGenerator;
import com.csc.fsg.life.tools.xgen2.gen.HTMLGenerator;
import com.csc.fsg.life.tools.xgen2.gen.JSFGenerator;
import com.csc.fsg.life.tools.xgen2.gen.NavigationItemGenerator;
import com.csc.fsg.life.tools.xgen2.gen.ServiceGenerator;
import com.csc.fsg.life.tools.xgen2.gen.testcond.TestConditionsGenerator;
import com.csc.fsg.life.tools.xgen2.model.AbstractCodeSpec;
import com.csc.fsg.life.tools.xgen2.model.FieldSpec;
import com.csc.fsg.life.tools.xgen2.model.UseCaseSpec;
import com.csc.fsg.life.tools.xgen2.parser.ParseException;

/* Modifications: ENH1220P */

/**
 * Generates the artifacts required by an PPLUS business event.
 */
public class PPlusCodeGenerator extends AbstractCodeGenerator implements MasterCodeGenerator {
   
	private static VelocityEngine velocityEngine = new VelocityEngine();
	private ApplicationContext applicationContext;

	static {
	    // initialize Velocity
        try {
        	velocityEngine.setProperty(VelocityEngine.RESOURCE_LOADER, "class");
            velocityEngine.setProperty("class.resource.loader.class",
                    "org.apache.velocity.runtime.resource.loader.ClasspathResourceLoader");
            velocityEngine.setProperty("class.resource.loader.cache", "true");
            velocityEngine.init();        	  
            
        } 
        catch (Exception e) {
            e.printStackTrace();
        }
	}
	
//	private DataCollectGenerator dcgen;
	private NavigationItemGenerator navItemGen;
	private FieldMetaDataGenerator metaGen;
    //private AvmPageFieldInformationGenerator avmPageFieldInfoGen;
    private PageFieldButtonInformationGenerator maskPageFieldInfoGen;
    //private ExistingBusinessObjectInterfaceGenerator existingBOInterfaceGen;
	
    /**
     * Default constructor.
     */
    public PPlusCodeGenerator() {
        super();
    }
    
    protected void setApplicationContext(ApplicationContext applicationContext)
	{
		this.applicationContext = applicationContext;
	}

	/**
	   Perform any generation or cleanup needed after all 
	   files are processed.
	**/
	public void finish()
		throws GenException
	{
/*		if (dcgen != null) {
			try {
				dcgen.saveMap();
				bumpNumGenerated();
			}
			catch(IOException ioe) {
				reportGenFailure("Faces DC Generator", ioe);
				throw new GenException(ioe);
			}
		}
*/		
     if (navItemGen != null) {
         try {
             navItemGen.saveMap();
             bumpNumGenerated();
         }
         catch(IOException ioe) {
             reportGenFailure("NavigationItems Generator", ioe);
             throw new GenException(ioe);
         }
     }
     /*if (secResGen != null) {
         try {
             secResGen.saveMap();
             bumpNumGenerated();
         }
         catch(IOException ioe) {
             reportGenFailure("NavigationItems Generator", ioe);
             throw new GenException(ioe);
         }
     }*/
     /*
	     if (avmPageFieldInfoGen != null) {
	         try {
	             avmPageFieldInfoGen.saveMap();
	             bumpNumGenerated();
	         }
	         catch(IOException ioe) {
	             reportGenFailure("AvmPageFieldInformation Generator", ioe);
	             throw new GenException(ioe);
	         }
	     }
	     */
	     
	     
	     if (maskPageFieldInfoGen != null) {
	         try {
	             maskPageFieldInfoGen.saveMap();
	             bumpNumGenerated();
	         }
	         catch(IOException ioe) {
	             reportGenFailure("MaskPageFieldInformation Generator", ioe);
	             throw new GenException(ioe);
	         }
	     }
	     
		if (metaGen != null) {
			try {
				metaGen.saveMap();
			}
			catch(IOException ioe) {
				reportGenFailure("MetaData Generator", ioe);
				throw new GenException(ioe);
			}
		}
		
		/*if (existingBOInterfaceGen != null) {
			try {
				// save off existing BO XML file
				existingBOInterfaceGen.saveMap();
				bumpNumGenerated();
				//generate the new Existing BO Interfaces
				existingBOInterfaceGen.generateObjects(this);
			}
			catch(IOException ioe) {
				reportGenFailure("Existing BO Interface Generator", ioe);
				throw new GenException(ioe);
			}
		}*/
	}
    
    
    /**
     **/
    public void generate(UseCaseSpec spec, AbstractCodeGenerator shell) throws Exception {
        generate(spec);
    }

    /**
     * Generate the code by creating instances of all the necessary generators.
     * 
     * @param pplusspec
     *            usecase spec from parser
     * @exception
     */
    public void generate(UseCaseSpec pplusspec) throws Exception {
        if (isDebug()) {
            System.out.println("Templates: " + getTemplateDir());
            System.out.println("Biz Dir:   " + getBizOutputDir(pplusspec.getPtPackage()));
            System.out.println("Web Dir :   " + getWebOutputDir(pplusspec.getPtSubPackage()));
        }

        resetNumGenerated();

        long startGen, endGen;
        
        buildAuthorizationData(pplusspec);

        // htmlfile option indicates if we are generating everything
        // or just preview only
        if (m_props.getGenerateHtml() == null) {

            // do we need to generate the business objects?
            if (pplusspec.generateBO()) {
                if (isDebug())
                    System.out.println("---- Running Generator: BO ----");
                startGen = System.currentTimeMillis();

                BusinessObjectGenerator gen = new BusinessObjectGenerator(velocityEngine, applicationContext);
                gen.setProps(m_props);
                gen.generate(pplusspec, this);

                endGen = System.currentTimeMillis();
                UseCaseGenerator.profileLog(1, "BO Generator: " + (endGen - startGen));
            }

            if (m_props.getPerformGenerator(XGenProperties.PERFORM_JSF_GENERATOR)) {
                if (isDebug())
                    System.out.println("---- Running Generator: JSF ----");
                startGen = System.currentTimeMillis();

                BaseViewGenerator gen = new JSFGenerator(velocityEngine);
                gen.setProps(m_props);
                gen.generate(pplusspec, this);

                // generate navigation items
                if (navItemGen == null)
                	navItemGen = new NavigationItemGenerator(velocityEngine);
                navItemGen.setProps(m_props);
                navItemGen.generate(pplusspec, this);
                
                if (m_props.generateUsiExportFile()) {
                	// generate mask page field information
                	if (maskPageFieldInfoGen == null)
                		maskPageFieldInfoGen = new PageFieldButtonInformationGenerator(velocityEngine);
                	maskPageFieldInfoGen.setProps(m_props);
                	maskPageFieldInfoGen.generate(pplusspec, this);
                }
                
                endGen = System.currentTimeMillis();
                UseCaseGenerator.profileLog(1, "JSF Generator: " + (endGen - startGen));
                
            }

            if (m_props.getPerformGenerator(XGenProperties.PERFORM_SERVICE_GENERATOR)) {
                if (isDebug())
                    System.out.println("---- Running Generator: Service ----");
                startGen = System.currentTimeMillis();

                ServiceGenerator gen = new ServiceGenerator(velocityEngine);
                gen.setProps(m_props);
                gen.generate(pplusspec, this);

                endGen = System.currentTimeMillis();
                UseCaseGenerator.profileLog(1, "Service Generator: " + (endGen - startGen));
            }

            if (m_props.getPerformGenerator(XGenProperties.PERFORM_BACKINGBEAN_GENERATOR)) {
                if (isDebug())
                    System.out.println("---- Running Generator: Backing Bean ----");
                startGen = System.currentTimeMillis();

                BackingBeanGenerator gen = new BackingBeanGenerator(velocityEngine, applicationContext);
                gen.setProps(m_props);
                gen.generate(pplusspec, this);

                endGen = System.currentTimeMillis();
                UseCaseGenerator.profileLog(1, "Backing Bean Generator: " + (endGen - startGen));
            }

            if (m_props.getPerformGenerator(XGenProperties.PERFORM_DEVELOPERSCHKLST_GENERATOR)) {
                if (isDebug())
                    System.out.println("---- Running Generator: DEV CHKLIST ----");
                startGen = System.currentTimeMillis();
                // DevelopersChecklistGenerator gen = new
                // DevelopersChecklistGenerator();
                // gen.setProps(m_props);
                // gen.generate(pplusspec, this);
                endGen = System.currentTimeMillis();
                UseCaseGenerator.profileLog(1, "Dev Checklist Generator: " + (endGen - startGen));
            }

            if (m_props.getPerformGenerator(XGenProperties.PERFORM_TESTCONDITION_GENERATOR)) {
                if (isDebug())
                    System.out.println("---- Running Generator: TEST COND ----");
                startGen = System.currentTimeMillis();
                
                TestConditionsGenerator gen = new PPlusTestConditionsGenerator(velocityEngine);
                gen.setProps(m_props);
                gen.generate(pplusspec, this);
                
                endGen = System.currentTimeMillis();
                UseCaseGenerator.profileLog(1, "Test Cond Generator: " + (endGen - startGen));
            }

            if (m_props.getPerformGenerator(XGenProperties.PERFORM_METADATA_GENERATOR)) {
                if (isDebug())
                    System.out.println("---- Running Generator: METADATA ----");
                startGen = System.currentTimeMillis();
                
                if(metaGen == null)
                	metaGen = new FieldMetaDataGenerator();
                
                metaGen.setProps(m_props);
                metaGen.generate(pplusspec, this);
                endGen = System.currentTimeMillis();
                UseCaseGenerator.profileLog(1, "MetaData Generator: " + (endGen - startGen));
            }
            
           /* if (existingBOInterfaceGen == null)
            	existingBOInterfaceGen = new ExistingBusinessObjectInterfaceGenerator(velocityEngine, applicationContext);
            existingBOInterfaceGen.setProps(m_props);
            existingBOInterfaceGen.generate(pplusspec, this);*/

        } else {
            if (m_props.getPerformGenerator(XGenProperties.PERFORM_HTML_GENERATOR)) {
                if (isDebug())
                    System.out.println("---- Running Generator: HTML ----");
                startGen = System.currentTimeMillis();

                BaseViewGenerator gen = new HTMLGenerator(velocityEngine);
                gen.setProps(m_props);
                gen.generate(pplusspec, this);

                endGen = System.currentTimeMillis();
                UseCaseGenerator.profileLog(1, "HTML Generator: " + (endGen - startGen));
            }
        }

        System.out.println("   Generated " + getNumGenerated() + " of " + getNumGenerateRequests()
                + " files.");

        // If all failed, then give them a usage message.
        if (getNumGenerated() < 1)
            usage();
    }

    /**
     * Turns a name (group, field, etc.) into a valid identifier.
     * 
     * @param s
     *            The name to convert
     * @param spec
     *            The object the name is on.
     */
    public String nameToId(String s, AbstractCodeSpec spec) {
        // If this is a field spec and it is the effective date.
        if (spec instanceof FieldSpec) {
            FieldSpec fs = (FieldSpec) spec;
            if (fs.getDataType() == FieldSpec.DATATYPE_DATE_EFFECTIVE)
                return "processDate";
        }

        // Else, fallback on the core functionality.
        return null;
    }
    
    private void buildAuthorizationData(UseCaseSpec useCaseSpec)
    		throws GenException
    	{
    		try {
    			GeneratorDataAccessConfigBean configBean = applicationContext.getBean(GeneratorDataAccessConfigBean.class);
    			AuthorizationDAO authorizationDao = applicationContext.getBean(AuthorizationDAO.class);

    			String applId = configBean.getApplicationId();
    			List<EnvironmentCompanyModel> envCompanyList = authorizationDao.selectSecureEnvironmentCompanyList(applId);

    			List<String> roles = authorizationDao.selectActiveRoleIdsForApplication(applId);
    			List<Sid> sids = new ArrayList<>();
    			for (String role : roles)
    				sids.add(new GrantedAuthoritySid(role));

    			UseCaseFieldAuthorizationModel fieldModel = applicationContext.getBean(UseCaseFieldAuthorizationModel.class);
    			fieldModel.setApplId(applId);
    			fieldModel.setUseCaseId(useCaseSpec.getUseCaseId());
    			UseCaseFieldAuthorizationDAO fieldDao = applicationContext.getBean(UseCaseFieldAuthorizationDAO.class);
    			List<UseCaseFieldAuthorizationModel> fieldAuthorizationDataList = fieldDao.selectUseCaseFieldAuthorizationData(fieldModel);

    			Set<String> securedFieldNames = getSecuredFieldNames(envCompanyList, fieldAuthorizationDataList, sids);
    			useCaseSpec.addSecuredFieldNames(securedFieldNames);

    			UseCaseButtonAuthorizationModel buttonModel = applicationContext.getBean(UseCaseButtonAuthorizationModel.class);
    			buttonModel.setApplId(applId);
    			buttonModel.setUseCaseId(useCaseSpec.getUseCaseId());
    			UseCaseButtonAuthorizationDAO buttonDao = applicationContext.getBean(UseCaseButtonAuthorizationDAO.class);
    			List<UseCaseButtonAuthorizationModel> buttonAuthorizationDataList = buttonDao.selectUseCaseButtonAuthorizationData(buttonModel);

    			Set<String> securedButtonNames = getSecuredButtonNames(envCompanyList, buttonAuthorizationDataList, sids);
    			useCaseSpec.addSecuredButtonNames(securedButtonNames);
    		}
    		catch (NoSuchBeanDefinitionException e) {
    			System.out.println("The security aspect will be disabled, because Data Access components are not available");
    		}
    		catch (DataAccessException e) {
    			throw new ParseException(e.getMostSpecificCause().getMessage());
    		}
    	}

	private Set<String> getSecuredFieldNames(List<EnvironmentCompanyModel> envCompanyList, List<UseCaseFieldAuthorizationModel> fieldAuthorizationDataList, List<Sid> sids)
		throws GenException
	{
		Set<String> fieldNames = new HashSet<>();
		Map<Long, String> fieldMap = new HashMap<>();
		AuthorityCache authorityCache = applicationContext.getBean(AuthorityCache.class);

		List<ObjectIdentity> fieldResources = new ArrayList<>();
		for (UseCaseFieldAuthorizationModel fieldData : fieldAuthorizationDataList) {
			for (EnvironmentCompanyModel envCompany : envCompanyList) {
				String environment = envCompany.getEnvironment();
				String companyCode = envCompany.getCompanyCode();
				String useCaseId = fieldData.getUseCaseId();
				String fieldFullName = fieldData.getFullBoName();

				FieldAclIdentity resource = FieldAclIdentity.getInstance(environment, companyCode, useCaseId, fieldFullName);
				AuthorityKey key = resource.getAuthorityKey();
				AclIdentity resourceWithId = authorityCache.getAuthority(key);
				if (resourceWithId != null) {
					fieldMap.put(resourceWithId.getId(), fieldFullName);
					fieldResources.add(new ObjectIdentityImpl(resourceWithId));
				}
			}
		}

		if (fieldResources.isEmpty())
			return fieldNames;

		Map<ObjectIdentity, Acl> aclMap = null;
		try {
			AclService aclService = applicationContext.getBean(AclService.class);
			aclMap = aclService.readAclsById(fieldResources, sids);
		}
		catch (AclDataAccessException e) {
			aclMap = new HashMap<>();
		}
		catch (DataAccessException e) {
			e.printStackTrace();
			throw new GenException("Unable to evaluate Field security due to an exception on retrieval of the ACL from database. "
								 + "Access to the requested resource will be denied. The original error message is: "
								 + e.getMessage());
		}

		if (aclMap == null || aclMap.isEmpty())
			return fieldNames;

		for (ObjectIdentity fieldResource : fieldResources) {
			Acl fieldAcl = aclMap.get(fieldResource);
			if (fieldAcl != null && isSecuredField(fieldAcl, sids)) {
				String fieldFullName = fieldMap.get(fieldResource.getIdentifier());
				fieldNames.add(fieldFullName);
			}
		}

		return fieldNames;
	}

	private boolean isSecuredField(Acl acl, List<Sid> sids)
		throws GenException
	{
		boolean isSecured = false;

		try {
			for (int i = 0, n = sids.size(); i < n; i++) {
				List<Sid> currentSid = sids.subList(i, i + 1);
				try {
					// Return value from isGranted() is irrelevant here: as long
					// as AclDataAccessException was not thrown, a matching ACE
					// has been found in the provided ACL
					acl.isGranted(PermissionsList.EXCLUSIVE_READ, currentSid, false);
					isSecured = true;
				}
				catch (AclDataAccessException e) {
					// No matching ACE found
				}

				if (!isSecured) {
					try {
						isSecured = acl.isGranted(PermissionsList.FULL, currentSid, false);
					}
					catch (AclDataAccessException e) {
						// No matching ACE found
					}
				}

				if (isSecured)
					break;
			}
		}
		catch (DataAccessException e) {
			e.printStackTrace();
			throw new GenException("Unable to evalueate security due to an exception on retrieval of the ACL from database. "
								 + "Access to the requested resource will be denied. The original error message is: "
								 + e.getMessage());
		}

		return isSecured;
	}

	private Set<String> getSecuredButtonNames(List<EnvironmentCompanyModel> envCompanyList, List<UseCaseButtonAuthorizationModel> buttonAuthorizationDataList, List<Sid> sids)
		throws GenException
	{
		Set<String> buttonNames = new HashSet<>();
		Map<Long, String> buttonMap = new HashMap<>();
		AuthorityCache authorityCache = applicationContext.getBean(AuthorityCache.class);

		List<ObjectIdentity> buttonResources = new ArrayList<>();
		for (UseCaseButtonAuthorizationModel buttonData : buttonAuthorizationDataList) {

			for (EnvironmentCompanyModel envCompany : envCompanyList) {
				String environment = envCompany.getEnvironment();
				String companyCode = envCompany.getCompanyCode();
				String useCaseId = buttonData.getUseCaseId();
				String buttonName = buttonData.getButtonName();

				ButtonAclIdentity resource = ButtonAclIdentity.getInstance(environment, companyCode, useCaseId, buttonName);
				AuthorityKey key = resource.getAuthorityKey();
				AclIdentity resourceWithId = authorityCache.getAuthority(key);
				if (resourceWithId != null) {
					buttonMap.put(resourceWithId.getId(), buttonName);
					buttonResources.add(new ObjectIdentityImpl(resourceWithId));
				}
			}
		}

		if (buttonResources.isEmpty())
			return buttonNames;

		Map<ObjectIdentity, Acl> aclMap = null;
		try {
			AclService aclService = applicationContext.getBean(AclService.class);
			aclMap = aclService.readAclsById(buttonResources, sids);
		}
		catch (AclDataAccessException e) {
			aclMap = new HashMap<>();
		}
		catch (DataAccessException e) {
			e.printStackTrace();
			throw new GenException("Unable to evaluate Button security due to an exception on retrieval of the ACL from database. "
								 + "Access to the requested resource will be denied. The original error message is: "
								 + e.getMessage());
		}

		if (aclMap == null || aclMap.isEmpty())
			return buttonNames;

		for (ObjectIdentity buttonResource : buttonResources) {
			Acl buttonAcl = aclMap.get(buttonResource);
			if (buttonAcl != null && isSecuredButton(buttonAcl, sids)) {
				String buttonName = buttonMap.get(buttonResource.getIdentifier());
				buttonNames.add(buttonName);
			}
		}

		return buttonNames;
	}	

	private boolean isSecuredButton(Acl acl, List<Sid> sids)
		throws GenException
	{
		boolean isSecured = false;

		try {
			for (int i = 0, n = sids.size(); i < n; i++) {
				List<Sid> currentSid = sids.subList(i, i + 1);
				try {
					isSecured = !acl.isGranted(PermissionsList.GENERAL, currentSid, false);
				}
				catch (AclDataAccessException e) {
					// No matching ACE found
				}

				if (isSecured)
					break;
			}
		}
		catch (DataAccessException e) {
			e.printStackTrace();
			throw new GenException("Unable to evalueate security due to an exception on retrieval of the ACL from database. "
								 + "Access to the requested resource will be denied. The original error message is: "
								 + e.getMessage());
		}

		return isSecured;
	}
}
