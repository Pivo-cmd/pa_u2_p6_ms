package ec.edu.uce.infrastructure.repository;

import java.util.List;

import ec.edu.uce.domain.model.Estudiante;
import ec.edu.uce.domain.repository.EstudianteRepositrory;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.Query;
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
    
    // 1 Query (JPQL)
    // 1.1Typed Query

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
    //  1.2 Named Query
    @Override
    @SuppressWarnings("unchecked")
    public List<Estudiante> seleccionar_Genero(String genero) {
        Query myQuery = this.entityManager.createNamedQuery("Estudiante.buscarPorGenero");
        myQuery.setParameter("genero", genero);
        return (List<Estudiante>) myQuery.getResultList();
    }

    @Override
    public List<Estudiante> seleccionar_Genero_Typed(String genero) {
        TypedQuery<Estudiante> myQuery = this.entityManager.createNamedQuery("Estudiante.buscarPorGenero", Estudiante.class);
        myQuery.setParameter("genero", genero);
        return myQuery.getResultList();
    }

    @Override
    public List<Estudiante> seleccionar_Rango_Fechas(java.time.LocalDate fechaInicio, java.time.LocalDate fechaFin) {
        TypedQuery<Estudiante> myQuery = this.entityManager.createNamedQuery("Estudiante.buscarPorRangoFechaNacimiento", Estudiante.class);
        myQuery.setParameter("fechaInicio", fechaInicio);
        myQuery.setParameter("fechaFin", fechaFin);
        return myQuery.getResultList();
    }

    @Override
    public Long seleccionar_contar() {
        TypedQuery<Long> myQuery = this.entityManager.createNamedQuery("Estudiante.contar", Long.class);
        return myQuery.getSingleResult();
    }
    //Native Query
    @Override
    @SuppressWarnings("unchecked")
    public List<Estudiante> seleccionarTodo_Native() {
        Query myQuery = this.entityManager.createNativeQuery
        ("SELECT * FROM estudiante", Estudiante.class);
        return myQuery.getResultList();
    }
}
