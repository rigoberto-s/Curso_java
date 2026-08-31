package practica.udemy.tareasr.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import practica.udemy.tareasr.persistence.entities.Persona;
import practica.udemy.tareasr.persistence.repository.PersonaRepository;

@Service
public class PersonaServiceImple implements PersonaService{

    @Autowired
    private PersonaRepository personaRepository;


    @Override
    public Persona crearPersona(Persona persona) {
        
        return personaRepository.save(persona);
        
    }

}
