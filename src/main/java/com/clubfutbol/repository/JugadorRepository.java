/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.springframework.data.jpa.repository.JpaRepository
 *  org.springframework.stereotype.Repository
 */
package com.clubfutbol.repository;

import com.clubfutbol.model.Jugador;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface JugadorRepository
extends JpaRepository<Jugador, Long> {
    public List<Jugador> findByClubId(Long var1);

    public List<Jugador> findByPosicion(String var1);

    public List<Jugador> findByNumero(Integer var1);
}
