package ec.edu.uce.application.service;

import ec.edu.uce.domain.model.Profesor;
import ec.edu.uce.infrastructure.repository.ProfesorRepositoryImpl;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class ProfesorService {
    @Inject
    private ProfesorRepositoryImpl profesorRepositoryImpl;

    public void guardar(Profesor profesor) {
        this.profesorRepositoryImpl.crear(profesor);
    }

    public void eliminar(Integer id) {
        this.profesorRepositoryImpl.eliminar(id);
    }

    public void actualizar(Profesor profesor) {
        this.profesorRepositoryImpl.actualizar(profesor);
    }

    public Profesor seleccionar_Id(Integer id) {
        return this.profesorRepositoryImpl.seleccionar_Id(id);
    }

    public void buscarTodos() {
        this.profesorRepositoryImpl.seleccionarTodo().forEach(System.out::println);
    }

    public void consultarPorNombre(String nombre) {
        this.profesorRepositoryImpl.seleccionar_Nombre(nombre).forEach(System.out::println);
    }

    public void consultarPorApellido(String apellido) {
        this.profesorRepositoryImpl.seleccionar_Apellido(apellido).forEach(System.out::println);
    }

    public void consultarPorTitulo(String titulo) {
        this.profesorRepositoryImpl.seleccionar_Titulo(titulo).forEach(System.out::println);
    }

    public void consultarPorCedula(String cedula) {
        System.out.println(this.profesorRepositoryImpl.seleccionar_Cedula(cedula));
    }

    public void consultarPorSalario(Double salario) {
        System.out.println(this.profesorRepositoryImpl.seleccionar_Salario(salario));
    }

    public void consultarPorCorreo(String correo) {
        System.out.println(this.profesorRepositoryImpl.seleccionar_Correo(correo));
    }

    public void consultarPorDepartamento(String departamento) {
        System.out.println(this.profesorRepositoryImpl.seleccionar_Departamento(departamento));
    }

    public void consultarSalariosSuperioresPromedio() {
        this.profesorRepositoryImpl.salarioSuperiorPromedio().forEach(System.out::println);
    }

    public void consultarMayorSalario() {
        System.out.println(this.profesorRepositoryImpl.buscarSalarioMayor());
    }

    public void consultarMenorSalario() {
        System.out.println(this.profesorRepositoryImpl.buscarSalarioMenor());
    }
    
    public void listarSalarios() {
        this.profesorRepositoryImpl.listar_Salario().forEach(System.out::println);
    }

    public void consultarSalariosRango(Double min, Double max) {
        this.profesorRepositoryImpl.listarRangoSalario(min, max).forEach(System.out::println);
    }

    //Typed Query -> Native Query
    public void consultarNombreNative(String nombre) {
        this.profesorRepositoryImpl.seleccionar_Nombre_Native(nombre).forEach(System.out::println);
    }

    public void consultarApellidoNative(String apellido) {
        this.profesorRepositoryImpl.seleccionar_Apellido_Native(apellido).forEach(System.out::println);
    }

    public void consultarDepartamentoNative(String departamento) {
        this.profesorRepositoryImpl.seleccionar_Departamento_Native(departamento).forEach(System.out::println);
    }

    public void consultarCedulaNative(String cedula) {
        System.out.println(this.profesorRepositoryImpl.seleccionar_Cedula_Native(cedula));
    }

    public void consultarSalarioNative(Double salario) {
        System.out.println(this.profesorRepositoryImpl.seleccionar_Salario_Native(salario));
    }

    //Named Query -> Native Query
    public void consultarSalariosSuperioresPromedioNative() {
        this.profesorRepositoryImpl.salarioSuperiorPromedio_Native().forEach(System.out::println);
    }

    public void consultarMayorSalarioNative() {
        System.out.println(this.profesorRepositoryImpl.buscarSalarioMayor_Native());
    }

    public void consultarMenorSalarioNative() {
        System.out.println(this.profesorRepositoryImpl.buscarSalarioMenor_Native());
    }

    public void listarSalariosNative() {
        this.profesorRepositoryImpl.listar_Salario_Native().forEach(System.out::println);
    }

    public void consultarSalariosRangoNative(Double min, Double max) {
        this.profesorRepositoryImpl.listarRangoSalario_Native(min, max).forEach(System.out::println);
    }

    public void consultaDinamica(String departamento, String genero, Double salarioMinimo ){
        for (Profesor x: this.profesorRepositoryImpl.buscadorDinamico(departamento, genero, salarioMinimo)){
            System.out.println(x);
        }
    }

    public void consultarNombreCoincidencia(String patron){
        for(Profesor x: this.profesorRepositoryImpl.buscarCoincidencia_Criteria(patron)){
            System.out.println(x);
        }
    }

    public void consultarSalarioMayorA (Double limiteMin){
        for(Profesor x: this.profesorRepositoryImpl.salarioMayorVal_Criteria(limiteMin)){
            System.out.println(x);
        }
    }
}
