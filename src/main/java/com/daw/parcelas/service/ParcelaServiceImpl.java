package com.daw.parcelas.service;

import com.daw.parcelas.controller.RecursoNoEncontradoException;
import com.daw.parcelas.model.Parcela;
import com.daw.parcelas.model.TipoCultivo;
import com.daw.parcelas.repository.ParcelaRepository;
import com.daw.parcelas.repository.ProduccionRepository;
import com.daw.parcelas.repository.SensorRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class ParcelaServiceImpl implements ParcelaService {

    private final ParcelaRepository parcelaRepository;
    private final ProduccionRepository produccionRepository;
    private final SensorRepository sensorRepository;

    public ParcelaServiceImpl(ParcelaRepository parcelaRepository, ProduccionRepository produccionRepository, SensorRepository sensorRepository) {

        this.parcelaRepository = parcelaRepository;
        this.produccionRepository = produccionRepository;
        this.sensorRepository = sensorRepository;

    }

    // Lista de parcelas
    @Override
    public List<Parcela> listarTodas() {
        return parcelaRepository.findAll();
    }

    // Buscar por id o 404
    @Override
    public Parcela buscarPorId(Long id) {

        return parcelaRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "No existe la parcela con id " + id));

    }

    // Guarda una parcela
    @Override
    @Transactional
    public Parcela guardar(Parcela parcela) {

        return parcelaRepository.save(parcela);

    }

    // Borrar parcela por id
    @Override
    @Transactional
    public void eliminar(Long id) {
        Parcela parcela = buscarPorId(id);
        long sensores = sensorRepository.countByParcelaId(id);
        long producciones = produccionRepository.countByParcelaId(id);
        if (sensores > 0 || producciones > 0) {
            throw new IllegalStateException(
                    "No se puede eliminar «%s»: tiene %d sensor(es) y %d producción(es) asociados"
                            .formatted(parcela.getNombre(), sensores, producciones));
        }

        parcelaRepository.delete(parcela);
    }

    // Superficie total
    @Override
    public double superficieTotal() {

        return parcelaRepository.findAll()
                .stream()
                .mapToDouble(Parcela::getSuperficie)
                .sum();
    }

    // Filtrar por cultivo
    @Override
    public List<Parcela> findByTipoCultivo(TipoCultivo tipoCultivo) {

        return parcelaRepository.findByTipoCultivo(tipoCultivo);

    }

    // Ordenar por nombre
    @Override
    public List<Parcela> findAllByOrderByNombreAsc() {
        return parcelaRepository.findAllByOrderByNombreAsc();
    }


    @Override
    public List<Parcela> getAllParcelasByNameAndTipo(String name, String tipo) {
        if (tipo.equals("TODOS")) {
            return parcelaRepository.findAllByNombreContainingIgnoreCase(name);
        } else {
            return parcelaRepository.findAllByNombreContainingIgnoreCaseAndTipoCultivoEquals(name, TipoCultivo.valueOf(tipo));
        }
    }

    @Override
    public long contarSensores(Long parcelaId) {
        return sensorRepository.countByParcelaId(parcelaId);
    }

    @Override
    public long contarProducciones(Long parcelaId) {
        return produccionRepository.countByParcelaId(parcelaId);
    }
}
