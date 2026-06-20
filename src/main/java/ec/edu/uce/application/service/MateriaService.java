package ec.edu.uce.application.service;

import ec.edu.uce.domain.model.Materia;
import ec.edu.uce.domain.repository.MateriaRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class MateriaService {
    @Inject
    private MateriaRepository repo;
    public void guardar(Materia materia) {
        this.repo.insertar(materia);
    }
    public Materia buscar(Integer id) {
        return this.repo.buscar(id);
    }
    public void buscarYMostrar(Integer id) {
        System.out.println(this.repo.buscar(id));
    }
}
