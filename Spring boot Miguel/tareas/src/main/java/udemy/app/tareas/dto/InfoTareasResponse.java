package udemy.app.tareas.dto;

import java.time.LocalDate;

public class InfoTareasResponse {

    private String titulo;
    private String resumen;
    private Boolean realizada;
    private LocalDate fecha;
    // Nombre del tipo de la tareas
    private String nombre;
    //username del usuario de la tarea
    private String username;

    
    public InfoTareasResponse(String titulo, String resumen, Boolean realizada, LocalDate fecha, String nombre, String username) {
        this.titulo = titulo;
        this.resumen = resumen;
        this.realizada = realizada;
        this.fecha = fecha;
        this.nombre = nombre;
        this.username = username;
    }

    //Getter and setter
    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getResumen() {
        return resumen;
    }

    public void setResumen(String resumen) {
        this.resumen = resumen;
    }

    public Boolean isRealizada() {
        return realizada;
    }

    public void setRealizada(Boolean realizada) {
        this.realizada = realizada;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

}
