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
 *  org.springframework.web.bind.annotation.RequestParam
 */
package com.clubfutbol.controller;

import com.clubfutbol.model.Club;
import com.clubfutbol.model.Entrenador;
import com.clubfutbol.service.ClubService;
import com.clubfutbol.service.CompeticionService;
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
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping(value={"/clubes"})
public class ClubController {
    @Autowired
    private ClubService clubService;
    @Autowired
    private EntrenadorService entrenadorService;
    @Autowired
    private CompeticionService competicionService;

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("clubes", this.clubService.obtenerTodos());
        return "clubes/lista";
    }

    @GetMapping(value={"/nuevo"})
    public String mostrarFormularioNuevo(Model model) {
        model.addAttribute("club", (Object)new Club());
        model.addAttribute("entrenadores", this.entrenadorService.obtenerTodos());
        return "clubes/formulario";
    }

    @GetMapping(value={"/editar/{id}"})
    public String mostrarFormularioEditar(@PathVariable Long id, Model model) {
        Optional<Club> club = this.clubService.obtenerPorId(id);
        if (club.isPresent()) {
            model.addAttribute("club", (Object)club.get());
            model.addAttribute("entrenadores", this.entrenadorService.obtenerTodos());
            return "clubes/formulario";
        }
        return "redirect:/clubes";
    }

    @PostMapping(value={"/guardar"})
    public String guardar(@ModelAttribute Club club, @RequestParam(required=false) Long entrenadorId) {
        if (entrenadorId != null) {
            Optional<Entrenador> entrenador = this.entrenadorService.obtenerPorId(entrenadorId);
            entrenador.ifPresent(club::setEntrenador);
        }
        this.clubService.guardar(club);
        return "redirect:/clubes";
    }

    @GetMapping(value={"/eliminar/{id}"})
    public String eliminar(@PathVariable Long id) {
        this.clubService.eliminar(id);
        return "redirect:/clubes";
    }

    @GetMapping(value={"/detalle/{id}"})
    public String verDetalle(@PathVariable Long id, Model model) {
        Optional<Club> club = this.clubService.obtenerPorId(id);
        if (club.isPresent()) {
            model.addAttribute("club", (Object)club.get());
            model.addAttribute("competiciones", this.competicionService.obtenerTodas());
            return "clubes/detalle";
        }
        return "redirect:/clubes";
    }

    @PostMapping(value={"/inscribir/{clubId}/{competicionId}"})
    public String inscribirEnCompeticion(@PathVariable Long clubId, @PathVariable Long competicionId) {
        this.clubService.inscribirEnCompeticion(clubId, competicionId);
        return "redirect:/clubes/detalle/" + clubId;
    }
}
