package ec.edu.uce.domain.repository;

import ec.edu.uce.domain.model.Matricula;

public interface MatriculaRepository {
    public void agregar(Matricula matricula);
    public Matricula buscar(Integer id);
}
