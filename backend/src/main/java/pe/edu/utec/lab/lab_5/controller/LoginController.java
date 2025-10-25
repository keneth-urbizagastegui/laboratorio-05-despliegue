package pe.edu.utec.lab.lab_5.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pe.edu.utec.lab.lab_5.dto.LoginRequest;
import pe.edu.utec.lab.lab_5.service.UsuarioService;

import java.util.Collections;
import java.util.Map;

@RestController
@RequestMapping("/api/auth") // Ruta base para autenticación
@CrossOrigin(origins = "*") // Permite peticiones desde cualquier origen (frontend)
public class LoginController {

    @Autowired
    private UsuarioService usuarioService;

    @PostMapping("/login")
    public ResponseEntity<Map<String, String>> login(@RequestBody LoginRequest loginRequest) {

        boolean esValido = usuarioService.validarLogin(
                loginRequest.getLogin(),
                loginRequest.getClave()
        );

        if (esValido) {
            // Login exitoso
            Map<String, String> respuesta = Collections.singletonMap("mensaje", "Login exitoso");
            return ResponseEntity.ok(respuesta);
        } else {
            // Login fallido
            Map<String, String> respuesta = Collections.singletonMap("error", "Credenciales incorrectas");
            return ResponseEntity.status(401).body(respuesta); // 401 Unauthorized
        }
    }
}