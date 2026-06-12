package ec.edu.uce.infrastructure.repository;

import ec.edu.uce.domain.model.Vehiculo;
import ec.edu.uce.domain.repository.VehiculoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class VehiculoRepositoryImpl implements VehiculoRepository{
    @Inject
    private EntityManager em;

    @Override
    public void agregar(Vehiculo vehiculo) {
        this.em.persist(vehiculo);        
    }

    @Override
    public Vehiculo buscar(Integer id) {
        return this.em.find(Vehiculo.class, id);
    }
}
