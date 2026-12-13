package com.daw.parcelas.controller;

import com.daw.parcelas.model.Parcela;
import com.daw.parcelas.model.TipoCultivo;
import com.daw.parcelas.service.ParcelaService;
import com.daw.parcelas.service.ProduccionService;
import com.daw.parcelas.service.SensorService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/parcelas")
public class ParcelaController {

    private final ParcelaService parcelaService;
    private final ProduccionService produccionService;
    private final SensorService sensores;

    public ParcelaController(ParcelaService parcelaService, ProduccionService produccionService, SensorService sensores) {
        this.parcelaService = parcelaService;
        this.produccionService = produccionService;
        this.sensores = sensores;
    }

    //Mostrar todas las parcelas
    @GetMapping
    public String listar(@RequestParam(required = false) String q,
                         @RequestParam(required = false) String tipo,
                         Model model) {
        if (tipo == null) {
            tipo = "TODOS";
        }
        if (q == null) {
            q = "";
        }

        var parcelas = parcelaService.getAllParcelasByNameAndTipo(q, tipo);

        model.addAttribute("parcelas", parcelas);
        model.addAttribute("tipos", TipoCultivo.values());
        model.addAttribute("q", q);
        model.addAttribute("tipo", tipo);
        model.addAttribute("superficie", parcelaService.superficieTotal());

        return "parcelas/lista"; // -> temlates/parcelas/lista.html
    }


    //Muestra el detalle de una parcela al buscarla por ID
    @GetMapping("/{id}")
    public String detalle(@PathVariable Long id, Model model) {
        Parcela parcela = parcelaService.buscarPorId(id);
        model.addAttribute("parcela", parcela);
        model.addAttribute("sensores", sensores.findByParcelaId(id));
        model.addAttribute("producciones", produccionService.findByParcelaIdOrderByFechaRecoleccionDesc(id));
        model.addAttribute("parcelas", parcelaService.listarTodas());
        return "parcelas/detalle";
    }


    //Crea un formulario para crear una parcela nueva
    @GetMapping("/nueva")
    public String nueva(Model model) {
        model.addAttribute("parcela", new Parcela());
        model.addAttribute("tipos", TipoCultivo.values());
        return "parcelas/formulario";
    }


    //Guarda la nueva parcela hecha y te redirige a la lista de parcelas
    @PostMapping
    public String guardar(@Valid Parcela parcela,
                          BindingResult errors,
                          Model model,
                          RedirectAttributes flash) {
        if (errors.hasErrors()) {
            model.addAttribute("tipos", TipoCultivo.values());

            return "parcelas/formulario";
        }
        Parcela guardada = parcelaService.guardar(parcela);
        flash.addFlashAttribute("mensaje", "Parcela «" + guardada.getNombre() + "» creada correctamente");
        return "redirect:/parcelas";
    }


    //Elimina una parcela por ID y redirige a la lista de parcelas
    @PostMapping("/{id}/eliminar")
    public String eliminar(@PathVariable Long id, RedirectAttributes flash) {
        try {
        parcelaService.eliminar(id);
        flash.addFlashAttribute("mensaje", "Parcela eliminada correctamente");
        return "redirect:/parcelas";
        } catch (IllegalStateException e) {
            flash.addFlashAttribute("mensajeError", e.getMessage());
            return "redirect:/parcelas/" + id;
        }
    }

    //Muestra las parcelas filtradas por tipo de cultivo
    @GetMapping("/cultivo/{tipo}")
    public String filtrarPorCultivo(@PathVariable String tipo, Model model) {

        model.addAttribute("parcelas", parcelaService.findByTipoCultivo(TipoCultivo.valueOf(tipo)));
        model.addAttribute("superficieTotal", parcelaService.superficieTotal());
        model.addAttribute("tipos", TipoCultivo.values());

        return "parcelas/lista";

    }

    //Muestra las parcelas ordenado por nombre asc
    @GetMapping("/asc")
    public String findAllByOrderByNombreAsc(Model model) {
        model.addAttribute("parcelas", parcelaService.findAllByOrderByNombreAsc());
        model.addAttribute("superficieTotal", parcelaService.superficieTotal());
        model.addAttribute("tipos", TipoCultivo.values());
        return "parcelas/lista";
    }


    //edición de hay una parcela existente
    @GetMapping("/{id}/editar")
    public String editar(@PathVariable Long id, Model model) {

        Parcela parcela = parcelaService.buscarPorId(id);

        model.addAttribute("parcela", parcela);
        model.addAttribute("tipos", TipoCultivo.values());
        return "parcelas/formulario";
    }

    @GetMapping("/buscar")
    public String buscar(@RequestParam(required = false) String q,
                         @RequestParam(required = false) String tipo,
                         @PageableDefault(size = 6, sort = "nombre", direction = Sort.Direction.ASC)
                         Pageable pageable,
                         Model model) {

        // mismo modelo que listar (sacadlo a un método privado para no repetirlo)
        var parcelas = parcelaService.getAllParcelasByNameAndTipo(q, tipo);

        model.addAttribute("parcelas", parcelas);
        model.addAttribute("tipos", TipoCultivo.values());
        model.addAttribute("q", q);
        model.addAttribute("tipo", tipo);



        return "parcelas/lista :: tablaParcelas";
    }
}
