package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter.jpa.projection;

public interface ReporteCelularesProjection {
    String getCodigoSolicitud();
    String getFechaSolicitud();
    String getFechaAtencion();
    String getTerminosCondiciones();
    String getIdentificacion();
    String getNombres();
    String getNombreEmpresa();
    String getEmpresa();
    String getCodigoEstadoCelular();
    String getDescripcionEstadoCelular();
    String getCodigoCentroCostos();
    String getDescripcionCentroCostos();
    String getValor();
    String getNumeroCelular();
    String getDescripcionItem();
    String getModelo();
}
