package pe.edu.utec.lab.lab_5.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "empleados")
@Data
public class Empleado {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false)
    private String nombre;

    @Column(nullable = false)
    private String apellido;

    @Column(nullable = false, unique = true)
    private String email;

    private String telefono;

    // Usamos @Column porque en Java es "fechaContratacion"
    // pero en la BD es "fecha_contratacion"
    @Column(name = "fecha_contratacion", nullable = false)
    private LocalDate fechaContratacion;

    @Column(nullable = false)
    private BigDecimal salario;

    private String cargo;

    // Definimos la relación: Muchos Empleados pertenecen a Un Departamento
    @ManyToOne
    @JoinColumn(name = "departamento_id") // Esta es la columna Clave Foránea (FK)
    private Departamento departamento;
}