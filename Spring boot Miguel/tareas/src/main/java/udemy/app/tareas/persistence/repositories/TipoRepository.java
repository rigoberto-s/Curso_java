package udemy.app.tareas.persistence.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import udemy.app.tareas.persistence.entities.Tipo;

@Repository
public interface TipoRepository extends JpaRepository<Tipo, Integer>{

    public Tipo findByNombre(String nombre);
}
