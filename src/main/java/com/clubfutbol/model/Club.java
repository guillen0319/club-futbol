/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.persistence.CascadeType
 *  javax.persistence.Column
 *  javax.persistence.Entity
 *  javax.persistence.FetchType
 *  javax.persistence.GeneratedValue
 *  javax.persistence.GenerationType
 *  javax.persistence.Id
 *  javax.persistence.JoinColumn
 *  javax.persistence.JoinTable
 *  javax.persistence.ManyToMany
 *  javax.persistence.OneToMany
 *  javax.persistence.OneToOne
 *  javax.persistence.Table
 */
package com.clubfutbol.model;

import com.clubfutbol.model.Competicion;
import com.clubfutbol.model.Entrenador;
import com.clubfutbol.model.Jugador;
import java.util.ArrayList;
import java.util.List;
import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.JoinTable;
import javax.persistence.ManyToMany;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;
import javax.persistence.Table;

@Entity
@Table(name="clubes")
public class Club {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;
    @Column(nullable=false)
    private String nombre;
    @OneToOne(cascade={CascadeType.ALL}, fetch=FetchType.EAGER)
    @JoinColumn(name="entrenador_id", referencedColumnName="id")
    private Entrenador entrenador;
    @OneToMany(mappedBy="club", cascade={CascadeType.ALL}, orphanRemoval=true)
    private List<Jugador> jugadores = new ArrayList<Jugador>();
    @ManyToMany(cascade={CascadeType.PERSIST, CascadeType.MERGE})
    @JoinTable(name="clubes_competiciones", joinColumns={@JoinColumn(name="club_id")}, inverseJoinColumns={@JoinColumn(name="competicion_id")})
    private List<Competicion> competiciones = new ArrayList<Competicion>();

    public Club(String nombre) {
        this.nombre = nombre;
    }

    public void setEntrenador(Entrenador entrenador) {
        this.entrenador = entrenador;
        if (entrenador != null) {
            entrenador.setClub(this);
        }
    }

    public void addJugador(Jugador jugador) {
        this.jugadores.add(jugador);
        jugador.setClub(this);
    }

    public void removeJugador(Jugador jugador) {
        this.jugadores.remove(jugador);
        jugador.setClub(null);
    }

    public void addCompeticion(Competicion competicion) {
        this.competiciones.add(competicion);
        competicion.getClubes().add(this);
    }

    public void removeCompeticion(Competicion competicion) {
        this.competiciones.remove(competicion);
        competicion.getClubes().remove(this);
    }

    public Long getId() {
        return this.id;
    }

    public String getNombre() {
        return this.nombre;
    }

    public Entrenador getEntrenador() {
        return this.entrenador;
    }

    public List<Jugador> getJugadores() {
        return this.jugadores;
    }

    public List<Competicion> getCompeticiones() {
        return this.competiciones;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setJugadores(List<Jugador> jugadores) {
        this.jugadores = jugadores;
    }

    public void setCompeticiones(List<Competicion> competiciones) {
        this.competiciones = competiciones;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof Club)) {
            return false;
        }
        Club other = (Club)o;
        if (!other.canEqual(this)) {
            return false;
        }
        Long this$id = this.getId();
        Long other$id = other.getId();
        if (this$id == null ? other$id != null : !((Object)this$id).equals(other$id)) {
            return false;
        }
        String this$nombre = this.getNombre();
        String other$nombre = other.getNombre();
        if (this$nombre == null ? other$nombre != null : !this$nombre.equals(other$nombre)) {
            return false;
        }
        Entrenador this$entrenador = this.getEntrenador();
        Entrenador other$entrenador = other.getEntrenador();
        if (this$entrenador == null ? other$entrenador != null : !((Object)this$entrenador).equals(other$entrenador)) {
            return false;
        }
        List<Jugador> this$jugadores = this.getJugadores();
        List<Jugador> other$jugadores = other.getJugadores();
        if (this$jugadores == null ? other$jugadores != null : !((Object)this$jugadores).equals(other$jugadores)) {
            return false;
        }
        List<Competicion> this$competiciones = this.getCompeticiones();
        List<Competicion> other$competiciones = other.getCompeticiones();
        return !(this$competiciones == null ? other$competiciones != null : !((Object)this$competiciones).equals(other$competiciones));
    }

    protected boolean canEqual(Object other) {
        return other instanceof Club;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        Long $id = this.getId();
        result = result * 59 + ($id == null ? 43 : ((Object)$id).hashCode());
        String $nombre = this.getNombre();
        result = result * 59 + ($nombre == null ? 43 : $nombre.hashCode());
        Entrenador $entrenador = this.getEntrenador();
        result = result * 59 + ($entrenador == null ? 43 : ((Object)$entrenador).hashCode());
        List<Jugador> $jugadores = this.getJugadores();
        result = result * 59 + ($jugadores == null ? 43 : ((Object)$jugadores).hashCode());
        List<Competicion> $competiciones = this.getCompeticiones();
        result = result * 59 + ($competiciones == null ? 43 : ((Object)$competiciones).hashCode());
        return result;
    }

    public String toString() {
        return "Club(id=" + this.getId() + ", nombre=" + this.getNombre() + ", entrenador=" + String.valueOf(this.getEntrenador()) + ", jugadores=" + String.valueOf(this.getJugadores()) + ", competiciones=" + String.valueOf(this.getCompeticiones()) + ")";
    }

    public Club() {
    }

    public Club(Long id, String nombre, Entrenador entrenador, List<Jugador> jugadores, List<Competicion> competiciones) {
        this.id = id;
        this.nombre = nombre;
        this.entrenador = entrenador;
        this.jugadores = jugadores;
        this.competiciones = competiciones;
    }
}
