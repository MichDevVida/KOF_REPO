package com.kof.engine.event_processor.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.kof.engine.event_processor.entity.FighterEventEntity;

@Repository
public interface FighterRepository extends JpaRepository<FighterEventEntity, Long> {

}
