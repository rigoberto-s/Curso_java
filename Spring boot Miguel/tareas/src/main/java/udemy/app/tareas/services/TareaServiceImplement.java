package udemy.app.tareas.services;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import udemy.app.tareas.dto.InfoTareasResponse;
import udemy.app.tareas.persistence.entities.Tarea;
import udemy.app.tareas.persistence.entities.Tipo;
import udemy.app.tareas.persistence.entities.Usuario;
import udemy.app.tareas.persistence.repositories.TareaRepository;
import udemy.app.tareas.persistence.repositories.TipoRepository;
import udemy.app.tareas.persistence.repositories.UsuarioRepository;

@Service
public class TareaServiceImplement implements TareaService{

    @Autowired
    private TareaRepository tareaRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private TipoRepository tipoRepository;

    @Override
    public List<Tarea> deleteTareaByUsuarioID(int id) {
        List<Tarea>tareas = tareaRepository.findAllByUsuario_id(id);

        for(Tarea t:tareas){
            tareaRepository.delete(t);
        }
        return tareas;
    }

    @Override
    public List<Tarea> deleteTareaByTipoId(int id) {
        List<Tarea> tareas = tareaRepository.findAllByTipo_id(id);

        for(Tarea t: tareas){
            tareaRepository.delete(t);
        }

        return tareas;
    }

    @Override
    public List<Tarea> getTareas(String username) {
        Usuario usuario = usuarioRepository.findByUsername(username);
        return tareaRepository.findAllByUsuario_id(usuario.getId());
        
    }

    @Override
    public Tarea addTarea(String username, String tipo, Tarea tarea) {
        Usuario usuario = usuarioRepository.findByUsername(username);
        if(usuario != null){
            Tipo t = tipoRepository.findByNombre(tipo);
            if(t != null){
                tarea.setRealizada(false);
                tarea.setUsuario(usuario);
                LocalDate today = LocalDate.now();
                tarea.setFecha(today);
                tarea.setTipo(t);
                return tareaRepository.save(tarea);
            }else{
                return null;
            }
        }else{
            return null;
        }
    }

    @Override
    public Tarea updateTarea(Tarea tarea) {
        Tarea t = tareaRepository.findById(tarea.getId()).orElse(null);
        if(t != null){
            t.setTitulo(tarea.getTitulo());
            t.setResumen(tarea.getResumen());
            t.setFecha(tarea.getFecha());
            t.setRealizada(tarea.isRealizada());
            return tareaRepository.save(t);
        }else{
            return null;
        }
    }

    @Override
    public Tarea deleteTarea(int id) {
        Tarea t = tareaRepository.findById(id).orElse(null);
        if(t != null){
            tareaRepository.delete(t);
        }
        return t;
    }

    @Override
    public List<Tarea> geTareas(String username, LocalDate fecha) {
        Usuario usuario = usuarioRepository.findByUsername(username);

        if(usuario != null){
            return tareaRepository.findAllByFechaAndUsuario_id(fecha, usuario.getId());
        }
        return null;
    }

    @Override
    public List<Tarea> geTareas(String username, boolean realizada) {

        Usuario usuario = usuarioRepository.findByUsername(username);

        if(usuario != null){
            return tareaRepository.findByRealizadaAndUsuario_id(realizada, usuario.getId());
        }
        return null;
    }

    @Override
    public List<InfoTareasResponse> getInfoTareas() {
        return tareaRepository.getInfoTareas();
    }

}
