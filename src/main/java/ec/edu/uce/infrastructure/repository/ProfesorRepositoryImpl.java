package ec.edu.uce.infrastructure.repository;

import java.util.List;

import ec.edu.uce.domain.model.Profesor;
import ec.edu.uce.domain.repository.ProfesorRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class ProfesorRepositoryImpl implements ProfesorRepository {
    @Inject
    private EntityManager entityManager;

    @Override
    public void crear(Profesor profesor) {
        this.entityManager.persist(profesor);
    }

    @Override
    public Profesor seleccionar_Id(Integer id) {
        return this.entityManager.find(Profesor.class, id);
    }

    @Override
    public void actualizar(Profesor profesor) {
        this.entityManager.merge(profesor);
    }

    @Override
    public void eliminar(Integer id) {
        Profesor profesor = this.seleccionar_Id(id);
        if (profesor != null) {
            this.entityManager.remove(profesor);
        }
    }

    @Override
    public List<Profesor> seleccionarTodo() {
        TypedQuery<Profesor> miQuery = this.entityManager.createQuery("SELECT p FROM Profesor p", Profesor.class);
        return miQuery.getResultList();
    }

    @Override
    public List<Profesor> seleccionar_Nombre(String nombre) {
        String query = "SELECT p FROM Profesor p " +
                "WHERE LOWER(TRIM(p.nombre)) LIKE LOWER(TRIM(:nombre)) " +
                "ORDER BY p.nombre ASC";
        TypedQuery<Profesor> miQuery = this.entityManager.createQuery(query, Profesor.class);

        miQuery.setParameter("nombre", nombre);
        return miQuery.getResultList();
    }

    @Override
    public List<Profesor> seleccionar_Apellido(String apellido) {
        String query = "SELECT p FROM Profesor p " +
                "WHERE LOWER(TRIM(p.apellido)) LIKE LOWER(TRIM(:apellido)) " +
                "ORDER BY p.apellido ASC";
        TypedQuery<Profesor> miQuery = this.entityManager.createQuery(query, Profesor.class);

        miQuery.setParameter("apellido", apellido);
        return miQuery.getResultList();
    }

    @Override
    public List<Profesor> seleccionar_Titulo(String titulo) {
        String query = "SELECT p FROM Profesor p " +
                "WHERE LOWER(TRIM(p.titulo)) LIKE LOWER(TRIM(:titulo)) " +
                "ORDER BY p.titulo ASC";
        TypedQuery<Profesor> miQuery = this.entityManager.createQuery(query, Profesor.class);

        miQuery.setParameter("titulo", titulo);
        return miQuery.getResultList();
    }

    @Override
    public Profesor seleccionar_Cedula(String cedula) {
        String query = "SELECT p FROM Profesor p " +
                "WHERE TRIM(p.cedula) LIKE TRIM(:cedula)";
        TypedQuery<Profesor> miQuery = this.entityManager.createQuery(query, Profesor.class);

        miQuery.setParameter("cedula", cedula);

        return miQuery.getSingleResult();
    }

    @Override
    public Profesor seleccionar_Salario(Double salario) {
        String query = "SELECT p FROM Profesor p " +
                "WHERE p.salario >= :salario " +
                "ORDER BY p.salario ASC";
        TypedQuery<Profesor> miQuery = this.entityManager.createQuery(query, Profesor.class);

        miQuery.setParameter("salario", salario);

        return miQuery.getResultList().isEmpty()
                ? null
                : miQuery.getResultList().get(0);
    }

    @Override
    public Profesor seleccionar_Correo(String correo) {
        String query = "SELECT p FROM Profesor p " +
                "WHERE LOWER(TRIM(p.correo)) LIKE LOWER(TRIM(:correo))";
        TypedQuery<Profesor> miQuery = this.entityManager.createQuery(query, Profesor.class);

        miQuery.setParameter("correo", correo);

        return miQuery.getSingleResult();
    }

    @Override
    public List<Profesor> seleccionar_Departamento(String departamento) {
        String query = "SELECT p FROM Profesor p " +
                "WHERE LOWER(TRIM(p.departamento)) LIKE LOWER(TRIM(:departamento)) " +
                "ORDER BY p.departamento ASC";
        TypedQuery<Profesor> miQuery = this.entityManager.createQuery(query, Profesor.class);
        miQuery.setParameter("departamento", departamento);

        return miQuery.getResultList();
    }

    @Override
    public List<Profesor> salarioSuperiorPromedio() {
        TypedQuery<Profesor> miQuery = this.entityManager.createNamedQuery("Profesor.salarioSuperiorPromedio", Profesor.class);
        return miQuery.getResultList();
    }

    @Override
    public Profesor buscarSalarioMayor() {
        TypedQuery<Profesor> miQuery = this.entityManager.createNamedQuery("Profesor.buscarSalarioMayor", Profesor.class);
        return miQuery.getSingleResult();
    }

    @Override
    public Profesor buscarSalarioMenor() {
        TypedQuery<Profesor> miQuery = this.entityManager.createNamedQuery("Profesor.buscarSalarioMenor", Profesor.class);
        return miQuery.getSingleResult();
    }

    @Override
    @SuppressWarnings("unchecked")
    public List<Profesor> listar_Salario() {
        Query miQuery = this.entityManager.createNamedQuery("Profesor.listarOrdenSalario");
        return (List<Profesor>) miQuery.getResultList();
    }

    @Override
    @SuppressWarnings("unchecked")
    public List<Profesor> listarRangoSalario(Double min, Double max) {
        Query miQuery = this.entityManager.createNamedQuery("Profesor.listarRangoSalario");
        miQuery.setParameter("min", min);
        miQuery.setParameter("max", max);
        return (List<Profesor>)miQuery.getResultList();
    }
}
