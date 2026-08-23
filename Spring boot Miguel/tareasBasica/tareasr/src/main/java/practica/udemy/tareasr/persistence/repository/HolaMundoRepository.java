package practica.udemy.tareasr.persistence.repository;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.springframework.stereotype.Repository;

import practica.udemy.tareasr.persistence.entities.Persona;

@Repository
public class HolaMundoRepository {

    List<Persona> personas = new ArrayList<>(Arrays.asList(
        new Persona("manuel",30),
        new Persona("laura",15)
    ));

    public List<Persona> getPersonas(){
        return personas;
    }

}
