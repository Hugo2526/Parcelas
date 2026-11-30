package com.daw.parcelas.service;

import com.daw.parcelas.controller.RecursoNoEncontradoException;
import com.daw.parcelas.model.Parcela;
import com.daw.parcelas.model.TipoCultivo;
import com.daw.parcelas.repository.ParcelaRepository;

import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class ParcelaServiceImpl implements ParcelaService {

    private final ParcelaRepository parcelaRepository;

    public ParcelaServiceImpl(ParcelaRepository parcelaRepository) {

        this.parcelaRepository = parcelaRepository;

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
    public Parcela guardar(Parcela parcela) {

        return parcelaRepository.save(parcela);

    }

    // Borrar parcela por id
    @Override
    public void eliminar(Long id) {

        parcelaRepository.deleteById(id);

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
}
