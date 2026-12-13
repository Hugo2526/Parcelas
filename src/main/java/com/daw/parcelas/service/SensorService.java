package com.daw.parcelas.service;

import com.daw.parcelas.model.Sensor;
import org.springframework.data.domain.Page;

import java.util.List;

public interface SensorService {

    List<Sensor> getAllSensors();

    List<Sensor> getAllSensorsByNameAndTipoSensors(String name, String tipo, String parcela);

    Sensor getSensorById(Long id);

    List<Sensor> getAllSensorsTemperatura();

    Sensor saveSensor(Sensor sensor);

    void deleteSensorById(Long id);
    List<Sensor> findByParcelaId(Long parcelaId);
    boolean codigoEnUso(String codigo, Long id);
}