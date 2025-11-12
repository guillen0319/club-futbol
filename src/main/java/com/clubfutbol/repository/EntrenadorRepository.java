/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.springframework.data.jpa.repository.JpaRepository
 *  org.springframework.stereotype.Repository
 */
package com.clubfutbol.repository;

import com.clubfutbol.model.Entrenador;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EntrenadorRepository
extends JpaRepository<Entrenador, Long> {
    public List<Entrenador> findByNacionalidad(String var1);

    public List<Entrenador> findByApellidoContainingIgnoreCase(String var1);
}
