package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.rest.dto.request;

import lombok.Data;

@Data
public class ArchivoSolicitudRequest {
    private Long   codigo;
    private String fullFileName;
    private String fileName;
    private String mimeType;
    private String base64;
    private Long   codigoDocumento;
    private String validacionSolicitud;
    private String usuarioValidacion;
    private String descripcion;
    private String nombreUsuario;
}
