package com.daw.parcelas.repository;

import com.daw.parcelas.model.Calidad;
import com.daw.parcelas.model.Produccion;
import com.daw.parcelas.model.Producto;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProduccionRepository extends JpaRepository<Produccion, Long> {
    @EntityGraph(attributePaths = "parcela")
    public List<Produccion> findAllByOrderByFechaRecoleccionDesc();
    @EntityGraph(attributePaths = "parcela")
    public List<Produccion> findByProductoOrderByFechaRecoleccionDesc(Producto producto);
    @EntityGraph(attributePaths = "parcela")
    public List<Produccion> findByCalidadOrderByFechaRecoleccionDesc(Calidad calidad);
    @EntityGraph(attributePaths = "parcela")
    public List<Produccion> findByProductoAndCalidadOrderByFechaRecoleccionDesc(Producto producto, Calidad calidad);
    public long countByCalidad(Calidad calidad);
    public List<Produccion> findTop5ByOrderByFechaRecoleccionDesc();

    public List<Produccion> findByParcelaIdOrderByFechaRecoleccionDesc(Long parcelaId);

    List<Produccion> findByProductoAndParcelaIdOrderByFechaRecoleccionDesc(Producto producto, Long parcelaId);

    List<Produccion> findByCalidadAndParcelaIdOrderByFechaRecoleccionDesc(Calidad calidad, Long parcelaId);

    List<Produccion> findByProductoAndCalidadAndParcelaIdOrderByFechaRecoleccionDesc(Producto producto, Calidad calidad, Long parcelaId);
    public long countByParcelaId(Long parcelaId);
}