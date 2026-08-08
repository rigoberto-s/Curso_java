package udemy.app.tareas.services;

import udemy.app.tareas.dto.LoginRequest;
import udemy.app.tareas.dto.TokenResponse;
import udemy.app.tareas.persistence.entities.Usuario;


public interface AuthService {

    public TokenResponse register(Usuario usuario);
    public TokenResponse login(LoginRequest request);
    public TokenResponse refresh(String authHeader);

}