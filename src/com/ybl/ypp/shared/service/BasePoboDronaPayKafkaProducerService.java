package com.ybl.ypp.shared.service;

import java.util.Optional;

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
import com.ybl.ypp.shared.dto.BeneficiaryDetails;
import com.ybl.ypp.shared.dto.PoboTransactionDetailsDto;


public abstract class BasePoboDronaPayKafkaProducerService<L,C,B> {

	private final Logger log = LoggerFactory.getLogger(BasePoboDronaPayKafkaProducerService.class);

	@Autowired
	private KafkaProducer<String, String> producer;
	
	protected abstract PoboTransactionDetailsDto buildPoboTransactionDetailsDto(L limitReconTransaction, C partnerClientInfo, B beneficiaryDetails) throws Exception;

	public void pushClientTxnInfoToDronaPay(L limitReconTransaction, C partnerClientInfo, B beneficiaryDetails)  throws Exception {
		// building PoboTransactionDetailsDto
		PoboTransactionDetailsDto poboTransactionDetailsDto = buildPoboTransactionDetailsDto(limitReconTransaction, partnerClientInfo, beneficiaryDetails);
		if (null != poboTransactionDetailsDto) {
			// parsing dto to string
			ObjectMapper objectMapper = new ObjectMapper();
			objectMapper.registerModule(new JavaTimeModule());
			objectMapper.configure(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS, false);
			String poboTransactionDetailsStr = objectMapper.writeValueAsString(poboTransactionDetailsDto);
			log.info("Send message To Producer with poboTransactionDetails: {}", poboTransactionDetailsStr);
			//for sending data in producer		
			sendToProducer(poboTransactionDetailsDto.getYBLReferenceNumber(), Constants.POBO_TRANSACTION_REQUEST_TOPIC, poboTransactionDetailsStr);	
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