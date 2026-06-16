package ec.edu.uce.application.service;

import java.time.LocalDateTime;

import ec.edu.uce.domain.model.Ciudadano;
import ec.edu.uce.domain.model.Empleado;
import ec.edu.uce.infrastructure.repository.EmpleadoRepositoryImpl;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
public class EmpleadoService {
    @Inject
    private EmpleadoRepositoryImpl repo;
    @Inject
    private CiudadanoService cs;
    @Transactional
    public void guardar(Empleado empleado) {
        // Ciudadano c1 = new Ciudadano();
        //    c1.setNombre("Edardo");
        //    c1.setApellido("Garcia");
        //    c1.setFechaNacimiento(LocalDateTime.now());
        //    cs.guardar(c1);
        //   c1.setApellido("Galarte");
        //    empleado.setCiudadano(c1);
        repo.insertar(empleado);
    }
    public void buscarIDyMostrar(Integer id) {
        System.out.println(repo.buscar(id));
    }
}
