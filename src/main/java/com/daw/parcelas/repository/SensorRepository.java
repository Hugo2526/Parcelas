package com.daw.parcelas.repository;

import com.daw.parcelas.model.Sensor;
import com.daw.parcelas.model.TipoSensor;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface SensorRepository extends JpaRepository<Sensor, Long> {

     List<Sensor> findAllByTipoEquals(TipoSensor tipoSensor);
     List<Sensor> findAllByNameContainingIgnoreCase(String name);
     List<Sensor> findAllByNameContainingIgnoreCaseAndTipoEquals(String name, TipoSensor tipo);

     List<Sensor> findByParcelaIdOrderByCodigoAsc(Long parcelaId);
     long countByParcelaId(Long parcelaId);
     Optional<Sensor> findByCodigoIgnoreCase(String codigo);
}