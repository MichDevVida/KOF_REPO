package com.kof.engine.event_processor.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Table(name = "kof_battle_history")
@Data
public class FighterEventEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String characterName;
    private String moveName;
    private String input;
    private Boolean isSpecial;
    private LocalDateTime eventDate;

    // Constructores, Getters y Setters
    // (Si usas Lombok, solo pon @Data arriba)
}
