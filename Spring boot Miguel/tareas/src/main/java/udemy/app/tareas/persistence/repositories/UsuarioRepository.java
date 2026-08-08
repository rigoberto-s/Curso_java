package udemy.app.tareas.persistence.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import udemy.app.tareas.persistence.entities.Usuario;



@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Integer>{

    public Usuario findByUsername(String username);
}
