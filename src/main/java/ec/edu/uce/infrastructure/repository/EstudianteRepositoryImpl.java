package ec.edu.uce.infrastructure.repository;

import java.util.List;

import ec.edu.uce.domain.model.Estudiante;
import ec.edu.uce.domain.repository.EstudianteRepositrory;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class EstudianteRepositoryImpl implements EstudianteRepositrory {

    // Clase principal para interactuar con la base de datos
    @Inject
    private EntityManager entityManager;

    @Override
    public void crear(Estudiante estudiante) {
        this.entityManager.persist(estudiante);
    }

    @Override
    public Estudiante seleccionar_Id(Integer id) {
        return this.entityManager.find(Estudiante.class, id);
    }

    @Override
    public void actualizar(Estudiante estudiante) {
        this.entityManager.merge(estudiante);
    }

    @Override
    public void eliminar(Integer id) {
        this.entityManager.remove(this.seleccionar_Id(id));
    }

    @Override
    public List<Estudiante> seleccionarTodo() {
        TypedQuery<Estudiante> miQuery = this.entityManager.createQuery("SELECT e FROM Estudiante e", Estudiante.class);
        return miQuery.getResultList();
    }

    @Override
    public List<Estudiante> seleccionar_Nombre(String nombre) {
        TypedQuery<Estudiante> miQuery = this.entityManager
                .createQuery("SELECT e FROM Estudiante e WHERE e.nombre = :nmbr", Estudiante.class);
        miQuery.setParameter("nmbr", nombre);
        return miQuery.getResultList();
    }

    @Override
    public Estudiante seleccionar_Cedula(String cedula) {
        TypedQuery<Estudiante> miQuery = this.entityManager
                .createQuery("SELECT e FROM Estudiante e WHERE e.cedula = :ced", Estudiante.class);
        miQuery.setParameter("ced", cedula);
        // return miQuery.getSingleResult();
        // return miQuery.getResultList().get(0);
        // return miQuery.getResultStream().findFirst().orElse(null);
        return miQuery.getResultList().getFirst();
    }
}
