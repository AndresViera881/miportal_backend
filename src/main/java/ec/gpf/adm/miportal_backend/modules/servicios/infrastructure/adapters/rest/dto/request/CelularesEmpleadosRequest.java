package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.rest.dto.request;

import lombok.Data;
import java.util.Date;

@Data
public class CelularesEmpleadosRequest {
    private Long   codigoEstadoCelular;
    private Long   ultimoEstadoCelular;
    private Date fechaAceptacion;
    private Date   fechaRenovacion;
    private String usuarioModificacion;
    private String comentario;
    private String activo;
    // Para cambiaraPrepago
    private String numeroCelular;
    // Para eliminarNumero
    private Long   codigoPersona;
}
