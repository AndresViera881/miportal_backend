package ec.gpf.adm.miportal_backend.modules.seguridad.infrastructure.adapters.persistence.adapter.jpa.proyection;

import java.util.Date;

/**
 * Spring Data projection — resultado del native JOIN getUserResponse.
 */

public interface ResponseUsuarios {
    Long   getCodigo();
    String getIdentificacion();
    String getNombres();
    String getSexo();
    String getEstadoCivil();
    String getNombreUsuario();
    Long   getCodigoCentroCosto();
    String getDescripcionCentroCosto();
    Long   getCodigoEmpresa();
    String getNombreEmpresa();
    Date getFechaIngreso();
    String getDescripcionCargo();
    Date   getFechaAntiguedad();
    String getNivelFemsa();
    String getSupervisorRh();
    Double getNetoRecibir();
    Long   getCodigoSucursal();
    String getNombreSucursal();
    Long   getCantidadMaximaCelulares();
    String getNombreCiudad();
    String getRazonSocial();
    String getIdEmpresa();
    Long   getCodigoRegionalSap();
    String getDescripcionRegional();
    String getCodigoMarca();
    String getDescripcionMarca();
    Long   getRegional();
}
