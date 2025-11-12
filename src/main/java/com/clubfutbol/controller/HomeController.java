/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.springframework.beans.factory.annotation.Autowired
 *  org.springframework.stereotype.Controller
 *  org.springframework.ui.Model
 *  org.springframework.web.bind.annotation.GetMapping
 */
package com.clubfutbol.controller;

import com.clubfutbol.service.ClubService;
import com.clubfutbol.service.CompeticionService;
import com.clubfutbol.service.EntrenadorService;
import com.clubfutbol.service.JugadorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {
    @Autowired
    private ClubService clubService;
    @Autowired
    private JugadorService jugadorService;
    @Autowired
    private EntrenadorService entrenadorService;
    @Autowired
    private CompeticionService competicionService;

    @GetMapping(value={"/"})
    public String home(Model model) {
        model.addAttribute("totalClubes", (Object)this.clubService.obtenerTodos().size());
        model.addAttribute("totalJugadores", (Object)this.jugadorService.obtenerTodos().size());
        model.addAttribute("totalEntrenadores", (Object)this.entrenadorService.obtenerTodos().size());
        model.addAttribute("totalCompeticiones", (Object)this.competicionService.obtenerTodas().size());
        return "index";
    }
}
