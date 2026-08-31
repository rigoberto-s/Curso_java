package practica.udemy.tareasr.persistence.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

//Esta clase realmente es la mismas que la de Persona solo que no queria borrar lo que tengo para que me resuelvas mis dudas
// Porque me enseñaste ami a usar entity y table, pero en el video solo usa @Entity(name="persona")
@Entity
@Table(name = "personas")
public class Personas {

    @Id
    private String nombre;
    private int edad;


    public Personas(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
    }
    public Personas() {
    }
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public int getEdad() {
        return edad;
    }
    public void setEdad(int edad) {
        this.edad = edad;
    }
}
