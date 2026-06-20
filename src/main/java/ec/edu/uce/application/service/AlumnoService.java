package ec.edu.uce.application.service;

import ec.edu.uce.domain.model.Alumno;
import ec.edu.uce.domain.repository.AlumnoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class AlumnoService {
    @Inject
    private AlumnoRepository repo;

    public void guardar(Alumno alumno) {
        this.repo.insertar(alumno);
    }
    public Alumno buscar(Integer id) {
        return this.repo.buscar(id);
    }
    public void buscarYMostrar(Integer id) {
        System.out.println(this.repo.buscar(id));
    }
}
