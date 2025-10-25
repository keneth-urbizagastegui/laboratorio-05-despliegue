package pe.edu.utec.lab.lab_5.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import pe.edu.utec.lab.lab_5.entity.Empleado;

@Repository
public interface EmpleadoRepository extends JpaRepository<Empleado, Integer> {
    // JpaRepository<Empleado, Integer> significa:
    // 1. Va a manejar la entidad "Empleado".
    // 2. El tipo de dato de la clave primaria (Id) es "Integer".

    // ¡Eso es todo! Ya tenemos nuestro CRUD listo.
}
