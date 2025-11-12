/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.springframework.beans.factory.annotation.Autowired
 *  org.springframework.stereotype.Service
 *  org.springframework.transaction.annotation.Transactional
 */
package com.clubfutbol.service;

import com.clubfutbol.model.Competicion;
import com.clubfutbol.repository.CompeticionRepository;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class CompeticionService {
    @Autowired
    private CompeticionRepository competicionRepository;

    public List<Competicion> obtenerTodas() {
        return this.competicionRepository.findAll();
    }

    public Optional<Competicion> obtenerPorId(Long id) {
        return this.competicionRepository.findById(id);
    }

    public Competicion guardar(Competicion competicion) {
        return (Competicion)this.competicionRepository.save(competicion);
    }

    public void eliminar(Long id) {
        this.competicionRepository.deleteById(id);
    }

    public List<Competicion> buscarPorNombre(String nombre) {
        return this.competicionRepository.findByNombreContainingIgnoreCase(nombre);
    }
}
