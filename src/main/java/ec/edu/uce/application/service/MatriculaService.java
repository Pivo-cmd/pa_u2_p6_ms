package ec.edu.uce.application.service;

import ec.edu.uce.domain.model.Matricula;
import ec.edu.uce.domain.repository.MatriculaRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class MatriculaService {
    @Inject
    private MatriculaRepository mr;
    public void agregarMatricula(Matricula ma) {
        this.mr.agregar(ma);
    }
    public void buscarYMostrarMatricula(Integer id) {
        System.out.println("Buscando matricula con id: " + id);
        System.out.println(this.mr.buscar(id));
    }
}
