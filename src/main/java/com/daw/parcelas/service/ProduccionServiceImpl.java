package com.daw.parcelas.service;

import com.daw.parcelas.controller.RecursoNoEncontradoException;
import com.daw.parcelas.model.Calidad;
import com.daw.parcelas.model.Produccion;
import com.daw.parcelas.model.Producto;
import com.daw.parcelas.repository.ProduccionRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class ProduccionServiceImpl implements ProduccionService {

    private final ProduccionRepository produccionRepository;

    public ProduccionServiceImpl(
            ProduccionRepository produccionRepository) {
        this.produccionRepository = produccionRepository;
    }

    @Override
    public List<Produccion> listarTodas() {
        return produccionRepository.findAll();
    }

    @Override
    public Produccion buscarPorId(Long id) {
        return produccionRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "No existe la producción con id " + id));
    }

    @Override
    @Transactional
    public Produccion guardar(Produccion produccion) {
        return produccionRepository.save(produccion);
    }

    @Override
    @Transactional
    public void eliminar(Long id) {
        produccionRepository.deleteById(id);
    }

    @Override
    public double calcularTotalKilos(List<Produccion> producciones) {
        return producciones.stream()
                .mapToDouble(Produccion::getCantidadKg)
                .sum();
    }

    @Override
    public List<Produccion> filtrarProductoYCalidad(String producto, String calidad, String parcela) {

        if ("TODOS".equals(producto) && "TODOS".equals(calidad) && "TODOS".equals(parcela)) {
            return produccionRepository.findAllByOrderByFechaRecoleccionDesc();
        }

        if ("TODOS".equals(producto) && "TODOS".equals(calidad) && !"TODOS".equals(parcela)) {
            return produccionRepository.findByParcelaIdOrderByFechaRecoleccionDesc(Long.valueOf(parcela));
        }

        if (!"TODOS".equals(producto) && !"TODOS".equals(calidad) && "TODOS".equals(parcela)) {
            return produccionRepository.findByProductoAndCalidadOrderByFechaRecoleccionDesc(Producto.valueOf(producto), Calidad.valueOf(calidad));
        }

        if (!"TODOS".equals(producto) && "TODOS".equals(calidad) && !"TODOS".equals(parcela)) {
            return produccionRepository.findByProductoAndParcelaIdOrderByFechaRecoleccionDesc(Producto.valueOf(producto), Long.valueOf(parcela));
        }

        // Solo producto
        if (!"TODOS".equals(producto) && "TODOS".equals(calidad) && "TODOS".equals(parcela)) {
            return produccionRepository.findByProductoOrderByFechaRecoleccionDesc(
                    Producto.valueOf(producto));
        }

        if ("TODOS".equals(producto) && !"TODOS".equals(calidad) && "TODOS".equals(parcela)) {
            return produccionRepository.findByCalidadOrderByFechaRecoleccionDesc(
                    Calidad.valueOf(calidad));
        }

        if ("TODOS".equals(producto) && !"TODOS".equals(calidad) && !"TODOS".equals(parcela)) {
            return produccionRepository.findByCalidadAndParcelaIdOrderByFechaRecoleccionDesc(
                    Calidad.valueOf(calidad), Long.valueOf(parcela));
        }

        return produccionRepository.findByProductoAndCalidadAndParcelaIdOrderByFechaRecoleccionDesc(Producto.valueOf(producto), Calidad.valueOf(calidad), Long.valueOf(parcela));
    }
    @Override
    public List<Produccion> ultimas() {
        return produccionRepository.findTop5ByOrderByFechaRecoleccionDesc();
    }

    @Override
    public long contarPorCalidad(Calidad calidad) {
        return produccionRepository.countByCalidad(calidad);
    }

    @Override
    public List<Produccion> findByParcelaIdOrderByFechaRecoleccionDesc(Long parcelaId) {
        return produccionRepository.findByParcelaIdOrderByFechaRecoleccionDesc(parcelaId);
    }

}
