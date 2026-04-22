package ec.gpf.adm.miportal_backend.modules.seguridad.infrastructure.rest.dto.request;


import lombok.*;

@Data
@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class LoginRequest {
    private String usuario;
    private String contrasenia;
    private String identificacion;
    private int    temporal;
}
