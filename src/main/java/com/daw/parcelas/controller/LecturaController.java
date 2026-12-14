package com.daw.parcelas.controller;

import com.daw.parcelas.model.Lectura;
import com.daw.parcelas.model.Sensor;
import com.daw.parcelas.model.TipoSensor;
import com.daw.parcelas.service.LecturaService;
import com.daw.parcelas.service.SensorService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Comparator;
import java.util.List;

@Controller
@RequestMapping("/lecturas")
public class LecturaController {

    private final LecturaService lecturaService;
    private final SensorService sensorService;

    public LecturaController(LecturaService lecturaService, SensorService sensorService) {

        this.lecturaService = lecturaService;
        this.sensorService = sensorService;

    }

    @GetMapping
    public String listar(@RequestParam(required = false) Long sensor,
                         @RequestParam(required = false) @DateTimeFormat(iso =
                                 DateTimeFormat.ISO.DATE) LocalDate desde,
                         @RequestParam(required = false) @DateTimeFormat(iso =
                                 DateTimeFormat.ISO.DATE) LocalDate hasta,
                         @PageableDefault(size = 20, sort = "fechaHora", direction =
                                 Sort.Direction.DESC) Pageable pageable,
                         Model model) {

        Page<Lectura> lecturas = lecturaService.buscar(sensor, desde, hasta, pageable);


        Sensor sensorSel =  null ;

        if (sensor != null) {
            sensorSel = sensorService.getSensorById(sensor);
        }


        if (sensorSel != null && !lecturas.isEmpty()) {

            List<Lectura> grafica = lecturas.getContent().reversed();

            List<String> etiquetas = grafica.stream()
                    .map(lectura -> lectura.getFechaHora().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm")))
                    .toList();

            List<Double> valores = grafica.stream()
                    .map(Lectura::getValor)
                    .toList();

            model.addAttribute("etiquetas", etiquetas);

            model.addAttribute("valores", valores);

            model.addAttribute("sensorSel", sensorSel);
        }

        model.addAttribute("lecturas", lecturas);
        model.addAttribute("sensor", sensor);
        model.addAttribute("desde", desde);
        model.addAttribute("hasta", hasta);

        model.addAttribute("totalLecturas", lecturaService.totalLecturas());
        model.addAttribute("sensores", sensorService.getAllSensors());

        return "lecturas/lista";
    }



    @GetMapping("/buscar")
    public String buscar(@RequestParam(required = false) Long sensor,
                         @RequestParam(required = false) @DateTimeFormat(iso =
                                 DateTimeFormat.ISO.DATE) LocalDate desde,
                         @RequestParam(required = false) @DateTimeFormat(iso =
                                 DateTimeFormat.ISO.DATE) LocalDate hasta,
                         @PageableDefault(size = 20, sort = "fechaHora", direction =
                                 Sort.Direction.DESC) Pageable pageable,
                         Model model) {




        Page<Lectura> lecturas = lecturaService.buscar(sensor, desde, hasta, pageable);



        model.addAttribute("sensor", sensor);
        model.addAttribute("desde", desde);
        model.addAttribute("hasta", hasta);

        model.addAttribute("totalLecturas", lecturaService.totalLecturas());


        model.addAttribute("lecturas", lecturas);


        Sensor sensorSel =  null ;

        if (sensor != null) {
            sensorSel = sensorService.getSensorById(sensor);
        }


        if (sensorSel != null && !lecturas.isEmpty()) {

            List<Lectura> grafica = lecturas.getContent().reversed();

            List<String> etiquetas = grafica.stream()
                    .map(lectura -> lectura.getFechaHora().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm")))
                    .toList();

            List<Double> valores = grafica.stream()
                    .map(Lectura::getValor)
                    .toList();

            model.addAttribute("etiquetas", etiquetas);

            model.addAttribute("valores", valores);

            model.addAttribute("sensorSel", sensorSel);
        }

        return "lecturas/lista :: tablelecturaes";
    }


}
