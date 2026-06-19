package ec.edu.uce;

import java.util.ArrayList;
import java.util.List;

import ec.edu.uce.application.service.ActorService;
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

        @Override
        public int run(String... args) {
            System.out.println("\n" + "Conectandose a base de datos" + "\n");
            Actor a1 = new Actor();
            a1.setNombre("Richard");
            a1.setAniosExperiencia(5);
            
            List<Pelicula> peliculas = new ArrayList<>();
            Pelicula p1 = new Pelicula();
            p1.setTitulo("Sin miedo");
            p1.setGenero("Terror");
            peliculas.add(p1);
            
            Pelicula p2 = new Pelicula();
            p2.setTitulo("El gran escape");
            p2.setGenero("Accion");
            peliculas.add(p2);

            a1.setPeliculas(peliculas);
            as.agregarActor(a1);
            as.buscarYMostrarActor(a1.getId());
            return 0;
        }
    }
}