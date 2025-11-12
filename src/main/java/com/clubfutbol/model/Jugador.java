/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.persistence.Column
 *  javax.persistence.Entity
 *  javax.persistence.FetchType
 *  javax.persistence.GeneratedValue
 *  javax.persistence.GenerationType
 *  javax.persistence.Id
 *  javax.persistence.JoinColumn
 *  javax.persistence.ManyToOne
 *  javax.persistence.Table
 */
package com.clubfutbol.model;

import com.clubfutbol.model.Club;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

@Entity
@Table(name="jugadores")
public class Jugador {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;
    @Column(nullable=false)
    private String nombre;
    @Column(nullable=false)
    private String apellido;
    @Column(nullable=false)
    private Integer numero;
    @Column(nullable=false)
    private String posicion;
    @ManyToOne(fetch=FetchType.LAZY)
    @JoinColumn(name="id_club")
    private Club club;

    public Jugador(String nombre, String apellido, Integer numero, String posicion) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.numero = numero;
        this.posicion = posicion;
    }

    public Long getId() {
        return this.id;
    }

    public String getNombre() {
        return this.nombre;
    }

    public String getApellido() {
        return this.apellido;
    }

    public Integer getNumero() {
        return this.numero;
    }

    public String getPosicion() {
        return this.posicion;
    }

    public Club getClub() {
        return this.club;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public void setNumero(Integer numero) {
        this.numero = numero;
    }

    public void setPosicion(String posicion) {
        this.posicion = posicion;
    }

    public void setClub(Club club) {
        this.club = club;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof Jugador)) {
            return false;
        }
        Jugador other = (Jugador)o;
        if (!other.canEqual(this)) {
            return false;
        }
        Long this$id = this.getId();
        Long other$id = other.getId();
        if (this$id == null ? other$id != null : !((Object)this$id).equals(other$id)) {
            return false;
        }
        Integer this$numero = this.getNumero();
        Integer other$numero = other.getNumero();
        if (this$numero == null ? other$numero != null : !((Object)this$numero).equals(other$numero)) {
            return false;
        }
        String this$nombre = this.getNombre();
        String other$nombre = other.getNombre();
        if (this$nombre == null ? other$nombre != null : !this$nombre.equals(other$nombre)) {
            return false;
        }
        String this$apellido = this.getApellido();
        String other$apellido = other.getApellido();
        if (this$apellido == null ? other$apellido != null : !this$apellido.equals(other$apellido)) {
            return false;
        }
        String this$posicion = this.getPosicion();
        String other$posicion = other.getPosicion();
        if (this$posicion == null ? other$posicion != null : !this$posicion.equals(other$posicion)) {
            return false;
        }
        Club this$club = this.getClub();
        Club other$club = other.getClub();
        return !(this$club == null ? other$club != null : !((Object)this$club).equals(other$club));
    }

    protected boolean canEqual(Object other) {
        return other instanceof Jugador;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        Long $id = this.getId();
        result = result * 59 + ($id == null ? 43 : ((Object)$id).hashCode());
        Integer $numero = this.getNumero();
        result = result * 59 + ($numero == null ? 43 : ((Object)$numero).hashCode());
        String $nombre = this.getNombre();
        result = result * 59 + ($nombre == null ? 43 : $nombre.hashCode());
        String $apellido = this.getApellido();
        result = result * 59 + ($apellido == null ? 43 : $apellido.hashCode());
        String $posicion = this.getPosicion();
        result = result * 59 + ($posicion == null ? 43 : $posicion.hashCode());
        Club $club = this.getClub();
        result = result * 59 + ($club == null ? 43 : ((Object)$club).hashCode());
        return result;
    }

    public String toString() {
        return "Jugador(id=" + this.getId() + ", nombre=" + this.getNombre() + ", apellido=" + this.getApellido() + ", numero=" + this.getNumero() + ", posicion=" + this.getPosicion() + ", club=" + String.valueOf(this.getClub()) + ")";
    }

    public Jugador() {
    }

    public Jugador(Long id, String nombre, String apellido, Integer numero, String posicion, Club club) {
        this.id = id;
        this.nombre = nombre;
        this.apellido = apellido;
        this.numero = numero;
        this.posicion = posicion;
        this.club = club;
    }
}
