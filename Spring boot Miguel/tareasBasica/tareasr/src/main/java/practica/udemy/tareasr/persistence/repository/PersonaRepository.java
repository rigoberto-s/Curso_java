package practica.udemy.tareasr.persistence.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import practica.udemy.tareasr.persistence.entities.Persona;

public interface PersonaRepository extends JpaRepository<Persona, String>{

}
