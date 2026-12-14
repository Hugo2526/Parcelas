package com.daw.parcelas.controller;

import com.daw.parcelas.model.Parcela;
import com.daw.parcelas.model.Sensor;
import com.daw.parcelas.model.TipoSensor;
import com.daw.parcelas.service.LecturaService;
import com.daw.parcelas.service.ParcelaService;
import com.daw.parcelas.service.SensorService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/sensors")
public class SensorController {

    private final SensorService sensorService;
    private final ParcelaService parcelaService;
    private  final LecturaService lecturaService;

    public SensorController(SensorService sensorService, ParcelaService parcelaService, LecturaService lecturaService) {
        this.sensorService = sensorService;
        this.parcelaService = parcelaService;
        this.lecturaService = lecturaService;
    }

    @GetMapping
    public String getAllSensors(@RequestParam(required = false) String q,
                                @RequestParam(required = false) String tipo,
                                @RequestParam(required = false) String parcela,
                                Model model) {
        if (q == null) q = "";
        if (tipo == null) tipo = "TODOS";
        if (parcela == null) parcela = "TODOS";
        var sensors = sensorService.getAllSensorsByNameAndTipoSensors(q, tipo,parcela);
        model.addAttribute("sensors", sensors);
        var tipos = TipoSensor.values();
        model.addAttribute("tipos", tipos);
        model.addAttribute("q", q);
        model.addAttribute("tipo", tipo);
        model.addAttribute("parcela", parcela);
        model.addAttribute("parcelas", parcelaService.listarTodas());
        model.addAttribute("sensorsTotal", sensorService.getAllSensors().size());
        return "sensores/lista";
    }

    @GetMapping("/temperatura")
    public String getAllSensorsTemperatura(Model model) {
        var sensors = sensorService.getAllSensorsTemperatura();
        model.addAttribute("sensors", sensors);
        model.addAttribute("titulo", "Sensores de Temperatura");
        return "sensores/lista";
    }

    @GetMapping("/{id}")
    public String getSensorById(@PathVariable Long id, Model model) {
        var sensor = sensorService.getSensorById(id);

        model.addAttribute("totalLecturas",lecturaService.countBySensorId(id));

        model.addAttribute("ultima",lecturaService.findFirstBySensorIdOrderByFechaHoraDesc(id).orElse(null));

        model.addAttribute("sensor", sensor);
        return "sensores/detalle";
    }

    @GetMapping("/new")
    public String newSensor(Model model,@RequestParam(required = false) Long parcela_id) {
        Sensor sansor = new Sensor();

        if (parcela_id != null) {
            Parcela parcela =  parcelaService.buscarPorId(parcela_id);
            sansor.setParcela(parcela);
        }

        var tipos = TipoSensor.values();
        model.addAttribute("tipos", tipos);
        model.addAttribute("sensor", sansor);
        model.addAttribute("parcelas", parcelaService.listarTodas());

        return "sensores/formulario";
    }

    @GetMapping("/update/{id}")
    public String updateSensor(@PathVariable Long id, Model model) {
        var sensor = sensorService.getSensorById(id);
        var tipos = TipoSensor.values();
        model.addAttribute("tipos", tipos);
        model.addAttribute("sensor", sensor);
        model.addAttribute("parcelas", parcelaService.listarTodas());

        return "sensores/formulario";
    }

    @PostMapping()
    public String saveSensor(@Valid @ModelAttribute("sensor") Sensor sensor, BindingResult errors, Model model, RedirectAttributes flash) {
        if (sensorService.codigoEnUso(sensor.getCodigo(), sensor.getId())) {
            errors.rejectValue("codigo", "sensor.codigo.duplicado", "Ya existe un sensor con ese código");
        }

        if (errors.hasErrors()) {
            model.addAttribute("tipos", TipoSensor.values());
            model.addAttribute("parcelas", parcelaService.listarTodas());
            return "sensores/formulario";
        }

        Sensor guardada = sensorService.saveSensor(sensor);
        flash.addFlashAttribute("mensaje", "Sensor «" + guardada.getName() + "» creada correctamente");
        return "redirect:/sensors";
    }

    @PostMapping("/delete/{id}")
    public String deleteSensor(@PathVariable Long id,RedirectAttributes flash) {
        sensorService.deleteSensorById(id);
        flash.addFlashAttribute("mensaje", "Sensor eliminado correctamente");
        return "redirect:/sensors";
    }

    @GetMapping("/buscar")
    public String buscar(@RequestParam(required = false) String q,
                         @RequestParam(required = false) String tipo,
                            @RequestParam(required = false) String parcela,
                         Model model) {
        if (q == null) q = "";
        if (tipo == null) tipo = "TODOS";
        if (parcela == null) parcela = "TODOS";

        var sensors = sensorService.getAllSensorsByNameAndTipoSensors(q, tipo,parcela);
        model.addAttribute("sensors", sensors);
        var tipos = TipoSensor.values();
        model.addAttribute("tipos", tipos);
        model.addAttribute("q", q);
        model.addAttribute("tipo", tipo);
        model.addAttribute("parcela", parcela);
        model.addAttribute("parcelas", parcelaService.listarTodas());
        return "sensores/lista :: tableSensores";
    }
}