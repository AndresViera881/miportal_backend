package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.rest.dto.response;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CelularResponseDto {
    private Long codigo;
    private String descripcion;
    private String activo;
    private String imagenBase64;
}
