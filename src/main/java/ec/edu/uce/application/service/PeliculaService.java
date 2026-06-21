package ec.edu.uce.application.service;

import ec.edu.uce.domain.model.Pelicula;
import ec.edu.uce.domain.repository.PeliculaRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class PeliculaService {
    @Inject
    private PeliculaRepository repo;
    public void agregar(Pelicula peli){
        this.repo.agregar(peli);
    }
    public Pelicula buscarPorId(Integer id){
        return this.repo.buscar(id);
    }
}
