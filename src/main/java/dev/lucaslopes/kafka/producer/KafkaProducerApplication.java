package dev.lucaslopes.kafka.producer;

import dev.lucaslopes.kafka.dto.OrdemCompra;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
public class KafkaProducerApplication implements CommandLineRunner {
  
  private final Logger logger = LoggerFactory.getLogger(KafkaProducerApplication.class);
  
  @Autowired
  private KafkaTemplate<String, OrdemCompra> kafkaTemplate;


  @Override
  public void run(String... args) throws Exception {
    for (int i = 0; i < 10; i++) {
      OrdemCompra ordemCompra = new OrdemCompra(1l, "Mesa : " + i, 2, 3500D);
      kafkaTemplate.send("ordem-compra", ordemCompra);
      logger.info("Ordem compra enviada: {} ", ordemCompra);
    }
    
  }
}
