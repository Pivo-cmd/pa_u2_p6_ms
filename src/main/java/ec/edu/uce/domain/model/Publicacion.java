package ec.edu.uce.domain.model;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Entity
@Table(name = "publicacion")
public class Publicacion {
    @Id
    @SequenceGenerator(name = "publicacion_seq_gen", sequenceName = "publicacion_seq", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "publicacion_seq_gen")
    @Column(name = "publ_id")
    private Integer id;
    @Column(name = "publ_titulo")
    private String titulo;
    @Column(name = "publ_fecha")
    private LocalDate fecha;
    @ManyToOne
    private Usuario autor;
    public Integer getId() {
        return id;
    }
    public void setId(Integer id) {
        this.id = id;
    }
    public String getTitulo() {
        return titulo;
    }
    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }
    public LocalDate getFecha() {
        return fecha;
    }
    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }
    public Usuario getAutor() {
        return autor;
    }
    public void setAutor(Usuario autor) {
        this.autor = autor;
    }
    @Override
    public String toString() {
        return "Publicacion [id=" + id + ", titulo=" + titulo + ", fecha=" + fecha + "]";
    }
    
}
