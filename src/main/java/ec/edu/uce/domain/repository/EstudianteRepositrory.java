package ec.edu.uce.domain.repository;

import java.time.LocalDate;
import java.util.List;

import ec.edu.uce.domain.model.Estudiante;

public interface EstudianteRepositrory {
    public void crear(Estudiante estudiante);

    public Estudiante seleccionar_Id(Integer id);

    public void actualizar(Estudiante estudiante);

    public void eliminar(Integer id);

    public List<Estudiante> seleccionarTodo();

    public List<Estudiante> seleccionar_Nombre(String nombre);

    public Estudiante seleccionar_Cedula(String cedula);

    public List<Estudiante> seleccionar_Genero(String genero);

    public List<Estudiante> seleccionar_Genero_Typed(String genero);

    public List<Estudiante> seleccionar_Rango_Fechas(LocalDate fechaInicio, LocalDate fechaFin);

    public Long seleccionar_contar();

    public List<Estudiante> seleccionarTodo_Native();

    public List<Estudiante> seleccionarTodo_Criteria();

    public List<Estudiante> seleccionar_Nombre_Criteria(String nombre);

    public List<Estudiante> seleccionar_dinamico_Criteria(String nombre, String apellido);
}
