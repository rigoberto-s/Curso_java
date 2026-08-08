package udemy.app.tareas.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import udemy.app.tareas.dto.LoginRequest;
import udemy.app.tareas.dto.TokenResponse;
import udemy.app.tareas.persistence.entities.Usuario;
import udemy.app.tareas.services.AuthService;

@RestController
@RequestMapping("/auth")
public class AuthRestController {

    @Autowired
    private AuthService authService;

    @PostMapping("/registro")
    public ResponseEntity<?> registro(@RequestBody Usuario usuario){

        TokenResponse token = authService.register(usuario);
        return ResponseEntity.ok(token);
        
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest loginRequest){
        TokenResponse token = authService.login(loginRequest);
        return ResponseEntity.ok(token);
    }

    @PostMapping("/refresh")
    public ResponseEntity<?> refresh(@RequestHeader(HttpHeaders.AUTHORIZATION) String authHeader){
        
        TokenResponse token = authService.refresh(authHeader);
        return ResponseEntity.ok(token);
    }
}
