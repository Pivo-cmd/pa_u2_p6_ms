package ec.edu.uce.infrastructure.repository;

import java.util.ArrayList;
import java.util.List;

import ec.edu.uce.domain.model.Estudiante;
import ec.edu.uce.domain.repository.EstudianteRepositrory;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.Query;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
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

    //3 Criteria API Query
    @Override
    public List<Estudiante> seleccionarTodo_Criteria() {
        //1. Se crea una instancia de la clase que será la encargada de construir la consulta
        CriteriaBuilder cb = this.entityManager.getCriteriaBuilder();
        //2. Definir el tipo objeto que retorna la consulta
        CriteriaQuery<Estudiante> myQuery = cb.createQuery(Estudiante.class);
        //3. Se define las entidades del FROM
        Root<Estudiante> root = myQuery.from(Estudiante.class);
        //Definir el tipo de SQL a trabajar (SELECT, UPDATE, DELETE)
        myQuery.select(root);
        //----------Terminado la construccion de la consulta
        //4. Transformar la consulta a un TypedQuery para su ejecución
        TypedQuery<Estudiante> query = this.entityManager.createQuery(myQuery);
        return query.getResultList();
    }

    @Override
    public List<Estudiante> seleccionar_Nombre_Criteria(String nombre) {
        CriteriaBuilder cb = this.entityManager.getCriteriaBuilder();
        CriteriaQuery<Estudiante> myQuery = cb.createQuery(Estudiante.class);
        Root<Estudiante> root = myQuery.from(Estudiante.class);
        //Predicate: Es la clase que representa las condiciones del WHERE
        //El metodo equal recibe 2 argumentos
        //1 el atributo a comparar
        //2 el valor a comparar
        Predicate pred1 = cb.equal(root.get("nombre"), nombre);
        //myQuery selecciona el root y se le asigna la condición del WHERE
        myQuery.select(root).where(pred1);
        TypedQuery<Estudiante> query = this.entityManager.createQuery(myQuery);
        return query.getResultList();
    }

    @Override
    public List<Estudiante> seleccionar_dinamico_Criteria(String nombre, String apellido) {
        // Se construye el select de distintas opciones
        // Recibe nombre y apellido siempre y cuando los valores no sean nulos 
        // Si ambos son nulos, se selecciona todo
        CriteriaBuilder cb = this.entityManager.getCriteriaBuilder();
        CriteriaQuery<Estudiante> myQuery = cb.createQuery(Estudiante.class);
        Root<Estudiante> root = myQuery.from(Estudiante.class);

        List<Predicate> cond = new ArrayList<>();
        if (nombre != null) {
            Predicate pred1 = cb.equal(root.get("nombre"), nombre);
            cond.add(pred1);
        } 
        if (apellido != null) {
            Predicate pred2 = cb.equal(root.get("apellido"), apellido);
            cond.add(pred2);
        }

        myQuery.select(root).where(cond);
        TypedQuery<Estudiante> query = this.entityManager.createQuery(myQuery);
        return query.getResultList();
    }
}
