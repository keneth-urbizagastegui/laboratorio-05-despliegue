package pe.edu.utec.lab.lab_5.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.math.BigDecimal;

@Entity
@Table(name = "departamentos")
@Data // Anotación de Lombok para generar getters, setters, etc.
public class Departamento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Para el SERIAL de Postgres
    private Integer id;

    @Column(nullable = false)
    private String nombre;

    private String ubicacion;

    private BigDecimal presupuesto;
}