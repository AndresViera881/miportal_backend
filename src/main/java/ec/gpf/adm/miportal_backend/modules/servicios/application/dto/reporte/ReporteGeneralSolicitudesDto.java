package ec.gpf.adm.miportal_backend.modules.servicios.application.dto.reporte;

import java.util.Date;

public class ReporteGeneralSolicitudesDto {
    private Long    codigo;
    private String  empresa;
    private Long    codigoEmpleado;
    private Long    codigoEmpresa;
    private Long    codigoCentroCostos;
    private String  nombreUsuario;
    private String  lugarEntrega;
    private String  centroCostos;
    private String  tipoPersona;
    private String  tipoIdentificacion;
    private Double  total;
    private Date    fechaAtencion;
    private Date    fechaSolicitud;
    private Date    fechaEntrega;
    private String  identificacion;
    private String  nombres;
    private String  terminosCondiciones;
    private String  idEmpleado;
    private String  centroCostosJde;
    private Integer totalMovimientos;
    private String  cuotaSolicitada;
    private String  valorCuota;
    public Long getCodigo() { return codigo; }
    public void setCodigo(Long v) { this.codigo = v; }
    public String getEmpresa() { return empresa; }
    public void setEmpresa(String v) { this.empresa = v; }
    public Long getCodigoEmpleado() { return codigoEmpleado; }
    public void setCodigoEmpleado(Long v) { this.codigoEmpleado = v; }
    public Long getCodigoEmpresa() { return codigoEmpresa; }
    public void setCodigoEmpresa(Long v) { this.codigoEmpresa = v; }
    public Long getCodigoCentroCostos() { return codigoCentroCostos; }
    public void setCodigoCentroCostos(Long v) { this.codigoCentroCostos = v; }
    public String getNombreUsuario() { return nombreUsuario; }
    public void setNombreUsuario(String v) { this.nombreUsuario = v; }
    public String getLugarEntrega() { return lugarEntrega; }
    public void setLugarEntrega(String v) { this.lugarEntrega = v; }
    public String getCentroCostos() { return centroCostos; }
    public void setCentroCostos(String v) { this.centroCostos = v; }
    public String getTipoPersona() { return tipoPersona; }
    public void setTipoPersona(String v) { this.tipoPersona = v; }
    public String getTipoIdentificacion() { return tipoIdentificacion; }
    public void setTipoIdentificacion(String v) { this.tipoIdentificacion = v; }
    public Double getTotal() { return total; }
    public void setTotal(Double v) { this.total = v; }
    public Date getFechaAtencion() { return fechaAtencion; }
    public void setFechaAtencion(Date v) { this.fechaAtencion = v; }
    public Date getFechaSolicitud() { return fechaSolicitud; }
    public void setFechaSolicitud(Date v) { this.fechaSolicitud = v; }
    public Date getFechaEntrega() { return fechaEntrega; }
    public void setFechaEntrega(Date v) { this.fechaEntrega = v; }
    public String getIdentificacion() { return identificacion; }
    public void setIdentificacion(String v) { this.identificacion = v; }
    public String getNombres() { return nombres; }
    public void setNombres(String v) { this.nombres = v; }
    public String getTerminosCondiciones() { return terminosCondiciones; }
    public void setTerminosCondiciones(String v) { this.terminosCondiciones = v; }
    public String getIdEmpleado() { return idEmpleado; }
    public void setIdEmpleado(String v) { this.idEmpleado = v; }
    public String getCentroCostosJde() { return centroCostosJde; }
    public void setCentroCostosJde(String v) { this.centroCostosJde = v; }
    public Integer getTotalMovimientos() { return totalMovimientos; }
    public void setTotalMovimientos(Integer v) { this.totalMovimientos = v; }
    public String getCuotaSolicitada() { return cuotaSolicitada; }
    public void setCuotaSolicitada(String v) { this.cuotaSolicitada = v; }
    public String getValorCuota() { return valorCuota; }
    public void setValorCuota(String v) { this.valorCuota = v; }
}
