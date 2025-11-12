/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.springframework.beans.factory.annotation.Autowired
 *  org.springframework.stereotype.Service
 *  org.springframework.transaction.annotation.Transactional
 */
package com.clubfutbol.service;

import com.clubfutbol.model.Club;
import com.clubfutbol.model.Competicion;
import com.clubfutbol.model.Entrenador;
import com.clubfutbol.model.Jugador;
import com.clubfutbol.repository.ClubRepository;
import com.clubfutbol.repository.CompeticionRepository;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class ClubService {
    @Autowired
    private ClubRepository clubRepository;
    @Autowired
    private CompeticionRepository competicionRepository;

    public List<Club> obtenerTodos() {
        return this.clubRepository.findAll();
    }

    public Optional<Club> obtenerPorId(Long id) {
        return this.clubRepository.findById(id);
    }

    public Club guardar(Club club) {
        return (Club)this.clubRepository.save(club);
    }

    public void eliminar(Long id) {
        this.clubRepository.deleteById(id);
    }

    public Club asignarEntrenador(Long clubId, Entrenador entrenador) {
        Optional clubOpt = this.clubRepository.findById(clubId);
        if (clubOpt.isPresent()) {
            Club club = (Club)clubOpt.get();
            club.setEntrenador(entrenador);
            return (Club)this.clubRepository.save(club);
        }
        throw new RuntimeException("Club no encontrado");
    }

    public Club agregarJugador(Long clubId, Jugador jugador) {
        Optional clubOpt = this.clubRepository.findById(clubId);
        if (clubOpt.isPresent()) {
            Club club = (Club)clubOpt.get();
            club.addJugador(jugador);
            return (Club)this.clubRepository.save(club);
        }
        throw new RuntimeException("Club no encontrado");
    }

    public Club inscribirEnCompeticion(Long clubId, Long competicionId) {
        Club club = (Club)this.clubRepository.findById(clubId).orElseThrow(() -> new RuntimeException("Club no encontrado"));
        Competicion competicion = (Competicion)this.competicionRepository.findById(competicionId).orElseThrow(() -> new RuntimeException("Competici\u00f3n no encontrada"));
        if (!club.getCompeticiones().contains(competicion)) {
            club.getCompeticiones().add(competicion);
            competicion.getClubes().add(club);
        }
        return (Club)this.clubRepository.save(club);
    }
}
