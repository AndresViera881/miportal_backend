package ec.gpf.adm.miportal_backend.modules.ab.infrastructure.adapters.rest.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

/**
 * Response DTO para AbCargaNomina.
 * El PK compuesto (AbCargasNominaId) se aplana en dos campos simples
 * para simplificar la serialización JSON.
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class AbCargaNominaResponseDto {
    // PK aplanado
    private Long   codigo;
    private Long   persona;
    // Datos del dependiente
    private String tipoIdentificacion;
    private String identificacion;
    private String parentesco;
    private String tipoRelacion;
    private String nombre;
    private String primerApellido;
    private String segundoApellido;
    private String primerNombre;
    private String segundoNombre;
    private Date fechaNacimiento;
    private String sexo;
    private String estudios;
    private String discapacidad;
    private String numeroCarnetConadis;
    private Long   tipoDiscapacidad;
    private String tipoEstudio;
    private String usuario;
    private Date   fecha;
    private String carga;
    private String observaciones;
    private Date   fechaCaducidadConadis;
    private Double porcentajeDiscapacidad;
}
