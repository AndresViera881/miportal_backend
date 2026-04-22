package ec.gpf.adm.miportal_backend.modules.servicios.application.dto;

import java.util.Date;

public class TiposPrestamosDto {
    private Long   codigo;
    private Long   codigoProducto;
    private String descripcionProducto;
    private String destinoGeneral;
    private String codigoFid;
    private String descripcionNivelFemsa;
    private int    limiteMenor;
    private int    limiteMayor;
    private Long   codigoNivelFemsa;
    private String codigosNivelAprobacion;
    private Double encaje;
    private Double tasaNominal;
    private Double montoMax;
    private Double montoMin;
    private int    plazoMax;
    private int    plazoMin;
    private String activo;
    private String usuarioActualizacion;
    private Date fechaActualizacion;
    public Long getCodigo() { return codigo; }
    public void setCodigo(Long v) { this.codigo = v; }
    public Long getCodigoProducto() { return codigoProducto; }
    public void setCodigoProducto(Long v) { this.codigoProducto = v; }
    public String getDescripcionProducto() { return descripcionProducto; }
    public void setDescripcionProducto(String v) { this.descripcionProducto = v; }
    public String getDestinoGeneral() { return destinoGeneral; }
    public void setDestinoGeneral(String v) { this.destinoGeneral = v; }
    public String getCodigoFid() { return codigoFid; }
    public void setCodigoFid(String v) { this.codigoFid = v; }
    public String getDescripcionNivelFemsa() { return descripcionNivelFemsa; }
    public void setDescripcionNivelFemsa(String v) { this.descripcionNivelFemsa = v; }
    public int getLimiteMenor() { return limiteMenor; }
    public void setLimiteMenor(int v) { this.limiteMenor = v; }
    public int getLimiteMayor() { return limiteMayor; }
    public void setLimiteMayor(int v) { this.limiteMayor = v; }
    public Long getCodigoNivelFemsa() { return codigoNivelFemsa; }
    public void setCodigoNivelFemsa(Long v) { this.codigoNivelFemsa = v; }
    public String getCodigosNivelAprobacion() { return codigosNivelAprobacion; }
    public void setCodigosNivelAprobacion(String v) { this.codigosNivelAprobacion = v; }
    public Double getEncaje() { return encaje; }
    public void setEncaje(Double v) { this.encaje = v; }
    public Double getTasaNominal() { return tasaNominal; }
    public void setTasaNominal(Double v) { this.tasaNominal = v; }
    public Double getMontoMax() { return montoMax; }
    public void setMontoMax(Double v) { this.montoMax = v; }
    public Double getMontoMin() { return montoMin; }
    public void setMontoMin(Double v) { this.montoMin = v; }
    public int getPlazoMax() { return plazoMax; }
    public void setPlazoMax(int v) { this.plazoMax = v; }
    public int getPlazoMin() { return plazoMin; }
    public void setPlazoMin(int v) { this.plazoMin = v; }
    public String getActivo() { return activo; }
    public void setActivo(String v) { this.activo = v; }
    public String getUsuarioActualizacion() { return usuarioActualizacion; }
    public void setUsuarioActualizacion(String v) { this.usuarioActualizacion = v; }
    public Date getFechaActualizacion() { return fechaActualizacion; }
    public void setFechaActualizacion(Date v) { this.fechaActualizacion = v; }
}
