package com.ybl.ypp.shared.service;

import java.util.Optional;
import java.util.UUID;

import org.apache.kafka.clients.producer.Callback;
import org.apache.kafka.clients.producer.KafkaProducer;
import org.apache.kafka.clients.producer.ProducerRecord;
import org.apache.kafka.clients.producer.RecordMetadata;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.ybl.ypp.shared.common.logging.Logger;
import com.ybl.ypp.shared.common.logging.LoggerFactory;
import com.ybl.ypp.shared.constants.Constants;
import com.ybl.ypp.shared.constants.KafkaTopicConstants;
import com.ybl.ypp.shared.dto.BeneficiaryDetails;
import com.ybl.ypp.shared.dto.PartnerCallbackDetailsDto;
import com.ybl.ypp.shared.dto.PoboTransactionDetailsDto;


public abstract class BaseKafkaProducerService {

	private final Logger log = LoggerFactory.getLogger(BaseKafkaProducerService.class);

	@Autowired
	private KafkaProducer<String, String> producer;

	public void sendPartnerCallbackRequestToProducer(PartnerCallbackDetailsDto partnerCallbackDetailsDto)  throws Exception {
		if (null != partnerCallbackDetailsDto) {
			// parsing dto to string
			String correlationId = UUID.randomUUID().toString();
			
			ObjectMapper objectMapper = new ObjectMapper();
			objectMapper.registerModule(new JavaTimeModule());
			objectMapper.configure(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS, false);
			String partnerCallbackDetailsStr = objectMapper.writeValueAsString(partnerCallbackDetailsDto);
			log.info("Send message To Producer with partnerCallbackDetails: {}", partnerCallbackDetailsStr);
			//for sending data in producer		
			sendToProducer(correlationId, KafkaTopicConstants.PARTNER_CALLBACK_REQUEST_TOPIC, partnerCallbackDetailsStr);	
		}
	}

	private void sendToProducer(String id, String topic, String message) throws Exception {
		String keyId = "key_"+id;
		log.debug("sending key in producer key:{}", keyId);
		ProducerRecord<String, String> producerRecord = new ProducerRecord<>(topic, keyId, message);
		//for adding the header add the topic and value(message)
		log.debug("for making the producer record requestEvent : {}",producerRecord);
		producerRecord.headers().add("correlationId", id.getBytes());
		log.debug("set request headers before sending producer Header : {} ", producerRecord.headers());
		//for passing the header in kafka
		// send data - asynchronous
		log.info("producer data topic: {}, KeyId : {} HEADER: {} ", topic, keyId, producerRecord.headers());
		producer.send(producerRecord, new Callback() {
			public void onCompletion(RecordMetadata recordMetadata, Exception e) {
				// executes every time a record is successfully sent or an exception is thrown
				if (e == null) {
					// the record was successfully sent
					log.info("Received new metadata Topic: {} Key: {} Partition: {} Offset: {} Timestamp: {}",
							recordMetadata.topic(), producerRecord.key(), recordMetadata.partition(), recordMetadata.offset(), recordMetadata.timestamp());
				} else {
					log.error("Error while producing for Topic: {} and Key: {} message: {}", recordMetadata.topic(),  producerRecord.key(), message, e);
				}
			}
		});
		log.info("After sent message for key : {}", keyId);
	}


}