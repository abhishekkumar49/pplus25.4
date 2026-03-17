/**
 * 
 */
package com.csc.fsg.life.pplus.producttraining;

import java.util.ArrayList;
import java.util.List;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

import com.csc.fsg.life.pplus.producttraining.model.ProducerEntity;
import com.csc.fsg.life.pplus.producttraining.model.ProducerEntityId;
import com.csc.fsg.life.pplus.producttraining.model.ProducerName;
import com.csc.fsg.life.pplus.producttraining.model.ProducerTraining;
import com.csc.fsg.life.pplus.producttraining.model.ProducerTrainingRecord;
import com.csc.fsg.life.xg.common.log.LogConstants;

/**
 * @author aprasad23
 *
 */
public class ProducerTrainingRecordFactory {
	
	private List<ProducerTrainingRecord> producerTrainingRecords;
	private static final Log log = LogFactory.getLog(LogConstants.SERVER_LOG);
	
	/**
	 * lines has to be in sequence 5301 , 5302, 5303, 5316's
	 * identify the entity line and call to build entity object
	 * identify the entity-id line and call to build entity-id object
	 * identify the producer name line and call to build Producer name()
     * identify the training lines and for each line call to build training object and add to the 
     * collection of training records
	 * @param lines
	 * @return
	 * @throws Exception 
	 */
	public List<ProducerTrainingRecord> buildTrainingRecord(List<String> lines) throws Exception {
		
 		producerTrainingRecords =  new ArrayList<ProducerTrainingRecord>();	
		ProducerTrainingRecord record = null;
		int recordCount = 0;
		log.info("Building Product Training records...");
		for(String line : lines) 
		{
			if(line.startsWith("B") || line.startsWith("C") || line.startsWith("D")) 
			{
	        	int recordIdentifier = Integer.parseInt(line.substring(1, 5));
	        	switch (recordIdentifier) {

				case 5301:
					record = new ProducerTrainingRecord();
					record.setProducerEntity(new ProducerEntity(line));
					producerTrainingRecords.add(record);
					recordCount++;
					break;

				case 5302:
					if(record == null) {
						log.error("incorrect_Sequence");
						throw new Exception("incorrect_Sequence");
					}
					producerTrainingRecords.get(recordCount-1).setProducerEntityId(new ProducerEntityId(line));
					break;

				case 5303:
					if(record == null) {
						log.error("incorrect_Sequence");
						throw new Exception("incorrect_Sequence");
					}
					producerTrainingRecords.get(recordCount-1).setProducerName(new ProducerName(line));
					break;
					
				case 5316:
					if(record == null) {
						log.error("incorrect_Sequence");
						throw new Exception("incorrect_Sequence");
					}
					producerTrainingRecords.get(recordCount-1).getProducerTrainings().add(new ProducerTraining(line));
					break;
				}
	        }
		}
		return producerTrainingRecords;
	}
	
	
}
