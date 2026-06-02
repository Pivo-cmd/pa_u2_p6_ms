package ec.edu.uce.application.service;

import ec.edu.uce.domain.model.Estudiante;
import ec.edu.uce.domain.repository.EstudianteRepositrory;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class EstudianteService {
    @Inject
    private EstudianteRepositrory estudianteRepositoryImpl;

    public void guardar(Estudiante estudiante) {
        this.estudianteRepositoryImpl.crear(estudiante);
    }

    public void eliminar(Integer id) {
        this.estudianteRepositoryImpl.eliminar(id);
    }

    public void actualizar(Estudiante estudiante) {
        this.estudianteRepositoryImpl.actualizar(estudiante);
    }

    public Estudiante seleccionar_Id(Integer id) {
        return this.estudianteRepositoryImpl.seleccionar_Id(id);
    }

    public void buscarTodos() {
        for (Estudiante e : this.estudianteRepositoryImpl.seleccionarTodo()) {
            System.out.println(e);
        }
    }

    public void consultarPorNombre(String nombre) {
        for (Estudiante e : this.estudianteRepositoryImpl.seleccionar_Nombre(nombre)) {
            System.out.println(e);
        }
    }

    public void consultarPorCedula(String cedula) {
        System.out.println(this.estudianteRepositoryImpl.seleccionar_Cedula(cedula));
    }

    public void consultarPorGenero(String genero) {
        for (Estudiante e : this.estudianteRepositoryImpl.seleccionar_Genero(genero)) {
            System.out.println(e);
        }
    }

    public void consultarPorGenero_Typed(String genero) {
        for (Estudiante e : this.estudianteRepositoryImpl.seleccionar_Genero_Typed(genero)) {
            System.out.println(e);
        }
    }

    public void consultarPorRangoFechas(java.time.LocalDate fechaInicio, java.time.LocalDate fechaFin) {
        for (Estudiante e : this.estudianteRepositoryImpl.seleccionar_Rango_Fechas(fechaInicio, fechaFin)) {
            System.out.println(e);
        }
    }

    public void contar() {
        System.out.println("Total de estudiantes: " + this.estudianteRepositoryImpl.seleccionar_contar());
    }

    public void consultarTodo_Native() {
        for (Estudiante e : this.estudianteRepositoryImpl.seleccionarTodo_Native()) {
            System.out.println(e);
        }
    }

    public void consultarTodo_criteriaApi() {
        for (Estudiante e : this.estudianteRepositoryImpl.seleccionarTodo_Criteria()) {
            System.out.println(e);
        }
    }

    public void consultarPorNombre_Criteria(String nombre) {
        for (Estudiante e : this.estudianteRepositoryImpl.seleccionar_Nombre_Criteria(nombre)) {
            System.out.println(e);
        }
    }

    public void consultarDinamico_Criteria(String nombre, String apellido) {
        for (Estudiante e : this.estudianteRepositoryImpl.seleccionar_dinamico_Criteria(nombre, apellido)) {
            System.out.println(e);
        }
    }

}
