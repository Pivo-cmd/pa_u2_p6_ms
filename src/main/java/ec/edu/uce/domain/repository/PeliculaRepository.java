package ec.edu.uce.domain.repository;

import ec.edu.uce.domain.model.Pelicula;

public interface PeliculaRepository {
    public void agregar(Pelicula pelicula);
    public Pelicula buscar(Integer id);
}
