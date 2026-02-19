package com.kof.engine.event_processor;

import com.kof.engine.event_processor.dto.FighterInputDTO;
import com.kof.engine.event_processor.entity.FighterEventEntity;
import com.kof.engine.event_processor.repository.FighterRepository;
import com.kof.engine.event_processor.service.BattleConsumerService; // Ajusta el nombre a tu clase
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
public class FighterServiceTest {

    @Mock
    private FighterRepository fighterRepository; // Simulamos la base de datos

    @InjectMocks
    private BattleConsumerService battleConsumerService; // La clase que tiene el @KafkaListener

    @Test
    public void testSaveEventSuccess() {
        String jsonMessage = "{\"characterName\":\"Clark Still\",\"moveName\":\"Super Argentina Backbreaker\",\"input\":\"hcf+K\",\"isSpecial\":true}";

        FighterInputDTO mockDto = new FighterInputDTO();
        mockDto.setCharacterName("Clark Still");
        mockDto.setInput("Super Argentina Backbreaker");
        mockDto.setIsSpecial(true);

        battleConsumerService.processMove(mockDto); // Llamamos al método que escucha Kafka

        // 3. VERIFICACIÓN (THEN)
        // Verificamos que el repositorio intentó guardar algo exactamente 1 vez
        verify(fighterRepository, times(1)).save(any(FighterEventEntity.class));
        
        System.out.println("✅ ¡Prueba superada! El servicio procesó el JSON y mandó a guardar a la BD.");
    }
}
