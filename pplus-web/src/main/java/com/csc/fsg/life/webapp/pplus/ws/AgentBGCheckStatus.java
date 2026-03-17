package com.csc.fsg.life.webapp.pplus.ws;

import jakarta.jws.WebMethod;
import jakarta.jws.WebParam;
import jakarta.jws.WebResult;
import jakarta.jws.WebService;
import jakarta.jws.soap.SOAPBinding;
import jakarta.jws.soap.SOAPBinding.ParameterStyle;

import com.csc.fsg.life.biz.exception.BusinessException;
/* Modifications: ENH1250, T0202 */

@WebService
public interface AgentBGCheckStatus {
    @WebMethod(action = "status",operationName="statusCheck")
    @SOAPBinding(parameterStyle=ParameterStyle.BARE)
	public @WebResult(name="statusResponse") StatusResponse status(@WebParam(name="statusRequest") StatusRequest statusRequest) throws BusinessException;
}
