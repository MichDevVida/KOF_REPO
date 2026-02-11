package com.kof.engine.event_processor.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class FighterInputDTO {
    private String characterName; // Ejemplo: Terry Bogard, Mai Shiranui, Clark
    private String input;        // el boton que activa el movimiento
    private Integer frameData;   // Cuántos frames tarda en salir
    private Boolean isSpecial;   // Si gasta barra de poder
}
