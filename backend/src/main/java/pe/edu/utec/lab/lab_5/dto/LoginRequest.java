package pe.edu.utec.lab.lab_5.dto;

import lombok.Data;

@Data // Lombok para getters y setters
public class LoginRequest {
    private String login;
    private String clave;
}
