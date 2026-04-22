package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter.jpa.projection;

import java.util.Date;

public interface PlantillasProjection {
    Long getCodigo();
    String getCodigoMarca();
    String getDescripcion();
    Date getFechaInicial();
    Date getFechaFinal();
    Long getCodigoRegional();
    Date getFechaEntrega();
    Long getPorcentajeEmpresa();
    Long getPorcentajeColaborador();
    String getGenero();
    String getPagoCuotas();
    String getEntrega();
    String getPorcentajeTiempo();
    String getCodigoEmpresa();
    Long getCodigoSucursal();
    String getNombreSucursal();
    String getDescripcionEmpresa();
    Long getCodigoEstadoPlantilla();
    String getDescripcionEstado();
    String getPlantillaExtraordinaria();
    String getNombreUsuario();
    String getDescripcionMarca();
}
