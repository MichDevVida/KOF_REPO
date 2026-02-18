package com.kof.engine.event_processor.service;

import lombok.extern.slf4j.Slf4j;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import com.kof.engine.event_processor.dto.FighterInputDTO;
import com.kof.engine.event_processor.entity.FighterEventEntity;
import com.kof.engine.event_processor.repository.FighterRepository;

@Slf4j
@Service
public class BattleConsumerService {

    @Autowired
    private FighterRepository fighterRepository;
    
    @KafkaListener(topics = "kof-match-events", groupId = "kof-referee-group")
    public void processMove(FighterInputDTO move) {
        log.info("[MATCH ENGINE] Validando: {} lanzó {}", 
                 move.getCharacterName(), move.getInput());
        
        FighterEventEntity entity = new FighterEventEntity();

        entity.setCharacterName(move.getCharacterName());
        entity.setInput(move.getInput());
        entity.setIsSpecial(move.getIsSpecial());
        entity.setEventDate(LocalDateTime.now());

        fighterRepository.save(entity);

        if (Boolean.TRUE.equals(move.getIsSpecial())) {
            log.info("✨ ¡EFECTO ESPECIAL ACTIVADO! ✨");
        }
    }
}
