package ec.edu.uce.domain.repository;

import ec.edu.uce.domain.model.Estudiante;

public interface EstudianteRepositrory {
    public void crear(Estudiante estudiante);

    public Estudiante seleccionar_Id(Integer id);

    public void actualizar(Estudiante estudiante);

    public void eliminar(Estudiante estudiante);
}
