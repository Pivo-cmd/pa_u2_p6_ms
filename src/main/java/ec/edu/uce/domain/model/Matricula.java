package ec.edu.uce.domain.model;

import java.time.LocalDate;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Entity
@Table(name = "matricula")
public class Matricula {
    @Id
    @SequenceGenerator(name = "seq_generador_matricula", sequenceName = "seq_matricula", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_generador_matricula")
    @Column(name = "mat_id")
    private Integer id;
    @Column(name = "mat_codigo")
    private String codigo;
    @Column(name = "mat_fecha")
    private LocalDate fechaEmision;
    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "mat_vehiculo")
    private Vehiculo vehiculo;
    public Integer getId() {
        return id;
    }
    public void setId(Integer id) {
        this.id = id;
    }
    public String getCodigo() {
        return codigo;
    }
    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }
    public LocalDate getFechaEmision() {
        return fechaEmision;
    }
    public void setFechaEmision(LocalDate fechaEmision) {
        this.fechaEmision = fechaEmision;
    }
    public Vehiculo getVehiculo() {
        return vehiculo;
    }
    public void setVehiculo(Vehiculo vehiculo) {
        this.vehiculo = vehiculo;
    }
    @Override
    public String toString() {
        return "Matricula [id=" + id + ", codigo=" + codigo + ", fechaEmision=" + fechaEmision + ", vehiculo="
                + vehiculo + "]";
    }
}
