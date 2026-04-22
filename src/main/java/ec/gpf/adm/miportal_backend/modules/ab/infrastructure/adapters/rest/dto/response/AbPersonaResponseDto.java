package ec.gpf.adm.miportal_backend.modules.ab.infrastructure.adapters.rest.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Response DTO para AbPersona.
 * Expone todos los campos — AbPersona es un modelo de datos público
 * (no tiene campos internos que ocultar).
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class AbPersonaResponseDto {
    private Long   codigo;
    private String tipoPersona;
    private String tipoIdentificacion;
    private String identificacion;
    private String primerApellido;
    private String segundoApellido;
    private String primerNombre;
    private String segundoNombre;
    private String nombreComercial;
    private String razonSocial;
    private String tercero;
    private String sexo;
    private String estadoCivil;
}
