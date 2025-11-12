/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.springframework.beans.factory.annotation.Autowired
 *  org.springframework.stereotype.Service
 *  org.springframework.transaction.annotation.Transactional
 */
package com.clubfutbol.service;

import com.clubfutbol.model.Jugador;
import com.clubfutbol.repository.JugadorRepository;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class JugadorService {
    @Autowired
    private JugadorRepository jugadorRepository;

    public List<Jugador> obtenerTodos() {
        return this.jugadorRepository.findAll();
    }

    public Optional<Jugador> obtenerPorId(Long id) {
        return this.jugadorRepository.findById(id);
    }

    public Jugador guardar(Jugador jugador) {
        return (Jugador)this.jugadorRepository.save(jugador);
    }

    public void eliminar(Long id) {
        this.jugadorRepository.deleteById(id);
    }

    public List<Jugador> obtenerPorClub(Long clubId) {
        return this.jugadorRepository.findByClubId(clubId);
    }

    public List<Jugador> obtenerPorPosicion(String posicion) {
        return this.jugadorRepository.findByPosicion(posicion);
    }
}
