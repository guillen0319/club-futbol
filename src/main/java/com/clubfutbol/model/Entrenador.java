/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.persistence.Column
 *  javax.persistence.Entity
 *  javax.persistence.GeneratedValue
 *  javax.persistence.GenerationType
 *  javax.persistence.Id
 *  javax.persistence.OneToOne
 *  javax.persistence.Table
 */
package com.clubfutbol.model;

import com.clubfutbol.model.Club;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.OneToOne;
import javax.persistence.Table;

@Entity
@Table(name="entrenadores")
public class Entrenador {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;
    @Column(nullable=false)
    private String nombre;
    @Column(nullable=false)
    private String apellido;
    @Column(nullable=false)
    private Integer edad;
    @Column(nullable=false)
    private String nacionalidad;
    @OneToOne(mappedBy="entrenador")
    private Club club;

    public Entrenador(String nombre, String apellido, Integer edad, String nacionalidad) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.edad = edad;
        this.nacionalidad = nacionalidad;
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

    public Integer getEdad() {
        return this.edad;
    }

    public String getNacionalidad() {
        return this.nacionalidad;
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

    public void setEdad(Integer edad) {
        this.edad = edad;
    }

    public void setNacionalidad(String nacionalidad) {
        this.nacionalidad = nacionalidad;
    }

    public void setClub(Club club) {
        this.club = club;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof Entrenador)) {
            return false;
        }
        Entrenador other = (Entrenador)o;
        if (!other.canEqual(this)) {
            return false;
        }
        Long this$id = this.getId();
        Long other$id = other.getId();
        if (this$id == null ? other$id != null : !((Object)this$id).equals(other$id)) {
            return false;
        }
        Integer this$edad = this.getEdad();
        Integer other$edad = other.getEdad();
        if (this$edad == null ? other$edad != null : !((Object)this$edad).equals(other$edad)) {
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
        String this$nacionalidad = this.getNacionalidad();
        String other$nacionalidad = other.getNacionalidad();
        if (this$nacionalidad == null ? other$nacionalidad != null : !this$nacionalidad.equals(other$nacionalidad)) {
            return false;
        }
        Club this$club = this.getClub();
        Club other$club = other.getClub();
        return !(this$club == null ? other$club != null : !((Object)this$club).equals(other$club));
    }

    protected boolean canEqual(Object other) {
        return other instanceof Entrenador;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        Long $id = this.getId();
        result = result * 59 + ($id == null ? 43 : ((Object)$id).hashCode());
        Integer $edad = this.getEdad();
        result = result * 59 + ($edad == null ? 43 : ((Object)$edad).hashCode());
        String $nombre = this.getNombre();
        result = result * 59 + ($nombre == null ? 43 : $nombre.hashCode());
        String $apellido = this.getApellido();
        result = result * 59 + ($apellido == null ? 43 : $apellido.hashCode());
        String $nacionalidad = this.getNacionalidad();
        result = result * 59 + ($nacionalidad == null ? 43 : $nacionalidad.hashCode());
        Club $club = this.getClub();
        result = result * 59 + ($club == null ? 43 : ((Object)$club).hashCode());
        return result;
    }

    public String toString() {
        return "Entrenador(id=" + this.getId() + ", nombre=" + this.getNombre() + ", apellido=" + this.getApellido() + ", edad=" + this.getEdad() + ", nacionalidad=" + this.getNacionalidad() + ", club=" + String.valueOf(this.getClub()) + ")";
    }

    public Entrenador() {
    }

    public Entrenador(Long id, String nombre, String apellido, Integer edad, String nacionalidad, Club club) {
        this.id = id;
        this.nombre = nombre;
        this.apellido = apellido;
        this.edad = edad;
        this.nacionalidad = nacionalidad;
        this.club = club;
    }
}
