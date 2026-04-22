package ec.gpf.adm.miportal_backend.modules.seguridad.infrastructure.rest.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ParametroPortalResponseDto {
    private long   codigo;
    private long   codigoProceso;
    private String nombre;
    private String descripcion;
    private int    valor;
    private String tipo;
    private String texto;
}
