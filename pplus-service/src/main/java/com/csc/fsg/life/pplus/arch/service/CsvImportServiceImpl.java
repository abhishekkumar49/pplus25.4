package com.csc.fsg.life.pplus.arch.service;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.ResourceBundle;

import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;

import com.csc.fsg.life.biz.bo.BatchEventTrxReport;
import com.csc.fsg.life.biz.bo.BatchInputItem;
import com.csc.fsg.life.biz.bo.XgErrorArea;
import com.csc.fsg.life.biz.bo.XgErrorAreaErrorArray;
import com.csc.fsg.life.biz.bo.XgreposModel;
import com.csc.fsg.life.biz.bo.XgreposModelImpl;
import com.csc.fsg.life.biz.copyobject.CopyObjectException;
import com.csc.fsg.life.biz.copyobject.XgErrorAreaCopyObject;
import com.csc.fsg.life.biz.dao.DuplicateMessageKeyException;
import com.csc.fsg.life.biz.dao.XgreposDAO;
import com.csc.fsg.life.biz.dao.XgreposDAOImpl;
import com.csc.fsg.life.biz.exception.BusinessException;
import com.csc.fsg.life.biz.meta.ServiceMetaData;
import com.csc.fsg.life.biz.service.BasicErrorMessageManager;
import com.csc.fsg.life.biz.service.BatchEventServiceImpl;
import com.csc.fsg.life.biz.service.BatchId;
import com.csc.fsg.life.biz.service.BusinessServiceException;
import com.csc.fsg.life.biz.service.ErrorMessageManager;
import com.csc.fsg.life.biz.service.ServiceManager;
import com.csc.fsg.life.biz.service.ServiceManagerException;
import com.csc.fsg.life.biz.service.ServiceManagerInput;
import com.csc.fsg.life.biz.service.ServiceParam;
import com.csc.fsg.life.context.UserContext;
import com.csc.fsg.life.pplus.arch.bo.XgbatchTempModel;
import com.csc.fsg.life.pplus.arch.bo.XgbatchTempModelImpl;
import com.csc.fsg.life.pplus.arch.dao.XgbatchTempDAO;
import com.csc.fsg.life.pplus.arch.dao.XgbatchTempDAOImpl;

/* Modifications: T0202, ENH1273 */

