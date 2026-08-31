package practica.udemy.tareasr.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import practica.udemy.tareasr.persistence.entities.Persona;
import practica.udemy.tareasr.service.PersonaService;

@RestController
@RequestMapping("/personas")
public class PersonaRestController {

    @Autowired
    private PersonaService personaService;

    @PostMapping
    public ResponseEntity<Persona> addPersona(@RequestBody Persona persona){
        
        Persona p = personaService.crearPersona(persona);
        return ResponseEntity.ok(p);
    }



}
