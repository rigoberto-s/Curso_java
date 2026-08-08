package udemy.app.tareas.controllers;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import udemy.app.tareas.dto.InfoTareasResponse;
import udemy.app.tareas.persistence.entities.Tarea;
import udemy.app.tareas.persistence.repositories.TareaRepository;
import udemy.app.tareas.services.TareaService;

@RestController
@RequestMapping("/tareas")
public class TareaRestController {

    private final TareaRepository tareaRepository;
    @Autowired
    private TareaService tareaService;

    TareaRestController(TareaRepository tareaRepository) {
        this.tareaRepository = tareaRepository;
    }

    @GetMapping("/{username}")
    private ResponseEntity<?> getTareas(@PathVariable String username){
        List<Tarea> tareas = tareaService.getTareas(username);
        return ResponseEntity.ok(tareas);
    }

    @PostMapping("/{username}/{tipo}")
    private ResponseEntity<?> addTarea(@PathVariable("username") String username, @PathVariable("tipo") String tipo, @RequestBody Tarea tarea){
        Tarea t = tareaService.addTarea(username, tipo, tarea);
        return ResponseEntity.ok(t);
    }

    @PutMapping
    private ResponseEntity<?> updateTarea(@RequestBody Tarea tarea){
        Tarea t = tareaService.updateTarea(tarea);
        return ResponseEntity.ok(t);
    }

    @DeleteMapping("/{id}")
    private ResponseEntity<?> deleteTarea(@PathVariable int id){
        Tarea tarea = tareaService.deleteTarea(id);
        return ResponseEntity.ok(tarea);
    }

    @GetMapping("/{username}/por-fecha")
    public ResponseEntity<?>getTareaPorFecha(@PathVariable("username") String username, @RequestParam("fecha") @DateTimeFormat(pattern="yyyy-mm-dd")LocalDate fecha){
        
        List<Tarea>tareas = tareaService.geTareas(username, fecha);
        return ResponseEntity.ok(tareas);
    }

    @GetMapping("/{username}/por-realizadas")
    public ResponseEntity<?> getTareasPorRealizadas(@PathVariable("username") String username, @RequestParam("realizada") boolean realizada){
        List<Tarea> tareas = tareaService.geTareas(username, realizada);
        return ResponseEntity.ok(tareas);
    }

    
    @GetMapping("/info")
    public ResponseEntity<?> getInfoTareas(){

        List<InfoTareasResponse> infoTareas = tareaService.getInfoTareas();
        return ResponseEntity.ok(infoTareas);
        
    }
    


}
