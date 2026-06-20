package ec.edu.uce;

import java.util.List;

import ec.edu.uce.application.service.AlumnoService;
import ec.edu.uce.application.service.MateriaService;
import ec.edu.uce.domain.model.Alumno;
import ec.edu.uce.domain.model.Materia;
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
        private  AlumnoService alumSer;
        @Inject
        private  MateriaService matSer;
        @Override
        public int run(String... args) {
            System.out.println("\n" + "Conectandose a base de datos" + "\n");
            //Alumno que tomo dos materias
            /* 
            Alumno a1 = new Alumno();
            a1.setNombre("Miguel");

            Materia m1 = new Materia();
            m1.setNombre("Matematica");
            m1.setNumCreditos(3);
            Materia m2 = new Materia();
            m2.setNombre("Fisica");
            m2.setNumCreditos(3);
            
            List<Materia> materias = List.of(m1,m2);
            a1.setMaterias(materias);

            alumSer.guardar(a1);
            */
            /*  
            Materia m3 = new Materia();
            m3.setNombre("Ortografia");
            m3.setNumCreditos(2);
            
            Alumno a2 = new Alumno();
            a2.setNombre("Marco");
            a2.setMaterias(List.of(m3));
            
            Alumno a3 = new Alumno();
            a3.setNombre("Dario");
            a3.setMaterias(List.of(m3));

            List<Alumno> alumnos = List.of(a2,a3);
            m3.setAlumnos(alumnos);
            matSer.guardar(m3);
            */

            for (Alumno x: matSer.buscar(4).getAlumnos()) {
                System.out.println(x);
            }
            for (Materia x: alumSer.buscar(2).getMaterias()) {
                System.out.println(x);
            }
            return 0;
        }
    }
}