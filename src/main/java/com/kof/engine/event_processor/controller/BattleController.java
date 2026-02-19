package com.kof.engine.event_processor.controller;

import com.kof.engine.event_processor.dto.FighterInputDTO;
import com.kof.engine.event_processor.entity.FighterEventEntity;
import com.kof.engine.event_processor.repository.FighterRepository;
import com.kof.engine.event_processor.service.BattleProducerService;

import lombok.RequiredArgsConstructor;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/kof/battle")
@RequiredArgsConstructor
public class BattleController {
    
    private final BattleProducerService producerService;

    @Autowired
    private FighterRepository fighterRepository;

    @PostMapping("/execute-move")
    public ResponseEntity<String> executeMove(@RequestBody FighterInputDTO move) {
        // Se manda el movimiento al bus de eventos
        producerService.sendFighterMove(move);
        
        // Se responde de manera rápida para no bloquear al jugador (Asincrono)
        return ResponseEntity.ok("Input recibido: " + move.getInput() + 
                               " ejecutado por " + move.getCharacterName() + ". ¡FIGHT!");
    }

    @GetMapping("/all") 
    public List<FighterEventEntity> getAllEvents() {
        return fighterRepository.findAll();
    }
}