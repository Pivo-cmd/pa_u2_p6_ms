package ec.edu.uce;

import java.time.LocalDateTime;

import ec.edu.uce.application.service.CiudadanoService;
import ec.edu.uce.domain.model.Ciudadano;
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
        @Override
        public int run(String... args) {
            System.out.println("\n" + "Conectandose a base de datos" + "\n");
            Ciudadano c1 = new Ciudadano();
            c1.setNombre("Marco");
            c1.setApellido("Garcia");
            c1.setFechaNacimiento(LocalDateTime.now());
            cs.guardar(c1);
            cs.mostrar(2);
            return 0;
        }
    }
}