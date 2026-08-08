package udemy.app.tareas.services;

import java.util.List;

import udemy.app.tareas.persistence.entities.Tipo;

public interface TipoService {

    public List<Tipo> getTipos();

    public Tipo addTipo(Tipo tipo);

    public Tipo deleteTipo(int id);
}
