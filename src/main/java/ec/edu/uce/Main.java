package ec.edu.uce;

import ec.edu.uce.application.service.ProfesorService;
import ec.edu.uce.domain.model.Profesor;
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
        private ProfesorService service;
        @Override
        public int run(String... args) {
            System.out.println("\n" + "Conectandose a base de datos" + "\n");
            Profesor p1 = new Profesor();
            
            p1.setCedula("145678912");
            p1.setNombre("Martha");
            p1.setApellido("Rodriguez");
            p1.setGenero("Femenino");
            p1.setSalario(1255.00);
            p1.setTitulo("Licenciatura");
            p1.setDepartamento("Letras");
            p1.setCorreo("RodriguezMartha@temp.org");
            this.service.guardar(p1);
  
            this.service.buscarTodos();
            this.service.consultarPorNombre("michael");
            //No es apellido, esto para una prueba de resistencia a fallo de busqueda
            this.service.consultarPorApellido("eva");
            this.service.consultarPorCedula("17410901");
            this.service.consultarPorSalario(1200.0);
            this.service.consultarPorTitulo("INGENIERO");
            this.service.consultarPorDepartamento("sisTEMAs");
            this.service.consultarPorCorreo("GonzalesEdu@temp.org");

            return 0;
        }
    }
}