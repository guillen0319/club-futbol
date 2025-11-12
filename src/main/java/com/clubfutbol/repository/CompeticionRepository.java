/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.springframework.data.jpa.repository.JpaRepository
 *  org.springframework.stereotype.Repository
 */
package com.clubfutbol.repository;

import com.clubfutbol.model.Competicion;
import java.time.LocalDate;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CompeticionRepository
extends JpaRepository<Competicion, Long> {
    public List<Competicion> findByNombreContainingIgnoreCase(String var1);

    public List<Competicion> findByFechaInicioBetween(LocalDate var1, LocalDate var2);
}
