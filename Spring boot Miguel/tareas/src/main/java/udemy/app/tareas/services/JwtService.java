package udemy.app.tareas.services;

import udemy.app.tareas.persistence.entities.Usuario;

public interface JwtService {

    public String generateToken(Usuario usuario);
    public String generateRefreshToken(Usuario usuario);
    public String extractUsername(String token);
    public boolean isTokenValid(String token, Usuario usuario);

}
