package ec.edu.uce;

import java.time.LocalDateTime;

import ec.edu.uce.application.service.CiudadanoService;
import ec.edu.uce.application.service.EmpleadoService;
import ec.edu.uce.domain.model.Ciudadano;
import ec.edu.uce.domain.model.Empleado;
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
        CiudadanoService cs;
        @Inject
        EmpleadoService es;
        @Override
        public int run(String... args) {
            System.out.println("\n" + "Conectandose a base de datos" + "\n");
            Ciudadano c1 = new Ciudadano();
            c1.setNombre("Lucas");
            c1.setApellido("Pineda TR");
            c1.setFechaNacimiento(LocalDateTime.now());
            // cs.guardar(c1);
            // System.out.println(c1.getId());
            
            Empleado e1 = new Empleado();
            e1.setSalario(null);
            e1.setFechaIngreso(LocalDateTime.now());
            e1.setCiudadano(c1);
            es.guardar(e1);
            return 0;
        }
    }
}