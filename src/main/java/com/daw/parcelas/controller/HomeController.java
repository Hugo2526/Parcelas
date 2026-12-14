package com.daw.parcelas.controller;

import com.daw.parcelas.model.Calidad;
import com.daw.parcelas.service.LecturaService;
import com.daw.parcelas.service.ParcelaService;
import com.daw.parcelas.service.ProduccionService;
import com.daw.parcelas.service.SensorService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    private final LecturaService lecturaService;
    private final ParcelaService parcelaService;
    private final ProduccionService produccionService;
    private final SensorService sensorService;

    public HomeController(ParcelaService parcelaService, ProduccionService produccionService, SensorService sensorService, LecturaService lecturaService) {

        this.parcelaService = parcelaService;
        this.produccionService = produccionService;
        this.sensorService = sensorService;
        this.lecturaService = lecturaService;

    }


    @GetMapping("/")
    public String inicio(Model model) {

        model.addAttribute("totalLecturas", lecturaService.totalLecturas());
        model.addAttribute("ultimas", produccionService.ultimas());
        model.addAttribute("totalParcelas", parcelaService.listarTodas().size());
        model.addAttribute("totalSensores", sensorService.getAllSensors().size());
        model.addAttribute("totalProducciones", produccionService.listarTodas().size());
        model.addAttribute("superficieTotal", parcelaService.superficieTotal());
        model.addAttribute("totalKg", produccionService.calcularTotalKilos(produccionService.listarTodas()));
        model.addAttribute("totalExtra", produccionService.contarPorCalidad(Calidad.EXTRA));
        model.addAttribute("totalSegunda", produccionService.contarPorCalidad(Calidad.SEGUNDA));
        model.addAttribute("totalPrimera", produccionService.contarPorCalidad(Calidad.PRIMERA));
        model.addAttribute("mensaje", "Bienvenido a la aplicación de gestión de parcelas");

        return "inicio";
    }
}
