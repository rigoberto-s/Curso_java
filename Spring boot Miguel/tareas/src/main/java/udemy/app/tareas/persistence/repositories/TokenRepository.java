package udemy.app.tareas.persistence.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import udemy.app.tareas.persistence.entities.Token;

@Repository
public interface TokenRepository extends JpaRepository<Token, Integer> {

    // Spring Data arma la query desde el nombre: findBy + campos de Token unidos con And
    public List<Token> findByExpiredAndRevokedAndUsuario_id(boolean expired, boolean revoked, int usuario_id);
    public Token findByToken(String token);

}
