/**
 * 
 */
package com.csc.fsg.life.pplus.producttraining;

import java.io.BufferedReader;
import java.io.DataInputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

import com.csc.fsg.life.pplus.producttraining.model.ProducerTrainingRecord;

/**
 * @author aprasad23
 *
 */
public class FeedParser {
	private InputStream inputStream;
	private ProducerTrainingRecordFactory factory;
	
	/**
	 * @return the inputStream
	 */
	public InputStream getInputStream() {
		return inputStream;
	}
	/**
	 * @param inputStream the inputStream to set
	 */
	public void setInputStream(InputStream inputStream) {
		this.inputStream = inputStream;
	}
	FeedParser(){
		
	}
	public FeedParser(InputStream is) {
		inputStream = is;
	}
	
	/**
	 * read the input stream, one line at a time and
	 * identify the sequence of lines in this order 5301, 5302, 5303 and
	 * one or more 5316 records
	 * build the ProducerTrainingRecord object
	 * put each the ProducerTrainingRecord objects into a collection 
	 * @return list
	 * @throws Exception
	 */
	public List<ProducerTrainingRecord> getTrainingRecords() throws Exception {
		
		factory = new ProducerTrainingRecordFactory();
		
		List<String> lines = new ArrayList<String>();
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new DataInputStream(inputStream)));

        String line;int index = 0;
        while ((line = bufferedReader.readLine()) != null) {
        	if(index > 2)//avoid first three lines as they are headers
        		lines.add(line);
        	index++;
         }
        bufferedReader.close();
      	return factory.buildTrainingRecord(lines);
		
  }

}
