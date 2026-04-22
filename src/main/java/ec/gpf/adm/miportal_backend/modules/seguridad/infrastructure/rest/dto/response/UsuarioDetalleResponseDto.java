package ec.gpf.adm.miportal_backend.modules.seguridad.infrastructure.rest.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

/**
 * Response DTO que expone el perfil completo del colaborador.
 * El campo netoRecibir es interno y NO se expone al cliente.
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class UsuarioDetalleResponseDto {
    private Long   codigo;
    private String identificacion;
    private String nombres;
    private String sexo;
    private String estadoCivil;
    private String nombreUsuario;
    private Long   codigoCentroCosto;
    private String descripcionCentroCosto;
    private Long   codigoEmpresa;
    private String nombreEmpresa;
    private String codigoMarca;
    private String descripcionMarca;
    private Date fechaIngreso;
    private String descripcionCargo;
    private Date   fechaAntiguedad;
    private String nivelFemsa;
    private String supervisorRh;
    private Long   codigoSucursal;
    private String nombreSucursal;
    private String nombreCiudad;
    private String razonSocial;
    private String idEmpresa;
    private Long   codigoRegionalSap;
    private String descripcionRegional;
    private Long   regional;
    private int    cantidadMaximaCelulares;
}
