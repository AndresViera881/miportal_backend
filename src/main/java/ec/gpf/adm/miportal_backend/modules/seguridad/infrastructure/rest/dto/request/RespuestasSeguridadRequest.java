package ec.gpf.adm.miportal_backend.modules.seguridad.infrastructure.rest.dto.request;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class RespuestasSeguridadRequest {
    private Long    codigo;
    private Long    codigoPregunta;
    private Boolean valido;
    private String  valorTexto;
}
