package ec.edu.uce;

import java.time.LocalDate;

import ec.edu.uce.application.service.MatriculaService;
import ec.edu.uce.application.service.VehiculoService;
import ec.edu.uce.domain.model.Matricula;
import ec.edu.uce.domain.model.Vehiculo;
import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;

@QuarkusMain
public class Main {
    public static void main(String... args) {
        Quarkus.run(App.class, args);
    }

    public static class App implements QuarkusApplication {
        @Inject
        private VehiculoService vs;
        @Inject
        private MatriculaService ms;
        @Override
        public int run(String... args) {
            System.out.println("\n" + "Conectandose a base de datos" + "\n");
            
            Vehiculo v1 = new Vehiculo();
            v1.setModelo("S23");
            v1.setMarca("ZUZU");
            v1.setAnio(2021);
            // vs.agregarVehiculo(v1);
            
            Matricula m1 = new Matricula();
            m1.setCodigo("ZAS1011");
            m1.setFechaEmision(LocalDate.of(2023, 3, 4));
            m1.setVehiculo(v1);
            ms.agregarMatricula(m1);

            return 0;
        }
    }
}