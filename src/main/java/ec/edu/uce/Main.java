package ec.edu.uce;

import java.time.LocalDate;

import ec.edu.uce.application.service.EstudianteService;
import ec.edu.uce.domain.model.Estudiante;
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
        private EstudianteService service;
        private Estudiante e1;
        @Override
        public int run(String... args) {
            System.out.println("\n"+"Conectandose a base de datos"+"\n");
             
            e1 = new Estudiante();
            e1.setGenero("Hombre");
            e1.setNombre("Miguel");
            e1.setApellido("Soria");
            e1.setFechaNacimiento(LocalDate.of(2000, 1, 1));
            this.service.guardar(e1);
            
            e1.setNombre("Lucas");
            e1.setApellido("Gonzalez");
            this.service.actualizar(e1);
 
            Estudiante e2 = new Estudiante();
            e2.setGenero("Mujer");
            e2.setNombre("Maria");
            e2.setApellido("Perez");
            e2.setFechaNacimiento(LocalDate.of(2000, 1, 1));
            this.service.guardar(e2);
            this.service.eliminar(e2.getId());
            

            System.out.println("--------Estudiante seleccionado: "+
            this.service.seleccionar_Id(e1.getId()).getNombre());
           
            return 0;
        }
    }
}