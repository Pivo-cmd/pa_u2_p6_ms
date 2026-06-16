package ec.edu.uce.infrastructure.repository;

import ec.edu.uce.domain.model.Empleado;
import ec.edu.uce.domain.repository.EmpleadoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class EmpleadoRepositoryImpl implements EmpleadoRepository {
    @Inject
    private EntityManager em;
    @Override
    public void insertar(Empleado empleado) {
        em.persist(empleado);
    }

    @Override
    public Empleado buscar(Integer id) {
        return em.find(Empleado.class, id);
    }

}
