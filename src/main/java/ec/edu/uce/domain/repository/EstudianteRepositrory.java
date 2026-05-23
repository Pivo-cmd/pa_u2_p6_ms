package ec.edu.uce.domain.repository;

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
}
