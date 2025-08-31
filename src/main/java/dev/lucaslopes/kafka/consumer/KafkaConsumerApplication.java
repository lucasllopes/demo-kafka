package dev.lucaslopes.kafka.consumer;

import dev.lucaslopes.kafka.dto.OrdemCompra;
import dev.lucaslopes.kafka.producer.KafkaProducerApplication;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.Acknowledgment;
import org.springframework.stereotype.Component;

@Component
public class KafkaConsumerApplication {

  private final Logger logger = LoggerFactory.getLogger(KafkaConsumerApplication.class);

  @Autowired
  private KafkaTemplate<String, OrdemCompra> kafkaTemplate;
  
  @KafkaListener(topics = "ordem-compra", groupId = "grupo_ordem_compra")
  public void consumirOrdemCompra(OrdemCompra ordemCompra, Acknowledgment ack) {
    try{
      logger.info("Ordem compra consumida: {} ", ordemCompra);
      ack.acknowledge();
    } catch (Exception e) {
      logger.error("Erro ao processar a ordem de compra: {} ", ordemCompra, e);
      // Reenvia a mensagem para o tópico de ordens de compra
      kafkaTemplate.send("ordem-compra", ordemCompra);
      
    }
  }
  

}
