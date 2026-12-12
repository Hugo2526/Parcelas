package com.daw.parcelas.service;

import com.daw.parcelas.model.Parcela;
import com.daw.parcelas.model.TipoCultivo;

import java.util.List;

public interface ParcelaService {

    List<Parcela> listarTodas();

    Parcela buscarPorId(Long id);

    Parcela guardar(Parcela parcela);

    void eliminar(Long id);

    double superficieTotal();

    List<Parcela> findByTipoCultivo(TipoCultivo tipoCultivo);

    List<Parcela> findAllByOrderByNombreAsc();

    List<Parcela> getAllParcelasByNameAndTipo(String name, String tipo);

    long contarSensores(Long parcelaId);

    long contarProducciones(Long parcelaId);
}

