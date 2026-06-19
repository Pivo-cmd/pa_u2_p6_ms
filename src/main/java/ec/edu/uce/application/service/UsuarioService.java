package ec.edu.uce.application.service;

import ec.edu.uce.domain.model.Usuario;
import ec.edu.uce.domain.repository.UsuarioRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class UsuarioService {
    @Inject
    private UsuarioRepository ur;

    public void agregarUsuario(Usuario user) {
        this.ur.agregarUsuario(user);
    }

    public void buscarYMostrarUsuario(Integer id) {
        Usuario user = this.ur.buscarUsuario(id);
        if (user != null) {
            System.out.println(user);
        } else {
            System.out.println("Usuario no encontrado");
        }
    }
}
