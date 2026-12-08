package com.daw.parcelas.repository;

import com.daw.parcelas.model.Lectura;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface LecturaRepository extends JpaRepository<Lectura, Long> {

    List<Lectura> findAllBySensorIdAndFechaHoraBetween(Long sensorId,
                                                       LocalDateTime fechaHoraAfter,
                                                       LocalDateTime fechaHoraBefore);

    List<Lectura> findAllBySensorId(Long sensorId);
}