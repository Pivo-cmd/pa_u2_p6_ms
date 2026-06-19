package ec.edu.uce.domain.repository;

import ec.edu.uce.domain.model.Usuario;

public interface UsuarioRepository {
    public void agregarUsuario(Usuario usuario);
    public Usuario buscarUsuario(Integer id);
}
