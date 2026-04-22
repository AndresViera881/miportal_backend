package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.rest.dto.request.gestionMatrizPrestamos;

import lombok.Data;

@Data
public class NivelAprobacionRequest {
    private String descripcion;
    private String activo;
    private String usuarioActualizacion;
}
