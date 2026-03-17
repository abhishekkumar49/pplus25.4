/**
 * 
 */
package com.csc.fsg.life.pplus.producttraining.model;

import java.util.ArrayList;
import java.util.List;
import jakarta.xml.bind.annotation.XmlRootElement;

/**
 * @author aprasad23
 *
 */
/* Modifications:T0258 */
@XmlRootElement
public class ProducerTrainingRecord {
	private ProducerEntity producerEntity;
	private ProducerEntityId producerEntityId;
	private ProducerName producerName;	
	private List<ProducerTraining> producerTrainings = new ArrayList<ProducerTraining>();

	/**
	 * @return the producerEntity
	 */
	public ProducerEntity getProducerEntity() {
		return producerEntity;
	}
	/**
	 * @param producerEntity the producerEntity to set
	 */
	public void setProducerEntity(ProducerEntity producerEntity) {
		this.producerEntity = producerEntity;
	}
	/**
	 * @return the producerEntityId
	 */
	public ProducerEntityId getProducerEntityId() {
		return producerEntityId;
	}
	/**
	 * @param producerEntityId the producerEntityId to set
	 */
	public void setProducerEntityId(ProducerEntityId producerEntityId) {
		this.producerEntityId = producerEntityId;
	}
	/**
	 * @return the producerName
	 */
	public ProducerName getProducerName() {
		return producerName;
	}
	/**
	 * @param producerName the producerName to set
	 */
	public void setProducerName(ProducerName producerName) {
		this.producerName = producerName;
	}
	/**
	 * @return the producerTrainings
	 */
	public List<ProducerTraining> getProducerTrainings() {
		return producerTrainings;
	}
	/**
	 * @param producerTrainings the producerTrainings to set
	 */
	public void setProducerTrainings(List<ProducerTraining> producerTrainings) {
		this.producerTrainings = producerTrainings;
	}
	
}
