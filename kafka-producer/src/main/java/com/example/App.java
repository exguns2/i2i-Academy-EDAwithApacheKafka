package com.example;

import org.apache.kafka.clients.producer.KafkaProducer;
import org.apache.kafka.clients.producer.ProducerConfig;
import org.apache.kafka.clients.producer.ProducerRecord;
import org.apache.kafka.common.serialization.StringSerializer;
import java.util.Properties;

public class App {
  public static void main(String[] args) {
    Properties props = new Properties();
    // Buraya bulut sunucunun IP'sini yazarak yönü internete çeviriyoruz:
    props.put(ProducerConfig.BOOTSTRAP_SERVERS_CONFIG, " 34.89.228.195:9092");
    props.put(ProducerConfig.KEY_SERIALIZER_CLASS_CONFIG, StringSerializer.class.getName());
    props.put(ProducerConfig.VALUE_SERIALIZER_CLASS_CONFIG, StringSerializer.class.getName());

    KafkaProducer<String, String> producer = new KafkaProducer<>(props);

    try {
      String jsonCustomObject = "{\"id\":2026, \"content\":\"Esra Gunes - Kafka Cloud Deployment Successful!\"}";
      ProducerRecord<String, String> record = new ProducerRecord<>("assignment-topic", "key1", jsonCustomObject);
      
      producer.send(record, (metadata, exception) -> {
        if (exception == null) {
          System.out.println("\n>>> [PRODUCER] Nesne internet uzerinden buluta basariyla fırlatıldı!");
        } else {
          exception.printStackTrace();
        }
      });
    } catch (Exception e) {
      e.printStackTrace();
    } finally {
      producer.flush();
      producer.close();
    }
  }
}
