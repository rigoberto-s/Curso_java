package udemy.app.tareas.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import udemy.app.tareas.dto.LoginRequest;
import udemy.app.tareas.dto.TokenResponse;
import udemy.app.tareas.persistence.entities.Token;
import udemy.app.tareas.persistence.entities.Usuario;
import udemy.app.tareas.persistence.repositories.TokenRepository;
import udemy.app.tareas.persistence.repositories.UsuarioRepository;

@Service
public class AuthServiceImple implements AuthService{

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private  JwtService jwtService;

    @Autowired
    private TokenRepository tokenRepository;

    @Autowired
    private AuthenticationManager authenticationManager;

    @Override
    public TokenResponse register(Usuario usuario) {
        
        String password = passwordEncoder.encode(usuario.getPassword());
        usuario.setPassword(password);
        usuarioRepository.save(usuario);
        String jwtToken = jwtService.generateToken(usuario);
        String refreshToken = jwtService.generateRefreshToken(usuario);
        saveUserToken(usuario, jwtToken);
        return new TokenResponse(jwtToken, refreshToken);

    }

    private void saveUserToken(Usuario usuario, String jwtToken){
        Token token = new Token(jwtToken,false,false,usuario);
        tokenRepository.save(token);

    }

    @Override
    public TokenResponse login(LoginRequest request) {

        authenticationManager.authenticate(
            new UsernamePasswordAuthenticationToken(
                request.getUsername(),
                request.getPassword())
        );

        Usuario usuario = usuarioRepository.findByUsername(request.getUsername());
        String jwtToken = jwtService.generateToken(usuario);
        String refreshToken = jwtService.generateRefreshToken(usuario);
        revokeAllUserToken(usuario);
        saveUserToken(usuario, jwtToken);
        return new TokenResponse(jwtToken, refreshToken);
        
    }

    // aqui por que primero se ocupa el metodo y despues lo creeamos, asi esta en el video pero no le hallo sentido
    private void revokeAllUserToken(Usuario usuario){
        List<Token> validUserTokens = tokenRepository.findByExpiredAndRevokedAndUsuario_id(false,false,usuario.getId());

        if(!validUserTokens.isEmpty()){
            for(Token token:validUserTokens){
                token.setExpired(true);
                token.setRevoked(true);
            
            }
        }
        tokenRepository.saveAll(validUserTokens);
    }

    @Override
    public TokenResponse refresh(String authHeader) {
        
        //Aqui no habia visto que puedes usar ! como condicion sola no se si e explico, en otro metodo tmabien solo usa !
        //tambien que es eso se startsWith
        if(authHeader == null || !authHeader.startsWith("Bearer")){
            throw new IllegalArgumentException("Invalid Bearer Token Luis huevon");
        }
        String refreshToken = authHeader.substring(7);
        String username = jwtService.extractUsername(refreshToken);

        if(username == null){
            throw new IllegalArgumentException("invalid refresh token ricardo huevon");
        }

        Usuario usuario = usuarioRepository.findByUsername(username);
        
        if(usuario == null){
            throw new UsernameNotFoundException(username);
        }

        if(!jwtService.isTokenValid(refreshToken,usuario)){
            throw new IllegalArgumentException("invalid refresh token ricardo huevon");
        }

        String accessToken = jwtService.generateToken(usuario);
        revokeAllUserToken(usuario);
        saveUserToken(usuario, accessToken);
        return new TokenResponse(accessToken, refreshToken);
    }

}