@Service("csvImportService")
public class CsvImportServiceImpl
	extends BatchEventServiceImpl
	implements CsvImportService
{
	private static final long serialVersionUID = 948756037189357305L;
	
	private static final ResourceBundle messages = ResourceBundle.getBundle("com.csc.fsg.life.pplus.arch.service.CsvImportService");

	private static final int INITIAL_STREAM_BUFFER_LENGTH = 4096;
	private static final int MAX_PERSISTED_CHUNK_LENGTH = 32000;
	
	/**
	 * Setting this flag to <em>true</em> will prevent deletion of transient
	 * rows in XGREPOS and XGBATCH_TEMP, when a Batch Event is marked as
	 * received. Instead, value of RESPONSE_STATUS in all corresponding XGREPOS
	 * rows will be set to "R".
	 */
	private boolean isDebugMode = false;
	
	/**
	 * @return Current value of the property <em>debugMode</em>.
	 */
	public boolean isDebugMode()
	{
		return isDebugMode;
	}

	/**
	 * @param isDebugMode
	 *        New value of the property <em>debugMode</em>.
	 */
	public void setDebugMode(boolean isDebugMode)
	{
		this.isDebugMode = isDebugMode;
	}

	/**
	 * Default constructor.
	 */
	public CsvImportServiceImpl()
	{
		eventId = EVENT_ID;
	}

	/**
	 * Initiate the import process. Three distinct steps need to be successfully
	 * completed in order to accomplish this:
	 * <ol>
	 * <li>The serialized import data is temporarily saved, so that it can be
	 * later restored and used to produce a copy of each import file, augmented
	 * with status/error messages.</li>
	 * <li>The import data formated as series of copy objects is written into
	 * XGREPOS table</li>
	 * <li>Instructions are issued to ServiceManager to start the import process
	 * </li>
	 * </ol>
	 * 
	 * @param param
	 *        User session-specific run-time information.
	 * 
	 * @param importData
	 *        The list of copy objects containing all of the imported data.
	 * 
	 * @param importInput
	 *        Parsed csv data in serialized format. This data needs to be
	 *        persisted until the user looks at import results. Multiple
	 *        occurrences of <em>importInput</em> may be supplied to this
	 *        method. This paramter is optional; if omitted, no data will be
	 *        persisted.
	 * 
	 * @return Key information used to uniquely identify the invoked Batch
	 *         Event.
	 * 
	 * @exception BusinessException
	 */
	public BatchId submitImportEvent(ServiceParam param, List<BatchInputItem> importData, Serializable... importInput)
		throws BusinessException
	{
		String eventMode = ServiceManagerInput.EVENT_MODE_ADD;
		ServiceManagerInput smi = null;
		if(importData.size() > 0){
			BatchInputItem batchInputItem = importData.get(0);
			if(batchInputItem.getTrxType() != null && !batchInputItem.getTrxType().equalsIgnoreCase(""))
				eventMode = batchInputItem.getTrxType();
		}
		smi = new ServiceManagerInput(param, eventId, this, eventMode);
		
		smi.setEventName("CsvImportService.submitImportEvent");

		for (int i = 0, n = importData.size(); i < n; i++)
			smi.addInputObject(importData.get(i));

		smi.setEventId("BATCH");
		smi.setEventBatchOrigin(EVENT_ID);

		return invoke(smi, param, importInput);
	}
	
	private BatchId invoke(ServiceManagerInput smi, ServiceParam param, Serializable... importInput) throws BusinessException {
		int retryCount = 0;
		while (true) {
			BatchId batchId = generateBatchId();
			if (importInput.length > 0)
				persistImportInput(param, batchId, importInput);

			try {
				log.info("Invoking batch event with batchId : "+batchId);
				invokeBatchEvent(param, smi, batchId);
				return batchId;
			}
			catch (DuplicateMessageKeyException e) {
				if (++retryCount > ServiceManager.MAX_DUPLICATE_MESSAGE_KEY_RETRIES) {
					log.error(e.getCause());
					throw new ServiceManagerException("Error inserting record into XGREPOS due to duplicate key: "
													 + batchId.getMessageKey());
				}
				else {
					log.info("Duplicate message key value detected: "
						   + batchId.getMessageKey()
						   + "; new message key will be generated for this event");
				}
			}
		}
	}

	/**
	 * Persist serialized input data, so that it can be later restored and used
	 * to produce a copy of each import file, augmented with status/error
	 * messages.
	 * 
	 * @param param
	 *        User session-specific run-time information.
	 * 
	 * @param batchId
	 *        Key information used to uniquely identify the invoked Batch Event.
	 * 
	 * @param importInput
	 *        The import data, which needs to be persisted until the user looks
	 *        at import results. Multiple occurrences of <em>importInput</em>
	 *        may be supplied to be persisted by this method.
	 * 
	 * @exception BusinessException
	 */
	private void persistImportInput(ServiceParam param, BatchId batchId, Serializable... importInput)
		throws BusinessException
	{
		byte[] bytes = serializeImportInput(importInput);
		List<XgbatchTempModel> xgbatchTempRows = buildXgbatchTempRows(batchId, bytes);

		try
		{
			XgbatchTempDAO dao = new XgbatchTempDAOImpl(param.getUserContext());
			dao.insertXGBATCHTEMP(xgbatchTempRows);
		}
		catch (DataAccessException e)
		{
			e.printStackTrace();
			throw new BusinessServiceException(e.getMostSpecificCause().getMessage());
		}
	}

	/**
	 * Serialize all objects contained by <em>importInput</em>, and return a
	 * byte array containing the serialized contents.
	 * 
	 * @param importInput
	 *        The import data, which needs to be persisted until the user looks
	 *        at import results. Multiple occurrences of <em>importInput</em>
	 *        may be supplied to be persisted by this method.
	 * 
	 * @return Byte array containing serialized contents of
	 *         <em>importInput.</em>
	 */
	private byte[] serializeImportInput(Serializable... importInput)
		throws BusinessException
	{
		ByteArrayOutputStream bytes = new ByteArrayOutputStream(INITIAL_STREAM_BUFFER_LENGTH);

		try
		{
			ObjectOutputStream output = new ObjectOutputStream(bytes);
			output.writeObject(importInput);
			output.close();
		}
		catch (IOException e)
		{
			e.printStackTrace();
			throw new BusinessServiceException(e.getMessage());
		}

		return bytes.toByteArray();
	}

	/**
	 * Construct a list of model objects, each corresponding to row in the table
	 * XGBATCH_TEMP, and representing serialized input data, which needs to be
	 * temporarily persisted.
	 * 
	 * @param batchId
	 *        Key information used to uniquely identify the invoked Batch Event.
	 * 
	 * @param bytes
	 *        Byte array containing serialized contents of objects, which are
	 *        being temporarily persisted.
	 * 
	 * @return List of XGBATCH_TEMP models containing the serialized data.
	 */
	private List<XgbatchTempModel> buildXgbatchTempRows(BatchId batchId, byte[] bytes)
	{
		List<XgbatchTempModel> xgbatchTempRows = new ArrayList<XgbatchTempModel>();
		ByteArrayInputStream dataBytes = new ByteArrayInputStream(bytes);
		int sequenceNbr = 1;
		int readCount = 0;

		while (readCount >= 0)
		{
			byte[] chunk = new byte[MAX_PERSISTED_CHUNK_LENGTH];
			readCount = dataBytes.read(chunk, 0, MAX_PERSISTED_CHUNK_LENGTH);
			if (readCount > 0)
			{
				XgbatchTempModel model = new XgbatchTempModelImpl();
				model.setMessageKey(batchId.getMessageKey());
				model.setSequenceNo(new Integer(sequenceNbr++));
				model.setDataArea(chunk);
				xgbatchTempRows.add(model);
			}
		}

		return xgbatchTempRows;
	}

	/**
	 * Retrieve and return persisted serialized input data.
	 * 
	 * @param param
	 *        User session-specific run-time information.
	 * 
	 * @param batchId
	 *        Key information used to uniquely identify the invoked Batch Event.
	 * 
	 * @return The import data, which needed to be persisted. The data is
	 *         returned as an array, with each element corresponding to an
	 *         occurrence of the vararg parameter <em>importInput</em> in the
	 *         method
	 *         <em>persistImportInput(ServiceParam param, Serializable... importInput).</em>
	 * 
	 * @exception BusinessException
	 */
	public Serializable[] getPersistedImportInput(ServiceParam param, BatchId batchId)
		throws BusinessException
	{
		XgbatchTempModel model = new XgbatchTempModelImpl();
		model.setMessageKey(batchId.getMessageKey());
		List<XgbatchTempModel> xgbatchTempRows = null;

		try
		{
			XgbatchTempDAO dao = new XgbatchTempDAOImpl(param.getUserContext());
			xgbatchTempRows = dao.selectListFromXGBATCHTEMP(model);
		}
		catch (DataAccessException e)
		{
			e.printStackTrace();
			throw new BusinessServiceException(e.getMostSpecificCause().getMessage());
		}

		return reconstitutePersistedObjects(xgbatchTempRows);
	}

	/**
	 * Rebuild the original input objects from serialized data retrieved from
	 * the database.
	 * 
	 * @param xgbatchTempRows
	 *        List of row models retrieved from the database, and used as the
	 *        source of input for the process of deserialization.
	 * 
	 * @return Restored objects.
	 * 
	 * @exception BusinessException
	 */
	private Serializable[] reconstitutePersistedObjects(List<XgbatchTempModel> xgbatchTempRows)
		throws BusinessException
	{
		try
		{
			ByteArrayOutputStream bytes = new ByteArrayOutputStream(INITIAL_STREAM_BUFFER_LENGTH);
			for (int i = 0, n = xgbatchTempRows.size(); i < n; i++)
				bytes.write(xgbatchTempRows.get(i).getDataArea());

			ByteArrayInputStream byteStream = new ByteArrayInputStream(bytes.toByteArray());
			ObjectInputStream input = new ObjectInputStream(byteStream);
			Serializable[] importInput = (Serializable[]) input.readObject();
			return importInput;
		}
		catch (IOException e)
		{
			e.printStackTrace();
			throw new BusinessServiceException(e.getMessage());
		}
		catch (ClassNotFoundException e)
		{
			e.printStackTrace();
			throw new BusinessServiceException(e.getMessage());
		}
	}
	
	/**
	 * Clear any temporary data accumulated in the course of the import process,
	 * and used for purposes such as persisting of the input csv files, or
	 * communicating input data to Service Manager.
	 * 
	 * @param param
	 *        User session-specific run-time information.
	 * 
	 * @param batchId
	 *        Unique identifier of the Batch Event used to wrap all submitted
	 *        transaction into one unit of work.
	 * 
	 * @exception BusinessException
	 */
	@Override
	@ServiceMetaData(transaction = true)
	public void indicateBatchEventResponseReceived(ServiceParam param, BatchId batchId)
		throws BusinessException
	{
		if (isDebugMode)
		{
			super.indicateBatchEventResponseReceived(param, batchId);
		}
		else
		{
			clearTransientArtifacts(param, batchId);

			try
			{
				XgbatchTempDAO dao = new XgbatchTempDAOImpl(param.getUserContext());
				dao.deleteXGBATCHTEMP(batchId);
			}
			catch (DataAccessException e)
			{
				e.printStackTrace();
				throw new BusinessServiceException(e.getMostSpecificCause().getMessage());
			}
		}
	}
	
	/**
	 * This method will return all messages associated with all transactions in
	 * a Batch Event indicated by <code>batchId</code>. The method will first
	 * check whether the Batch Event processing is still active. If the method
	 * <em>public boolean
	 * isBatchEventActive(ServiceParam param, BatchId batchId)</em> returns
	 * true, an exception will be thrown. Otherwise the returned messages will
	 * be packaged into an instance of Map constructed as follows:
	 * <ol>
	 * <li>It will be keyed by SEQUENCE_NO; this key will be used to associate
	 * the corresponding Map entry with an actual transaction participating in
	 * the Batch Event</li>
	 * <li>Each element will wrap an object containing a flag
	 * isSuccessfullyCompleted (whose value will be set to true if the first
	 * byte of STATUS_CODE has value of "Y"), and a list of BusinessMessage,
	 * with each list element wrapping a message in the corresponding
	 * instance(s) of CXGERREC.</li>
	 * <li>It will be possible to report a successful completion, while
	 * returning warning messages.</li>
	 * </ol>
	 * 
	 * @param param
	 *        User session-specific run-time information.
	 * 
	 * @param batchId
	 *        Key information used to uniquely identify the invoked Batch Event.
	 * 
	 * @return The Batch Event messages.
	 * 
	 * @exception BusinessException
	 */
	public Map<Integer, BatchEventTrxReport> getBatchEventMessages(ServiceParam param, BatchId batchId)
		throws BusinessException
	{
		if (isBatchEventActive(param, batchId))
			throw new BusinessServiceException(messages.getString("batch_event_active_on_get_messages"));

		List<XgreposModel> cancelledRows = retrieveCancelledRows(param, batchId);
		List<XgreposModel> statusRows = retrieveStatusRows(param, batchId);

		return buildMessageMap(param, cancelledRows, statusRows);
	}
	
	/**
	 * Retrieve a list of XGREPOS rows representing cancelled transactions in
	 * Batch Event.
	 * 
	 * @param param
	 *        User session-specific run-time information.
	 * 
	 * @param batchId
	 *        Key information used to uniquely identify the invoked Batch Event.
	 * 
	 * @return A list of XGREPOS rows representing cancelled transactions in a
	 *         Batch Event (only rows with SUB_SEQ_NO = 0).
	 * 
	 * @exception BusinessException
	 */
	private List<XgreposModel> retrieveCancelledRows(ServiceParam param, BatchId batchId)
		throws BusinessException
	{
		List<XgreposModel> cancelledRows = null;
		try {
			XgreposDAO dao = new XgreposDAOImpl(param.getUserContext());
			cancelledRows = dao.selectBatchEventCancelledItems(batchId);
		}
		catch (DataAccessException e) {
			e.printStackTrace();
			throw new BusinessServiceException(e.getMostSpecificCause().getMessage());
		}

		return cancelledRows;
	}

	/**
	 * Retrieve a list of XGREPOS rows representing response status information
	 * returned from the host.
	 * 
	 * @param param
	 *        User session-specific run-time information.
	 * 
	 * @param batchId
	 *        Key information used to uniquely identify the invoked Batch Event.
	 * 
	 * @return The XGREPOS rows representing response status information
	 *         returned from the host.
	 * 
	 * @exception BusinessException
	 */
	@SuppressWarnings("unchecked")
	private List<XgreposModel> retrieveStatusRows(ServiceParam param, BatchId batchId)
		throws BusinessException
	{
		List<XgreposModel> statusRows = null;
		XgreposModel model = new XgreposModelImpl();
		model.setMessageKey(batchId.getMessageKey());
		model.setOperation(ServiceManager.OPERATION_RESPONSE);
		model.setSubSeqNo(Integer.valueOf(0));

		try {
			XgreposDAO dao = new XgreposDAOImpl(param.getUserContext());
			statusRows = dao.selectListFromXGREPOS(model);
		}
		catch (DataAccessException e) {
			e.printStackTrace();
			throw new BusinessServiceException(e.getMostSpecificCause().getMessage());
		}

		return statusRows;
	}
	
	/**
	 * Extract messages related to a Batch Event, and returned as a list of
	 * XGREPOS rows.
	 * 
	 * @param param
	 *        User session-specific run-time information.
	 * 
	 * @param cancelledRows
	 *        A list of XGREPOS rows representing cancelled transactions in a
	 *        Batch Event (only rows with SUB_SEQ_NO = 0).
	 * 
	 * @param statusRows
	 *        A list of XGREPOS rows containing status status information about
	 *        processed transactions (OPERATION = "R" and SUB_SEQ_NO = 0).
	 * 
	 * @return A map keyed by sequence number of each transaction within Batch
	 *         Event, and mapping them to an object containing both success
	 *         indicator, and a list of actual messages, if any have been
	 *         returned from the host system.
	 */
	private Map<Integer, BatchEventTrxReport> buildMessageMap(ServiceParam param, List<XgreposModel> cancelledRows, List<XgreposModel> statusRows)
		throws CopyObjectException
	{
		Map<Integer, BatchEventTrxReport> messageMap = new HashMap<Integer, BatchEventTrxReport>();

		for (XgreposModel cancelledRow : cancelledRows) {
			BatchEventTrxReport trxReport = new BatchEventTrxReport();
			messageMap.put(cancelledRow.getSequenceNo(), trxReport);
			trxReport.indicateCancelled();
		}

		UserContext userContext = param.getUserContext();
		for (XgreposModel statusRow : statusRows) {
			String status = statusRow.getStatusCode() + "  ";
			char firstChar = status.toUpperCase().charAt(0);

			// Ignore rows corresponding to transactions, which have not been
			// processed.
			if (firstChar == ' ')
				continue;

			BatchEventTrxReport trxReport = new BatchEventTrxReport();
			messageMap.put(statusRow.getSequenceNo(), trxReport);
			switch (firstChar) {
				case 'S':
					trxReport.indicateSkipped();
					break;
				case 'Y':
					trxReport.indicateSuccess();
					break;
				default:
					trxReport.indicateFailure();
					break;
			}
			
			// Look for messages only if the copybook name 
						// indicate that they have been returned from the host sysem.
			if (statusRow.getCopybookName() != null && statusRow.getCopybookName().equals("CXGERREC")
					&& statusRow.getEventImage().length > 9) {
				
				ErrorMessageManager errorMessageManager = userContext.getErrorMessageManager();
				if (errorMessageManager == null)
					errorMessageManager = new BasicErrorMessageManager();

				XgErrorArea errorArea = new XgErrorAreaCopyObject(userContext, statusRow.getEventImage());
				errorMessageManager.initErrors(errorArea, userContext);

				for (XgErrorAreaErrorArray errorItem : errorArea.getXgErrorAreaErrorArray()) {
					XgErrorAreaErrorArray error = (XgErrorAreaErrorArray) errorItem;
					String errorCode = error.getErrorCode();
					String longErrorMsg = errorMessageManager.buildErrorMessage(errorCode);
					String errorMsg = errorCode + " - " + longErrorMsg;
					trxReport.addMessage(errorMsg, error.getErrorFieldDisplacement());
				}
			}
		}

		return messageMap;
	}
}
