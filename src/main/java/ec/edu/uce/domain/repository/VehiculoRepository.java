package ec.edu.uce.domain.repository;

import ec.edu.uce.domain.model.Vehiculo;

public interface VehiculoRepository {
    public void agregar(Vehiculo vehiculo);
    public Vehiculo buscar(Integer id);
}
