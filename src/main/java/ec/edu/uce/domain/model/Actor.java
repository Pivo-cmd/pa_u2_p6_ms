package ec.edu.uce.domain.model;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Entity
@Table(name = "actor")
public class Actor {
    @Id
    @SequenceGenerator(name = "actor_seq_gen", sequenceName = "actor_seq", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "actor_seq_gen")
    @Column(name = "act_id")
    private Integer id;
    @Column(name = "act_nombre")
    private String nombre;
    @Column(name = "act_anios_experiencia")
    private Integer aniosExperiencia;
    @ManyToMany(cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    @JoinTable(name = "actor_pelicula",
        joinColumns = @JoinColumn(name = "acpe_id_actor"),
        inverseJoinColumns = @JoinColumn(name = "acpe_id_pelicula"))
    private List<Pelicula> peliculas;
    
    public Integer getId() {
        return id;
    }
    public void setId(Integer id) {
        this.id = id;
    }
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public Integer getAniosExperiencia() {
        return aniosExperiencia;
    }
    public void setAniosExperiencia(Integer aniosExperiencia) {
        this.aniosExperiencia = aniosExperiencia;
    }
    @Override
    public String toString() {
        return "Actor [id=" + id + ", nombre=" + nombre + ", anios Experiencia=" + aniosExperiencia + "]";
    }
    public List<Pelicula> getPeliculas() {
        return peliculas;
    }
    public void setPeliculas(List<Pelicula> peliculas) {
        this.peliculas = peliculas;
    }
}
