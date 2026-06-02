package ec.edu.uce;


import ec.edu.uce.application.service.EstudianteService;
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

         // private Estudiante e1;
        @Override
        public int run(String... args) {
            System.out.println("\n" + "Conectandose a base de datos" + "\n");
            /*
              e1 = new Estudiante();
              e1.setGenero("Mujer");
              e1.setNombre("Lupe");
              e1.setApellido("Baltazar");
              e1.setFechaNacimiento(LocalDate.of(2005, 1, 1));
              e1.setCedula("17283778");
              this.service.guardar(e1);
            */
            System.out.println("\n" + "Caso ideal nombre y apellido" + "\n");
            this.service.consultarDinamico_Criteria("Lupe", "Baltazar");
            System.out.println("\n" + "Caso Apellido Null" + "\n");
            this.service.consultarDinamico_Criteria("Eva", null);
            System.out.println("\n" + "Caso Nombre Null" + "\n");
            this.service.consultarDinamico_Criteria(null, "Flores");
            System.out.println("\n" + "Caso Nombre y Apellido Null" + "\n");
            this.service.consultarDinamico_Criteria(null, null);
            return 0;
        }
    }
}