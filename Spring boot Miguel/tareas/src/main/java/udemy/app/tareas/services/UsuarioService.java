package udemy.app.tareas.services;

import java.util.List;

import udemy.app.tareas.persistence.entities.Usuario;

public interface UsuarioService {

    public List<Usuario>getUsuario();

    public Usuario getUsuario(String username);

    public Usuario updateUsuario(Usuario usuario);

    public Usuario deleteUsuario(String username);

}
