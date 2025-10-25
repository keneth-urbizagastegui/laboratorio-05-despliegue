package pe.edu.utec.lab.lab_5.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import pe.edu.utec.lab.lab_5.entity.Usuario;
import pe.edu.utec.lab.lab_5.repository.UsuarioRepository;

import java.util.Optional;

@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    /**
     * Valida las credenciales (login y clave) de un usuario.
     *
     * @param login El nombre de usuario (ej: "jorge")
     * @param clave La contraseña (ej: "1234")
     * @return true si las credenciales son correctas, false en caso contrario.
     */
    public boolean validarLogin(String login, String clave) {
        // Usamos el método que creamos en UsuarioRepository
        Optional<Usuario> usuarioOpcional = usuarioRepository.findByLoginAndClave(login, clave);

        // .isPresent() devuelve true si el Optional encontró un usuario,
        // lo que significa que el login y la clave coincidieron.
        return usuarioOpcional.isPresent();
    }
}