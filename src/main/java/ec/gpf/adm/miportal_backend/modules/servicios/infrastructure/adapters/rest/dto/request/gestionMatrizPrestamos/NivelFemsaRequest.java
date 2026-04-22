package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.rest.dto.request.gestionMatrizPrestamos;

import lombok.Data;

@Data
public class NivelFemsaRequest {
    private String descripcion;
    private Long   limiteMenor;
    private Long   limiteMayor;
    private String activo;
    private String usuarioActualizacion;
}
