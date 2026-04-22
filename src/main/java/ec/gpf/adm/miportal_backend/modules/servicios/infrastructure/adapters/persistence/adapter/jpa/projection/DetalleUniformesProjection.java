package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter.jpa.projection;

public interface DetalleUniformesProjection {
    Long getCodigo();
    String getIdentificacion();
    String getNombres();
    String getLugarEntrega();
    String getCentroCosto();
    String getFechaSolicitud();
    String getCodigoJde();
    String getItem();
    String getTalla();
    String getColor();
    String getCant();
}
