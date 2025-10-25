package pe.edu.utec.lab.lab_5.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import pe.edu.utec.lab.lab_5.entity.Empleado;
import pe.edu.utec.lab.lab_5.repository.EmpleadoRepository;

import java.util.List;
import java.util.Optional;

@Service
public class EmpleadoService {

    // @Autowired le pide a Spring que "inyecte" una instancia
    // del repositorio para que podamos usarla.
    @Autowired
    private EmpleadoRepository empleadoRepository;

    // --- MÉTODOS CRUD ---

    // CREATE / UPDATE (Guardar o Actualizar)
    // El método .save() de JPA sirve para ambos:
    // si el ID es nulo, crea; si el ID existe, actualiza.
    public Empleado guardarEmpleado(Empleado empleado) {
        return empleadoRepository.save(empleado);
    }

    // READ (Leer Todos)
    public List<Empleado> listarEmpleados() {
        return empleadoRepository.findAll();
    }

    // READ (Leer por ID)
    public Optional<Empleado> obtenerEmpleadoPorId(Integer id) {
        return empleadoRepository.findById(id);
    }

    // DELETE (Eliminar por ID)
    public void eliminarEmpleado(Integer id) {
        empleadoRepository.deleteById(id);
    }

    // --- MÉTODOS ADICIONALES ---

    // Método útil para saber si un empleado existe antes de actualizar
    public boolean existeEmpleado(Integer id) {
        return empleadoRepository.existsById(id);
    }
}