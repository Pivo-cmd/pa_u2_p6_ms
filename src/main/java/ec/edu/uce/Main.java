package ec.edu.uce;

import java.util.ArrayList;
import java.util.List;

import ec.edu.uce.application.service.ActorService;
import ec.edu.uce.application.service.PeliculaService;
import ec.edu.uce.domain.model.Actor;
import ec.edu.uce.domain.model.Pelicula;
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
        private ActorService as;
        @Inject
        private PeliculaService ps;

        @Override
        public int run(String... args) {
            System.out.println("\n" + "Conectandose a base de datos" + "\n");
            Pelicula p3 = new Pelicula();
            p3.setTitulo("Atraco");
            p3.setGenero("Accion");

            Actor a2 = new Actor();
            a2.setNombre("Lucas");
            a2.setAniosExperiencia(7);

            Actor a3 = new Actor();
            a3.setNombre("Nicolas");
            a3.setAniosExperiencia(8);
            
            List<Actor> casting = List.of(a2,a3);
            p3.setActores(casting);
            ps.agregar(p3);

            for (Actor a: ps.buscarPorId(12).getActores()){
                System.out.println("Actores participantes de la pelicula");
                System.out.println(a);
            }

            for (Pelicula p: as.buscarPorId(2).getPeliculas()){
                System.out.println("Peliculas protagonizadas por el actor");
                System.out.println(p);
            }
            return 0;
        }
    }
}