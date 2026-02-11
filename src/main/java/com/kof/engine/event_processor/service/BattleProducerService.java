package com.kof.engine.event_processor.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import com.kof.engine.event_processor.dto.FighterInputDTO;

@Slf4j
@Service
@RequiredArgsConstructor
public class BattleProducerService {
    private final KafkaTemplate<String, FighterInputDTO> kafkaTemplate;
    private static final String TOPIC = "kof-match-events";

    public void sendFighterMove(FighterInputDTO move) {
        log.info("Ejecutando movimiento: {} por {}", move.getInput(), move.getCharacterName());
        
        // Usamos el nombre del personaje como KEY para mantener el orden de sus combos
        kafkaTemplate.send(TOPIC, move.getCharacterName(), move);
    }
}
