package com.kof.engine.event_processor.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import com.kof.engine.event_processor.dto.FighterInputDTO;

@Slf4j
@Service
public class BattleConsumerService {
    
    @KafkaListener(topics = "kof-match-events", groupId = "kof-referee-group")
    public void processMove(FighterInputDTO move) {
        log.info("[MATCH ENGINE] Validando: {} lanzó {}", 
                 move.getCharacterName(), move.getInput());
        
        if (Boolean.TRUE.equals(move.getIsSpecial())) {
            log.info("✨ ¡EFECTO ESPECIAL ACTIVADO! ✨");
        }
    }
}
