package udemy.app.tareas.services;

import java.time.LocalDate;
import java.util.List;

import udemy.app.tareas.dto.InfoTareasResponse;
import udemy.app.tareas.persistence.entities.Tarea;

public interface TareaService {

    public List<Tarea> deleteTareaByUsuarioID(int id);

    public List<Tarea> deleteTareaByTipoId(int id);

    public List<Tarea> getTareas(String username);

    public Tarea addTarea(String username, String tipo, Tarea tarea);

    public Tarea updateTarea(Tarea tarea);

    public Tarea deleteTarea(int id);

    public List<Tarea> geTareas(String username, LocalDate fecha);

    public List<Tarea> geTareas(String username, boolean realizada);

    public List<InfoTareasResponse> getInfoTareas();


}
