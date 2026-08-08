package udemy.app.tareas.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import udemy.app.tareas.persistence.entities.Tarea;
import udemy.app.tareas.persistence.entities.Usuario;
import udemy.app.tareas.persistence.repositories.TareaRepository;
import udemy.app.tareas.persistence.repositories.UsuarioRepository;

@Service
public class UsuarioServiceImplementation implements UsuarioService{


    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private TareaRepository tareaRepository;



    @Override
    public List<Usuario> getUsuario() {
        return usuarioRepository.findAll();
    }

    @Override
    public Usuario getUsuario(String username) {
        return usuarioRepository.findByUsername(username);
    } 

    @Override
    public Usuario updateUsuario(Usuario usuario) {
        Usuario usu = usuarioRepository.findByUsername(usuario.getUsername());
        if(usu  != null){
            usu.setNombre(usuario.getNombre());
            usu.setPassword(usuario.getPassword());
            return usuarioRepository.save(usu);
        }else{
            return null;
        }

    }

    @Override
    public Usuario deleteUsuario(String username) {

        Usuario usu = usuarioRepository.findByUsername(username);

            if(usu != null){
                List<Tarea> tareas = tareaRepository.findAllByUsuario_id(usu.getId());
                for(Tarea t: tareas){
                tareaRepository.delete(t);
                }
            }
        
        return usu;
    }



}
