package com.kof.engine.event_processor.config;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;

@Configuration
public class KafkaConfig {
    
    @Bean
    public NewTopic kofBattleTopic() {
        return TopicBuilder.name("kof-match-events")
                .partitions(3)    // Se definen tres particiones para obtener mas velocidad
                .replicas(1)      // 1 réplica en local (en la nube serían 3)
                .configs(java.util.Map.of("retention.ms", "3600000")) // Borra cache después de 1 hora
                .build();
    }
}
