package ec.edu.uce.infrastructure.repository;

import ec.edu.uce.domain.model.CuentaBancaria;
import ec.edu.uce.domain.repository.CuentaBancariaRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;
@ApplicationScoped
@Transactional
public class CuentabancariRepositoryImpl implements CuentaBancariaRepository{

    @Inject
    private EntityManager em;
    @Override
    public CuentaBancaria buscar(Integer id) {
        return this.em.find(CuentaBancaria.class, id);
    }

    @Override
    public void crearCuenta(CuentaBancaria cuentaBancaria) {
        this.em.persist(cuentaBancaria);
    }

    @Override
    public void actualizar(CuentaBancaria cuentaBancaria) {
        this.em.merge(cuentaBancaria);        
    }

    @Override
    public CuentaBancaria buscarPorNumeroCuenta(String numCuenta) {
        return this.em.createQuery("SELECT c FROM CuentaBancaria c WHERE c.numeroCuenta = :numCuenta", CuentaBancaria.class).setParameter("numCuenta", numCuenta).getSingleResult();
    }
}
