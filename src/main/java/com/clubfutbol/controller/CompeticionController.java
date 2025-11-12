/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.springframework.beans.factory.annotation.Autowired
 *  org.springframework.stereotype.Controller
 *  org.springframework.ui.Model
 *  org.springframework.web.bind.WebDataBinder
 *  org.springframework.web.bind.annotation.GetMapping
 *  org.springframework.web.bind.annotation.InitBinder
 *  org.springframework.web.bind.annotation.ModelAttribute
 *  org.springframework.web.bind.annotation.PathVariable
 *  org.springframework.web.bind.annotation.PostMapping
 *  org.springframework.web.bind.annotation.RequestMapping
 */
package com.clubfutbol.controller;

import com.clubfutbol.model.Competicion;
import com.clubfutbol.service.CompeticionService;
import java.beans.PropertyEditor;
import java.beans.PropertyEditorSupport;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.InitBinder;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping(value={"/competiciones"})
public class CompeticionController {
    @Autowired
    private CompeticionService competicionService;

    @InitBinder
    public void initBinder(WebDataBinder binder) {
        binder.registerCustomEditor(LocalDate.class, (PropertyEditor)new PropertyEditorSupport(){

            @Override
            public void setAsText(String text) throws IllegalArgumentException {
                if (text != null && !text.isEmpty()) {
                    this.setValue(LocalDate.parse(text, DateTimeFormatter.ISO_LOCAL_DATE));
                }
            }
        });
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("competiciones", this.competicionService.obtenerTodas());
        return "competiciones/lista";
    }

    @GetMapping(value={"/nuevo"})
    public String mostrarFormularioNuevo(Model model) {
        model.addAttribute("competicion", (Object)new Competicion());
        return "competiciones/formulario";
    }

    @GetMapping(value={"/editar/{id}"})
    public String mostrarFormularioEditar(@PathVariable Long id, Model model) {
        Optional<Competicion> competicion = this.competicionService.obtenerPorId(id);
        if (competicion.isPresent()) {
            model.addAttribute("competicion", (Object)competicion.get());
            return "competiciones/formulario";
        }
        return "redirect:/competiciones";
    }

    @PostMapping(value={"/guardar"})
    public String guardar(@ModelAttribute Competicion competicion) {
        this.competicionService.guardar(competicion);
        return "redirect:/competiciones";
    }

    @GetMapping(value={"/eliminar/{id}"})
    public String eliminar(@PathVariable Long id) {
        this.competicionService.eliminar(id);
        return "redirect:/competiciones";
    }
}
