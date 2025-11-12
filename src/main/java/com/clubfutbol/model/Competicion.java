/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.persistence.Column
 *  javax.persistence.Entity
 *  javax.persistence.GeneratedValue
 *  javax.persistence.GenerationType
 *  javax.persistence.Id
 *  javax.persistence.ManyToMany
 *  javax.persistence.Table
 */
package com.clubfutbol.model;

import com.clubfutbol.model.Club;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.ManyToMany;
import javax.persistence.Table;

@Entity
@Table(name="competiciones")
public class Competicion {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;
    @Column(nullable=false)
    private String nombre;
    @Column(nullable=false)
    private Integer montoPremio;
    @Column(nullable=false)
    private LocalDate fechaInicio;
    @Column(nullable=false)
    private LocalDate fechaFin;
    @ManyToMany(mappedBy="competiciones")
    private List<Club> clubes = new ArrayList<Club>();

    public Competicion(String nombre, Integer montoPremio, LocalDate fechaInicio, LocalDate fechaFin) {
        this.nombre = nombre;
        this.montoPremio = montoPremio;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
    }

    public Long getId() {
        return this.id;
    }

    public String getNombre() {
        return this.nombre;
    }

    public Integer getMontoPremio() {
        return this.montoPremio;
    }

    public LocalDate getFechaInicio() {
        return this.fechaInicio;
    }

    public LocalDate getFechaFin() {
        return this.fechaFin;
    }

    public List<Club> getClubes() {
        return this.clubes;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setMontoPremio(Integer montoPremio) {
        this.montoPremio = montoPremio;
    }

    public void setFechaInicio(LocalDate fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    public void setFechaFin(LocalDate fechaFin) {
        this.fechaFin = fechaFin;
    }

    public void setClubes(List<Club> clubes) {
        this.clubes = clubes;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof Competicion)) {
            return false;
        }
        Competicion other = (Competicion)o;
        if (!other.canEqual(this)) {
            return false;
        }
        Long this$id = this.getId();
        Long other$id = other.getId();
        if (this$id == null ? other$id != null : !((Object)this$id).equals(other$id)) {
            return false;
        }
        Integer this$montoPremio = this.getMontoPremio();
        Integer other$montoPremio = other.getMontoPremio();
        if (this$montoPremio == null ? other$montoPremio != null : !((Object)this$montoPremio).equals(other$montoPremio)) {
            return false;
        }
        String this$nombre = this.getNombre();
        String other$nombre = other.getNombre();
        if (this$nombre == null ? other$nombre != null : !this$nombre.equals(other$nombre)) {
            return false;
        }
        LocalDate this$fechaInicio = this.getFechaInicio();
        LocalDate other$fechaInicio = other.getFechaInicio();
        if (this$fechaInicio == null ? other$fechaInicio != null : !((Object)this$fechaInicio).equals(other$fechaInicio)) {
            return false;
        }
        LocalDate this$fechaFin = this.getFechaFin();
        LocalDate other$fechaFin = other.getFechaFin();
        if (this$fechaFin == null ? other$fechaFin != null : !((Object)this$fechaFin).equals(other$fechaFin)) {
            return false;
        }
        List<Club> this$clubes = this.getClubes();
        List<Club> other$clubes = other.getClubes();
        return !(this$clubes == null ? other$clubes != null : !((Object)this$clubes).equals(other$clubes));
    }

    protected boolean canEqual(Object other) {
        return other instanceof Competicion;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        Long $id = this.getId();
        result = result * 59 + ($id == null ? 43 : ((Object)$id).hashCode());
        Integer $montoPremio = this.getMontoPremio();
        result = result * 59 + ($montoPremio == null ? 43 : ((Object)$montoPremio).hashCode());
        String $nombre = this.getNombre();
        result = result * 59 + ($nombre == null ? 43 : $nombre.hashCode());
        LocalDate $fechaInicio = this.getFechaInicio();
        result = result * 59 + ($fechaInicio == null ? 43 : ((Object)$fechaInicio).hashCode());
        LocalDate $fechaFin = this.getFechaFin();
        result = result * 59 + ($fechaFin == null ? 43 : ((Object)$fechaFin).hashCode());
        List<Club> $clubes = this.getClubes();
        result = result * 59 + ($clubes == null ? 43 : ((Object)$clubes).hashCode());
        return result;
    }

    public String toString() {
        return "Competicion(id=" + this.getId() + ", nombre=" + this.getNombre() + ", montoPremio=" + this.getMontoPremio() + ", fechaInicio=" + String.valueOf(this.getFechaInicio()) + ", fechaFin=" + String.valueOf(this.getFechaFin()) + ", clubes=" + String.valueOf(this.getClubes()) + ")";
    }

    public Competicion() {
    }

    public Competicion(Long id, String nombre, Integer montoPremio, LocalDate fechaInicio, LocalDate fechaFin, List<Club> clubes) {
        this.id = id;
        this.nombre = nombre;
        this.montoPremio = montoPremio;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
        this.clubes = clubes;
    }
}
