package ec.gpf.adm.miportal_backend.modules.seguridad.infrastructure.rest.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PreguntaResetClaveResponseDto {
    private Long   codigo;
    private String textoPregunta;
    private String tipoDato;
    private long   numeroPregunta;
}
