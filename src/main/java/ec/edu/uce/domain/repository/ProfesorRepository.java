package ec.edu.uce.domain.repository;

import java.util.List;

import ec.edu.uce.domain.model.Profesor;

public interface ProfesorRepository {
    public void crear(Profesor profesor);

    public Profesor seleccionar_Id(Integer id);

    public void actualizar(Profesor profesor);

    public void eliminar(Integer id);

    public List<Profesor> seleccionarTodo();

    public List<Profesor> seleccionar_Nombre(String nombre);

    public List<Profesor> seleccionar_Apellido(String apellido);

    public List<Profesor> seleccionar_Titulo(String titulo);

    public Profesor seleccionar_Cedula(String cedula);

    public Profesor seleccionar_Salario(Double salario);

    public Profesor seleccionar_Correo(String correo);

    public List<Profesor> seleccionar_Departamento(String departamento);

    public List<Profesor> salarioSuperiorPromedio();

    public Profesor buscarSalarioMayor();

    public Profesor buscarSalarioMenor();

    public List<Profesor> listar_Salario();

    public List<Profesor> listarRangoSalario(Double min, Double max);
}
