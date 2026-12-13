package com.daw.parcelas.controller;

import com.daw.parcelas.model.Calidad;
import com.daw.parcelas.model.Parcela;
import com.daw.parcelas.model.Produccion;
import com.daw.parcelas.model.Producto;
import com.daw.parcelas.service.ParcelaService;
import com.daw.parcelas.service.ProduccionServiceImpl;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;


import java.time.LocalDate;
import java.util.List;

@Controller
@RequestMapping("/producciones")
public class ProduccionController {

    private final ProduccionServiceImpl produccionService;
    private final ParcelaService parcelaService;

    public ProduccionController(
            ProduccionServiceImpl produccionService, ParcelaService parcelaService) {
        this.produccionService = produccionService;
        this.parcelaService = parcelaService;
    }

    @GetMapping
    public String listar(@RequestParam(required = false) String producto,
                         @RequestParam(required = false) String calidad,
                         @RequestParam(required = false) String parcela,
                         Model model) {

        if (producto == null) producto = "TODOS";
        if (calidad == null) calidad = "TODOS";
        if (parcela == null) parcela = "TODOS";

        List<Produccion> producciones = produccionService.filtrarProductoYCalidad(producto, calidad, parcela);
        model.addAttribute("producciones", producciones);
        model.addAttribute("producto", producto);
        model.addAttribute("calidad", calidad);
        model.addAttribute("produccionesTotal", producciones.size());
        model.addAttribute("totalKg", produccionService.calcularTotalKilos(producciones));
        model.addAttribute("productos", Producto.values());
        model.addAttribute("calidades", Calidad.values());
        model.addAttribute("parcelas", parcelaService.listarTodas());
        model.addAttribute("parcela", parcela);

        return "producciones/lista";
    }

    @GetMapping("/new")
    public String nueva(Model model,@RequestParam(required = false) Long parcela_id) {

        Produccion produccion = new Produccion();
        produccion.setFechaRecoleccion(LocalDate.now());

        if (parcela_id != null) {
            Parcela parcela =  parcelaService.buscarPorId(parcela_id);
            produccion.setParcela(parcela);
        }


        model.addAttribute("produccion", produccion);
        model.addAttribute("productos", Producto.values());
        model.addAttribute("calidades", Calidad.values());
        model.addAttribute("parcelas", parcelaService.listarTodas());
        return "producciones/formulario";
    }

    @GetMapping("/{id}")
    public String detalle(@PathVariable Long id, Model model) {
        model.addAttribute("produccion", produccionService.buscarPorId(id));
        return "producciones/detalle";
    }

    @PostMapping
    public String save(@Valid @ModelAttribute("produccion") Produccion produccion, BindingResult errors, Model model, RedirectAttributes flash) {
        if (errors.hasErrors()) {
            model.addAttribute("productos", Producto.values());
            model.addAttribute("calidades", Calidad.values());
            model.addAttribute("parcelas", parcelaService.listarTodas());
            return "producciones/formulario";
        }
        Produccion guardada = produccionService.guardar(produccion);
        flash.addFlashAttribute("mensaje", "Produccion «" + guardada.getId() + "» creada correctamente");
        return "redirect:/producciones";
    }

    @PostMapping("/delete/{id}")
    public String eliminar(@PathVariable Long id, RedirectAttributes flash) {
        produccionService.eliminar(id);
        flash.addFlashAttribute("mensaje", "Produccion eliminada correctamente");
        return "redirect:/producciones";
    }

    @GetMapping("/update/{id}")
    public String update(@PathVariable Long id, Model model) {
        model.addAttribute("produccion",produccionService.buscarPorId(id));
        model.addAttribute("productos", Producto.values());
        model.addAttribute("calidades", Calidad.values());
        model.addAttribute("parcelas", parcelaService.listarTodas());

        return "producciones/formulario";
    }



    @GetMapping("/buscar")
    public String buscar(@RequestParam(required = false) String producto,
                         @RequestParam(required = false) String calidad,
                            @RequestParam(required = false) String parcela,
                         Model model) {

        if (producto == null) producto = "TODOS";
        if (calidad == null) calidad = "TODOS";
        if (parcela == null) parcela = "TODOS";

        List<Produccion> producciones = produccionService.filtrarProductoYCalidad(producto, calidad, parcela);
        model.addAttribute("producciones", producciones);
        model.addAttribute("producto", producto);
        model.addAttribute("calidad", calidad);
        model.addAttribute("parcela", parcela);
        model.addAttribute("produccionesTotal", producciones.size());
        model.addAttribute("totalKg", produccionService.calcularTotalKilos(producciones));
        model.addAttribute("productos", Producto.values());
        model.addAttribute("calidades", Calidad.values());
        return "producciones/lista :: tableProducciones";
    }
}