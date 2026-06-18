package ec.edu.uce.domain.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Entity
@Table(name = "materia")
public class Materia {
    @Id
    @SequenceGenerator(name = "seq_materia_gen", sequenceName = "seq_materia", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_materia_gen")
    @Column(name = "mat_id")
    private Integer id;
    @Column(name = "mat_nombre")
    private String nombre;
    @Column(name = "mat_num_creditos")
    private Integer numCreditos;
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
    public Integer getNumCreditos() {
        return numCreditos;
    }
    public void setNumCreditos(Integer numCreditos) {
        this.numCreditos = numCreditos;
    }
}
