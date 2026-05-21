package ec.edu.uce.application.service;

import ec.edu.uce.domain.model.Estudiante;
import ec.edu.uce.domain.repository.EstudianteRepositrory;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class EstudianteService {
    @Inject
    private EstudianteRepositrory estudianteRepositoryImpl;
    public void guardar(Estudiante estudiante) {
        this.estudianteRepositoryImpl.crear(estudiante);
    }

    public void eliminar(Integer id) {
        this.estudianteRepositoryImpl.eliminar(id);
    }

    public void actualizar(Estudiante estudiante) {
        this.estudianteRepositoryImpl.actualizar(estudiante);
    }
    public Estudiante seleccionar_Id(Integer id) {
        return this.estudianteRepositoryImpl.seleccionar_Id(id);
    }
}
