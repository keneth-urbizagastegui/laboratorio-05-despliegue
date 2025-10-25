package pe.edu.utec.lab.lab_5.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pe.edu.utec.lab.lab_5.entity.Empleado;
import pe.edu.utec.lab.lab_5.service.EmpleadoService;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/empleados") // Ruta base para el CRUD de empleados
@CrossOrigin(origins = "*") // Permite peticiones desde el frontend
public class EmpleadoController {

    @Autowired
    private EmpleadoService empleadoService;

    // --- ENDPOINTS CRUD ---

    // 1. CREATE (Crear) - (POST /api/empleados)
    @PostMapping
    public ResponseEntity<Empleado> crearEmpleado(@RequestBody Empleado empleado) {
        Empleado nuevoEmpleado = empleadoService.guardarEmpleado(empleado);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevoEmpleado); // 201 Created
    }

    // 2. READ (Listar Todos) - (GET /api/empleados)
    @GetMapping
    public ResponseEntity<List<Empleado>> listarEmpleados() {
        List<Empleado> empleados = empleadoService.listarEmpleados();
        return ResponseEntity.ok(empleados); // 200 OK
    }

    // 3. READ (Obtener por ID) - (GET /api/empleados/5)
    @GetMapping("/{id}")
    public ResponseEntity<Empleado> obtenerEmpleadoPorId(@PathVariable Integer id) {
        Optional<Empleado> empleado = empleadoService.obtenerEmpleadoPorId(id);

        // Si el empleado existe, devuelve 200 OK, si no, 404 Not Found
        return empleado.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // 4. UPDATE (Actualizar) - (PUT /api/empleados/5)
    @PutMapping("/{id}")
    public ResponseEntity<Empleado> actualizarEmpleado(@PathVariable Integer id, @RequestBody Empleado empleadoDetalles) {

        if (!empleadoService.existeEmpleado(id)) {
            return ResponseEntity.notFound().build(); // 404 Not Found
        }

        // Aseguramos que el ID del objeto coincida con el ID de la URL
        empleadoDetalles.setId(id);
        Empleado empleadoActualizado = empleadoService.guardarEmpleado(empleadoDetalles);
        return ResponseEntity.ok(empleadoActualizado); // 200 OK
    }

    // 5. DELETE (Eliminar) - (DELETE /api/empleados/5)
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarEmpleado(@PathVariable Integer id) {
        if (!empleadoService.existeEmpleado(id)) {
            return ResponseEntity.notFound().build(); // 404 Not Found
        }

        empleadoService.eliminarEmpleado(id);
        return ResponseEntity.noContent().build(); // 204 No Content
    }
}