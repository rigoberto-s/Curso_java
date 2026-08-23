package practica.udemy.tareasr.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import practica.udemy.tareasr.persistence.entities.Persona;
import practica.udemy.tareasr.persistence.repository.HolaMundoRepository;

@Service
public class HolaMundoServiceImple implements HolaMundoService {

    @Autowired
    private HolaMundoRepository repository;

    public int mayoresEdad() {

        List<Persona> personas = repository.getPersonas();

        int contador = 0;
        for (Persona p : personas) {

            if (p.getEdad() > 18) {
                contador++;
            }
        }
        return contador;
    }

}