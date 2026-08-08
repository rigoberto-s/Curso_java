package udemy.app.tareas.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import udemy.app.tareas.persistence.entities.Tipo;
import udemy.app.tareas.persistence.repositories.TareaRepository;
import udemy.app.tareas.persistence.repositories.TipoRepository;

@Service
public class TipoServiceImplement implements TipoService{

    private final TareaRepository tareaRepository;


    @Autowired
    private TipoRepository tipoRepository;


    @Autowired
    private TareaService tareaService;

    TipoServiceImplement(TareaRepository tareaRepository) {
        this.tareaRepository = tareaRepository;
    }

    @Override
    public List<Tipo> getTipos() {
        return tipoRepository.findAll();
    }


    @Override
    public Tipo addTipo(Tipo tipo) {
        return tipoRepository.save(tipo);
    }


    @Override
    public Tipo deleteTipo(int id) {

        tareaService.deleteTareaByTipoId(id);

        Tipo t = tipoRepository.findById(id).orElse(null);

        if(t != null){
            tipoRepository.delete(t);
        }
        return t;
    }

}
