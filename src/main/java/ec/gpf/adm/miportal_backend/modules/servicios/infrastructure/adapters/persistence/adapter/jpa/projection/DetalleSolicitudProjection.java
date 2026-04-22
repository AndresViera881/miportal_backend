package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter.jpa.projection;

public interface DetalleSolicitudProjection {
    Long getLinea();
    Long getCodigoItem();
    Long getCodigoCabecera();
    Long getCodigoCelular();
    String getCodigoJde();
    String getNumeroCelular();
    String getDescripcionItem();
    Long getCodigoTalla();
    String getDescripcionTalla();
    Long getCodigoProveedor();
    Long getCodigoColor();
    String getDescripcionColor();
    String getEquipoIncluido();
    String getDescripcionCelular();
    Long getCantidadSolicitada();
    Double getPrecioUnitario();
    Double getPrecioTotal();
    Double getSubsidioUnitario();
    Double getSubsidioTotal();
    Double getPorcentajeEmpresa();
    Double getPorcentajeColaborador();
    Double getTotal();
    Double getPrecioEquipo();
}
