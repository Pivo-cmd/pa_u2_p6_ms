package ec.edu.uce.application.service;

import ec.edu.uce.domain.model.Vehiculo;
import ec.edu.uce.domain.repository.VehiculoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
@ApplicationScoped
public class VehiculoService {
    @Inject
    private VehiculoRepository vehiculoRepository;
    public void agregarVehiculo(Vehiculo vehiculo) {
        this.vehiculoRepository.agregar(vehiculo);
    }
    public void buscarVehiculo(Integer id) {
        System.out.println("Buscando vehiculo con id: " + id);
        System.out.println(this.vehiculoRepository.buscar(id));
    }
}
