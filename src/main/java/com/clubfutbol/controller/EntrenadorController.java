/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.springframework.beans.factory.annotation.Autowired
 *  org.springframework.stereotype.Controller
 *  org.springframework.ui.Model
 *  org.springframework.web.bind.annotation.GetMapping
 *  org.springframework.web.bind.annotation.ModelAttribute
 *  org.springframework.web.bind.annotation.PathVariable
 *  org.springframework.web.bind.annotation.PostMapping
 *  org.springframework.web.bind.annotation.RequestMapping
 */
package com.clubfutbol.controller;

import com.clubfutbol.model.Entrenador;
import com.clubfutbol.service.EntrenadorService;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping(value={"/entrenadores"})
public class EntrenadorController {
    @Autowired
    private EntrenadorService entrenadorService;

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("entrenadores", this.entrenadorService.obtenerTodos());
        return "entrenadores/lista";
    }

    @GetMapping(value={"/nuevo"})
    public String mostrarFormularioNuevo(Model model) {
        model.addAttribute("entrenador", (Object)new Entrenador());
        return "entrenadores/formulario";
    }

    @GetMapping(value={"/editar/{id}"})
    public String mostrarFormularioEditar(@PathVariable Long id, Model model) {
        Optional<Entrenador> entrenador = this.entrenadorService.obtenerPorId(id);
        if (entrenador.isPresent()) {
            model.addAttribute("entrenador", (Object)entrenador.get());
            return "entrenadores/formulario";
        }
        return "redirect:/entrenadores";
    }

    @PostMapping(value={"/guardar"})
    public String guardar(@ModelAttribute Entrenador entrenador) {
        this.entrenadorService.guardar(entrenador);
        return "redirect:/entrenadores";
    }

    @GetMapping(value={"/eliminar/{id}"})
    public String eliminar(@PathVariable Long id) {
        this.entrenadorService.eliminar(id);
        return "redirect:/entrenadores";
    }
}
