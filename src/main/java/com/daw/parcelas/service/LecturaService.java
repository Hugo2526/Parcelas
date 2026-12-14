package com.daw.parcelas.service;

import com.daw.parcelas.model.Lectura;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.time.LocalDate;
import java.util.List;

public interface LecturaService {

    Long totalLecturas();

    Page<Lectura> buscar(Long sensorId, LocalDate desde,
                         LocalDate hasta, Pageable pageable);
}
