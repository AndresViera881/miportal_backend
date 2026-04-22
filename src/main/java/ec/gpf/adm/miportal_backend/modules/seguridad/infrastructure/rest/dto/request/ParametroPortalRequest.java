package ec.gpf.adm.miportal_backend.modules.seguridad.infrastructure.rest.dto.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Request DTO para crear/actualizar ParametroPortal.
 * El controller actual recibe directamente el domain model —
 * este request lo reemplaza correctamente.
 */

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ParametroPortalRequest {
    private long   codigoProceso;
    private String nombre;
    private String descripcion;
    private int    valor;
    private String tipo;
    private String texto;
}
