package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter.jpa.projection;

public interface DetalleViveresProjection {
    Long getCodigo();
    String getIdentificacion();
    String getNombreEmpleado();
    String getNombreEmpresa();
    String getLugarEntrega();
    String getCentroCosto();
    Long getCodigoItem();
    String getItem();
    String getCantidadSolicitada();
}
