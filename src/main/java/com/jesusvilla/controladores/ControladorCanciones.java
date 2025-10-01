package com.jesusvilla.controladores;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import com.jesusvilla.modelos.Cancion;
import com.jesusvilla.servicios.ServicioCanciones;

import jakarta.validation.Valid;

@Controller
@RequestMapping("/canciones")
public class ControladorCanciones {

    private final ServicioCanciones servicioCanciones;

    public ControladorCanciones(ServicioCanciones servicioCanciones) {
        this.servicioCanciones = servicioCanciones;
    }

    @GetMapping
    public String desplegarCanciones(Model model) {
        List<Cancion> canciones = servicioCanciones.obtenerTodasLasCanciones();
        model.addAttribute("listaCanciones", canciones);
        return "canciones";
    }

    @GetMapping("/detalle/{idCancion}")
    public String desplegarDetalleCancion(@PathVariable("idCancion") Long id, Model model) {
        Cancion cancion = servicioCanciones.obtenerCancionPorId(id);
        if (cancion == null) {
            return "redirect:/canciones";
        }
        model.addAttribute("cancion", cancion);
        return "detalleCancion";
    }

    @GetMapping("/formulario/agregar")
    public String formularioAgregarCancion(Model model) {
        model.addAttribute("cancion", new Cancion());
        return "agregarCancion";
    }

    @GetMapping("/formulario/editar/{idCancion}")
public String formularioEditarCancion(@PathVariable("idCancion") Long id, Model model) {
    Cancion cancion = servicioCanciones.obtenerCancionPorId(id);
    if (cancion == null) {
        return "redirect:/canciones";
    }
    model.addAttribute("cancion", cancion);
    return "editarCancion";
}
@GetMapping("/eliminar/{idCancion}")
public String procesarEliminarCancion(@PathVariable("idCancion") Long id) {
    servicioCanciones.eliminaCancion(id);
    return "redirect:/canciones";
}

@PostMapping("/procesa/editar/{idCancion}")
public String procesarEditarCancion(@PathVariable("idCancion") Long id,
                                    @Valid @ModelAttribute("cancion") Cancion cancion,
                                    BindingResult result) {
    if (result.hasErrors()) {
        return "editarCancion";
    }
    cancion.setId(id);
    servicioCanciones.actualizaCancion(cancion);
    return "redirect:/canciones";
}

    @PostMapping("/procesa/agregar")
    public String procesarAgregarCancion(@Valid @ModelAttribute("cancion") Cancion cancion, BindingResult result) {
        if (result.hasErrors()) {
            return "agregarCancion";
        }
        servicioCanciones.agregarCancion(cancion);
        return "redirect:/canciones";
    }
}