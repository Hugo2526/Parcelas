package com.daw.parcelas.service;

import com.daw.parcelas.controller.RecursoNoEncontradoException;
import com.daw.parcelas.model.Sensor;
import com.daw.parcelas.model.TipoSensor;
import com.daw.parcelas.repository.LecturaRepository;
import com.daw.parcelas.repository.SensorRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
public class SensorServiceImpl implements SensorService {

    private static final Logger logger = LoggerFactory.getLogger(SensorServiceImpl.class);

    public final SensorRepository sensorRepository;
    public final LecturaRepository lecturaRepository;
    public SensorServiceImpl(SensorRepository sensorRepository, LecturaRepository lecturaRepository) {
        this.sensorRepository = sensorRepository;
        this.lecturaRepository = lecturaRepository;
    }

    @Override
    public List<Sensor> getAllSensors() {
        return sensorRepository.findAll();
    }

    @Override
    public List<Sensor> getAllSensorsByNameAndTipoSensors(String name, String tipo, String parcela) {

        if (tipo.equals("TODOS") && parcela.equals("TODOS") ) {
            return sensorRepository.findAllByNameContainingIgnoreCase(name);
        }
        if (!tipo.equals("TODOS") && parcela.equals("TODOS") ) {
            return sensorRepository.findAllByNameContainingIgnoreCaseAndTipoEquals(name, TipoSensor.valueOf(tipo));
        }

        if (tipo.equals("TODOS") && !parcela.equals("TODOS") ) {
            return sensorRepository.findAllByNameContainingIgnoreCaseAndParcelaId(name, Long.valueOf(parcela));
        }

        return sensorRepository.findAllByNameContainingIgnoreCaseAndTipoEqualsAndParcelaId(name, TipoSensor.valueOf(tipo), Long.valueOf(parcela));

    }


    @Override
    public Sensor getSensorById(Long id) {
        return sensorRepository.findById(id)
                .orElseThrow(() ->
                        new RecursoNoEncontradoException("Sensor con id " +
                                id + " no encontrado"));
    }

    @Override
    public List<Sensor> getAllSensorsTemperatura() {
        logger.debug("Obteniendo todos los sensores de temperatura");
        return sensorRepository.findAllByTipoEquals(TipoSensor.TEMPERATURA);
    }

    @Override
    @Transactional
    public Sensor saveSensor(Sensor sensor) {
        return sensorRepository.save(sensor);
    }

    @Override
    @Transactional
    public int deleteSensorById(Long id) {
        Sensor sensor = getSensorById(id);
        int lecturasBorradas = lecturaRepository.borrarPorSensor(id);
        sensorRepository.delete(sensor);
        return lecturasBorradas;
    }

    @Override
    public boolean codigoEnUso(String codigo, Long id) {
        return sensorRepository.findByCodigoIgnoreCase(codigo)
                .filter(sensorExistente -> !sensorExistente.getId().equals(id))
                .isPresent();
    }

    @Override
    public List<Sensor> findByParcelaId(Long parcelaId) {
        return sensorRepository.findByParcelaId(parcelaId);
    }
}