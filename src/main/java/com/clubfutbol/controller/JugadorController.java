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
import com.clubfutbol.model.Jugador;
import com.clubfutbol.service.ClubService;
import com.clubfutbol.service.JugadorService;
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
@RequestMapping(value={"/jugadores"})
public class JugadorController {
    @Autowired
    private JugadorService jugadorService;
    @Autowired
    private ClubService clubService;

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("jugadores", this.jugadorService.obtenerTodos());
        return "jugadores/lista";
    }

    @GetMapping(value={"/nuevo"})
    public String mostrarFormularioNuevo(Model model) {
        model.addAttribute("jugador", (Object)new Jugador());
        model.addAttribute("clubes", this.clubService.obtenerTodos());
        return "jugadores/formulario";
    }

    @GetMapping(value={"/editar/{id}"})
    public String mostrarFormularioEditar(@PathVariable Long id, Model model) {
        Optional<Jugador> jugador = this.jugadorService.obtenerPorId(id);
        if (jugador.isPresent()) {
            model.addAttribute("jugador", (Object)jugador.get());
            model.addAttribute("clubes", this.clubService.obtenerTodos());
            return "jugadores/formulario";
        }
        return "redirect:/jugadores";
    }

    @PostMapping(value={"/guardar"})
    public String guardar(@ModelAttribute Jugador jugador, @RequestParam(required=false) Long clubId) {
        if (clubId != null) {
            Optional<Club> club = this.clubService.obtenerPorId(clubId);
            club.ifPresent(jugador::setClub);
        }
        this.jugadorService.guardar(jugador);
        return "redirect:/jugadores";
    }

    @GetMapping(value={"/eliminar/{id}"})
    public String eliminar(@PathVariable Long id) {
        this.jugadorService.eliminar(id);
        return "redirect:/jugadores";
    }
}
