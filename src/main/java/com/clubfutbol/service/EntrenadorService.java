/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.springframework.beans.factory.annotation.Autowired
 *  org.springframework.stereotype.Service
 *  org.springframework.transaction.annotation.Transactional
 */
package com.clubfutbol.service;

import com.clubfutbol.model.Entrenador;
import com.clubfutbol.repository.EntrenadorRepository;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class EntrenadorService {
    @Autowired
    private EntrenadorRepository entrenadorRepository;

    public List<Entrenador> obtenerTodos() {
        return this.entrenadorRepository.findAll();
    }

    public Optional<Entrenador> obtenerPorId(Long id) {
        return this.entrenadorRepository.findById(id);
    }

    public Entrenador guardar(Entrenador entrenador) {
        return (Entrenador)this.entrenadorRepository.save(entrenador);
    }

    public void eliminar(Long id) {
        this.entrenadorRepository.deleteById(id);
    }

    public List<Entrenador> obtenerPorNacionalidad(String nacionalidad) {
        return this.entrenadorRepository.findByNacionalidad(nacionalidad);
    }
}
