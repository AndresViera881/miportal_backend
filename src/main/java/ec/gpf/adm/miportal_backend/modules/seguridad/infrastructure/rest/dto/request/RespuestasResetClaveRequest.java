package ec.gpf.adm.miportal_backend.modules.seguridad.infrastructure.rest.dto.request;

import ec.gpf.adm.miportal_backend.modules.seguridad.infrastructure.adapters.persistence.entity.WfPreguntasResetClaveEntity;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Request DTO para guardar una respuesta de seguridad.
 *
 * ANTES: tenía WfPreguntasResetClaveEntity como campo (entity JPA en la capa REST).
 * AHORA: solo contiene los campos planos necesarios — codigoPregunta se extrae directamente.
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class RespuestasResetClaveRequest {
    private String nombreUsuario;
    private Long   codigoPregunta;   // antes: pregunta.getCodigo() — ahora directo
    private String valorTexto;
}
