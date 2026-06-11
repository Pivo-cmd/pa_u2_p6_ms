package ec.edu.uce.application.service;

import ec.edu.uce.domain.model.Ciudadano;
import ec.edu.uce.infrastructure.repository.CiudadanoRepositoryImpl;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class CiudadanoService {
    @Inject
    private CiudadanoRepositoryImpl repo;

    public void guardar(Ciudadano ciudadano) {
        repo.insertar(ciudadano);
    }
    public void mostrar(Integer id) {
        System.out.println(repo.mostrar(id));
    }

}
