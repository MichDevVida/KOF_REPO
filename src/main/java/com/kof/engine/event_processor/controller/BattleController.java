package com.kof.engine.event_processor.controller;

import com.kof.engine.event_processor.dto.FighterInputDTO;
import com.kof.engine.event_processor.service.BattleProducerService;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/kof/battle")
@RequiredArgsConstructor
public class BattleController {
    
    private final BattleProducerService producerService;

    @PostMapping("/execute-move")
    public ResponseEntity<String> executeMove(@RequestBody FighterInputDTO move) {
        // Se manda el movimiento al bus de eventos
        producerService.sendFighterMove(move);
        
        // Se responde de manera rápida para no bloquear al jugador (Asincrono)
        return ResponseEntity.ok("Input recibido: " + move.getInput() + 
                               " ejecutado por " + move.getCharacterName() + ". ¡FIGHT!");
    }
}