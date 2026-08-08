package udemy.app.tareas.persistence.repositories;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import udemy.app.tareas.dto.InfoTareasResponse;
import udemy.app.tareas.persistence.entities.Tarea;

@Repository
public interface TareaRepository extends JpaRepository<Tarea, Integer>{

    public List<Tarea> findAllByUsuario_id(int id);
    public List<Tarea> findAllByTipo_id(int id);

    public List<Tarea>findAllByFechaAndUsuario_id(LocalDate fecha, int id);

    public List<Tarea> findByRealizadaAndUsuario_id(boolean realizada, int id);

    @Query(value="SELECT t.titulo, t.resumen, t.realizada, t.fecha, tip.nombre, u.username FROM tarea t LEFT JOIN usuario u ON t.usuario_id = u.id LEFT JOIN tipo tip ON t.tipo_id = tip.id ", nativeQuery=true)
    public List<InfoTareasResponse>getInfoTareas();

}
