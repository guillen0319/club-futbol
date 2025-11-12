/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.springframework.data.jpa.repository.JpaRepository
 *  org.springframework.stereotype.Repository
 */
package com.clubfutbol.repository;

import com.clubfutbol.model.Club;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ClubRepository
extends JpaRepository<Club, Long> {
    public List<Club> findByNombreContainingIgnoreCase(String var1);

    public boolean existsByNombre(String var1);
}
