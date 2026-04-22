package ec.gpf.adm.miportal_backend.modules.servicios.application.dto.response;

public interface DetalleSolicitudResponse {
    public Long getLinea();
    public Long getCodigoItem();
    public Long getCodigoCabecera();
    public Long getCodigoCelular();
    public String getCodigoJde();
    public String getNumeroCelular();
    public String getDescripcionItem();
    public Long getCodigoTalla();
    public String getDescripcionTalla();
    public Long getCodigoProveedor();
    public Long getCodigoColor();
    public String getDescripcionColor();
    public String getEquipoIncluido();
    public String getDescripcionCelular();
    public Long getCantidadSolicitada();
    public Double getPrecioUnitario();
    public Double getPrecioTotal();
    public Double getSubsidioUnitario();
    public Double getSubsidioTotal();
    public Double getPorcentajeEmpresa();
    public Double getPorcentajeColaborador();
    public Double getTotal();
    public Double getPrecioEquipo();
}
