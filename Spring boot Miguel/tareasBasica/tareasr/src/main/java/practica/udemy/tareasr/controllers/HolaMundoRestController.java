package practica.udemy.tareasr.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import practica.udemy.tareasr.config.ClasePrueba;
import practica.udemy.tareasr.config.HolaMundoComponent;
import practica.udemy.tareasr.config.PropsComponent;
import practica.udemy.tareasr.persistence.entities.Persona;
import practica.udemy.tareasr.service.HolaMundoService;

//Cual es la diferencia entre controller y restcontroller
@RestController
@RequestMapping("/api")
public class HolaMundoRestController {

    @Autowired
    private HolaMundoService service;


    @Autowired
    private HolaMundoComponent componente;

    @Autowired
    private PropsComponent props;

    @Autowired
    private ClasePrueba prueba;

    // Buenas practicas escribir los enpoints en
    @GetMapping("/hola")
    public String saludo() {
        System.out.println("Ejecutando en esta consola");
        return "Hola mundo vienvenido a sprin";
    }

    @GetMapping("/mayoresEdad")
    public int mayoresEdad() {

        return service.mayoresEdad();

    }

    // diferentes tipos de ásar parametros
    @GetMapping("/parametros")
    public String parametros1(@RequestParam String parametro) {
        return "Recibiendo query param con valor " + parametro;
    }

    // cual es la diferencia entre cada uno y para que sirve cada una, y hay mas
    @GetMapping("/parametros/{parametro2}")
    public String parametro2(@PathVariable String parametro2) {
        return "Recibiendo el valor " + parametro2;
    }

    // Tiene que ser de a ley post?
    @PostMapping("/parametros")
    public String parametros3(@RequestBody Persona persona) {
        return "Recibiendo en el body " + persona.getNombre();
    }

    @GetMapping("/valor")
    public ResponseEntity<Double> regresarValor() {
        Double valor = 12.6;
        // return ResponseEntity.ok(valor);
        return ResponseEntity.ok(valor);
    }


    @GetMapping("/componentes")
    public ResponseEntity<Integer> componen(){
        Integer in = componente.getNumero();
        return ResponseEntity.ok(in);
    }

    @GetMapping("/props")
    public ResponseEntity<String> getProps(){

        String valor1 = props.getValor1();
        String valor2 = props.getValor2();
        String v = "Ela valor 1 es " + valor1 + " El valor 2 es " + valor2;
        return ResponseEntity.ok(v);
    }

    @GetMapping("/beans")
    public ResponseEntity<String> bean(){

        String s = prueba.getNombre();
        return ResponseEntity.ok(s);
    }



}
