package com.csc.fsg.life.pplus.test;

import org.springframework.beans.factory.BeanFactory;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.common.config.CommonApplicationConfigBean;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.InquiryRequest;
import com.csc.fsg.life.pplus.arch.service.ProducerDemographicsService;
import com.csc.fsg.life.pplus.producer.bo.AddressDetail;

/* Modifications: T0140, T0106, T0158 */

/**
 * Sample class to be used for running a service.
 */
public class ServiceRunner
{
    /**
     * Spring's bean factory that contains references to business objects
     * and services.
     */
    private BeanFactory _beanFactory = null;

    public static void main(String[] args)
    {
        try {
            new ServiceRunner().runService();
        } catch(Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Create the ServiceRunner class and perform any initialization
     * required to execute business services.  This includes loading
     * Spring's bean factory and initializing the rules manager.
     */
    public ServiceRunner()
    {
        _beanFactory = loadBeanFactory();
    }

    /**
     * Run a sample service by doing the following:
     *
     * <ul>
     *   <li>Get the UserContext from Spring
     *   <li>Get the service class from Spring
     *   <li>Get the input objects from Spring
     *   <li>Initialize the input objects
     *   <li>Set the input field values
     *   <li>Build the service parameter
     *   <li>Invoke the service
     * </ul>
     *
     * @throws BusinessException    error occurred while processing service
     */
    @SuppressWarnings("unchecked")
	public void runService() throws BusinessException
    {
        UserContext userContext = buildUserContext();

        // get the Values service from spring's bean factory
        ProducerDemographicsService demographicChangeService = (ProducerDemographicsService)_beanFactory.getBean("producerDemographicsService");

        // get the InquiryRequest business object from spring's bean factory
        InquiryRequest inquiryChangeRequest = (InquiryRequest)_beanFactory.getBean("inquiryRequest");

        // initialize the InquiryRequest object
        inquiryChangeRequest.init(userContext);

        // set field values
        inquiryChangeRequest.setCompanyCode("WIZ");
        inquiryChangeRequest.setMasterId("MasterId");

        // build the service parameter and invoke service
        ServiceParam param = buildServiceParam(userContext);
        AddressDetail addressDetail = (AddressDetail)demographicChangeService.inquire(param, inquiryChangeRequest);
        String cityCode = addressDetail.getCityCode();
        if (cityCode == null)
        	System.out.println("cityCode not available.");
    }

    /**
     * Loads the Spring context files and returns a reference
     * to the bean factory.
     *
     * @return BeanFactory  Spring BeanFactory
     */
    private BeanFactory loadBeanFactory()
    {
        ClassPathXmlApplicationContext appContext =
            new ClassPathXmlApplicationContext(new String[] {"applicationContext.xml", "serviceContext.xml", "pplusConfigContext.xml", "envContext.xml", "copyObjectContext.xml"});
        return (BeanFactory) appContext;
    }

    /**
     * Create a user context and set the environment and user id.
     *
     * @return UserContext  context for the current user
     */
    private UserContext buildUserContext()
    {
        // get the user context
        UserContext userContext = (UserContext)_beanFactory.getBean("userContext");

        // set the environment on the UserContext
        CommonApplicationConfigBean appContext =
            (CommonApplicationConfigBean)_beanFactory.getBean("AppConfigContext");
        userContext.setApplicationEnvironmentBean(appContext.getEnvironment("PPLDVLB"));

        // set the user id on the UserContext
        userContext.setUserId("ranandji");

        return userContext;
    }

    /**
     * Builds the parameter object required for invoking business
     * services.
     *
     * @return ServiceParam parameter object needed for service invocation
     */
    private ServiceParam buildServiceParam(UserContext userContext)
    {
        ServiceParam param = new ServiceParam();
        param.setUserContext(userContext);
        param.setErrorOverrideInd("N");
        param.setRealtimeInd("R");

        return param;
    }
}