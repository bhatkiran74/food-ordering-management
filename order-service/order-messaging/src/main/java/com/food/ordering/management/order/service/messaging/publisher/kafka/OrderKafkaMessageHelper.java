package com.food.ordering.management.order.service.messaging.publisher.kafka;

import com.food.ordering.management.kafka.order.avro.model.PaymentRequestAvroModel;
import org.apache.kafka.clients.producer.RecordMetadata;
import org.springframework.kafka.support.SendResult;
import org.springframework.stereotype.Component;

import java.util.function.BiConsumer;

@Component
public class OrderKafkaMessageHelper {


    public <T> BiConsumer<SendResult<String, T>, Throwable> getKafkaCallback
            (String requestTopicName,
             T requestAvroModel, String orderId, String requestAvroModelName ) {
        return new BiConsumer<SendResult<String, T>, Throwable>() {

            @Override
            public void accept(SendResult<String, T> result, Throwable ex) {

                if (ex != null) {
                    System.err.println("Failed to sending "+requestAvroModelName+" message to Kafka topic " + requestTopicName
                            + " for PaymentRequest: " + requestAvroModel);
                    ex.printStackTrace();
                } else {
                    // Handle success case
                    RecordMetadata metadata = result.getRecordMetadata();
                    System.out.println("✅ Message sent successfully to Kafka topic: "
                            + orderId
                            + metadata.topic()
                            + " | partition: " + metadata.partition()
                            + " | offset: " + metadata.offset()
                            + " | key: " + result.getProducerRecord().key()
                            + " | value: " + result.getProducerRecord().value());
                }
            }
        };
    }
}
