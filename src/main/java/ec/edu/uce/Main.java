package ec.edu.uce;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import ec.edu.uce.application.service.UsuarioService;
import ec.edu.uce.domain.model.Publicacion;
import ec.edu.uce.domain.model.Usuario;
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
        private UsuarioService us;

        @Override
        public int run(String... args) {
            System.out.println("\n" + "Conectandose a base de datos" + "\n");
            Usuario u1 = new Usuario();
            u1.setNombre("Mario");
            u1.setEmail("mario@test.com");
            
            List<Publicacion> posts = new ArrayList<>();

            Publicacion p1 = new Publicacion();
            p1.setTitulo("Publicacion de mario");
            p1.setFecha(LocalDate.of(2002, 1, 1));
            p1.setAutor(u1);

            Publicacion p2 = new Publicacion();
            p2.setTitulo("Poema de vida");
            p2.setFecha(LocalDate.of(2002, 1, 1));
            p2.setAutor(u1);
            posts.add(p1);
            posts.add(p2);
            
            u1.setPublicaciones(posts);
            us.agregarUsuario(u1);
            us.buscarYMostrarUsuario(7);
            return 0;
        }
    }
}