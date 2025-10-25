package pe.edu.utec.lab.lab_5.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import pe.edu.utec.lab.lab_5.entity.Usuario;

import java.util.Optional;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Integer> {

    // Aquí necesitamos un método personalizado para el login.
    // Spring Data JPA es lo suficientemente inteligente como para crear
    // la consulta SQL automáticamente si seguimos la convención de nombres:
    //
    // "findByLoginAndClave" se traduce en:
    // SELECT * FROM usuarios WHERE login = ? AND clave = ?

    Optional<Usuario> findByLoginAndClave(String login, String clave);

    // Usamos Optional<Usuario> para manejar de forma segura el caso
    // en que el usuario no exista (evitando un NullPointerException).
}