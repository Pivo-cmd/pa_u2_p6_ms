package ec.edu.uce.domain.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Entity
@Table(name = "profesor")
@NamedQueries({
    @NamedQuery(name = "Profesor.salarioSuperiorPromedio",
    query = "SELECT p FROM Profesor p WHERE p.salario > (SELECT AVG(p2.salario) FROM Profesor p2)"),
    @NamedQuery(name = "Profesor.buscarSalarioMayor",
    query = "SELECT p FROM Profesor p WHERE p.salario = (SELECT MAX(p2.salario) FROM Profesor p2)"),
    @NamedQuery(name = "Profesor.buscarSalarioMenor",
    query = "SELECT p FROM Profesor p WHERE p.salario = (SELECT MIN(p2.salario) FROM Profesor p2)"),
    @NamedQuery(name = "Profesor.listarOrdenSalario",
    query = "SELECT p FROM Profesor p ORDER BY p.salario DESC"),
    @NamedQuery(name = "Profesor.listarRangoSalario",
    query = "SELECT p FROM Profesor p WHERE p.salario BETWEEN :min AND :max")
})
public class Profesor {
    @Id
    @SequenceGenerator(name = "seq_generador", sequenceName = "seq_profesor", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_generador")
    @Column(name = "prof_id")
    private Integer id;
    @Column(name = "prof_cedula")
    private String cedula;
    @Column(name = "prof_nombre")
    private String nombre;
    @Column(name = "prof_apellido")
    private String apellido;
    @Column(name = "prof_genero")
    private String genero;
    @Column(name = "prof_salario")
    private Double salario;
    @Column(name = "prof_titulo")
    private String titulo;
    @Column(name = "prof_departamento")
    private String departamento;
    @Column(name = "prof_correo")
    private String correo;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getCedula() {
        return cedula;
    }

    public void setCedula(String cedula) {
        this.cedula = cedula;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public Double getSalario() {
        return salario;
    }

    public void setSalario(Double salario) {
        this.salario = salario;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getDepartamento() {
        return departamento;
    }

    public void setDepartamento(String departamento) {
        this.departamento = departamento;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }
    
    @Override
    public String toString() {
        return "Profesor [id=" + id + ", cedula=" + cedula + ", nombre=" + nombre + ", apellido=" + apellido
                + ", genero=" + genero + ", salario=" + salario + ", titulo=" + titulo + ", departamento="
                + departamento + ", correo=" + correo + "]";
    }

}
