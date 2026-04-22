package ec.gpf.adm.miportal_backend.modules.servicios.application.dto;

import java.math.BigDecimal;
import java.util.Date;

public class SolicitudesDto {
    private Long       codigo;
    private String     identificacion;
    private Long       codigoEstadoCelular;
    private Long       codigoEmpleado;
    private Long       codigoEmpresa;
    private String     descripcionEstadoCelular;
    private String     nombreUsuario;
    private Date       fechaSolicitud;
    private Date       fechaAtencion;
    private Date       fechaEntrega;
    private String     descripcion;
    private String     lugarEntrega;
    private Long       codigoCentroCostos;
    private String     descripcionCentroCostos;
    private BigDecimal total;
    private Integer    cuotaSolicitada;
    private String     nombres;
    private Long       codigoEstadoSolicitud;
    private String     estadoSolicitud;
    private Double     valorEncaje;
    private Double     valorCuota;
    private Double     tasaInteres;
    private String     comentario;
    private String     terminosCondiciones;
    public Long getCodigo() { return codigo; }
    public void setCodigo(Long v) { this.codigo = v; }
    public String getIdentificacion() { return identificacion; }
    public void setIdentificacion(String v) { this.identificacion = v; }
    public Long getCodigoEstadoCelular() { return codigoEstadoCelular; }
    public void setCodigoEstadoCelular(Long v) { this.codigoEstadoCelular = v; }
    public Long getCodigoEmpleado() { return codigoEmpleado; }
    public void setCodigoEmpleado(Long v) { this.codigoEmpleado = v; }
    public Long getCodigoEmpresa() { return codigoEmpresa; }
    public void setCodigoEmpresa(Long v) { this.codigoEmpresa = v; }
    public String getDescripcionEstadoCelular() { return descripcionEstadoCelular; }
    public void setDescripcionEstadoCelular(String v) { this.descripcionEstadoCelular = v; }
    public String getNombreUsuario() { return nombreUsuario; }
    public void setNombreUsuario(String v) { this.nombreUsuario = v; }
    public Date getFechaSolicitud() { return fechaSolicitud; }
    public void setFechaSolicitud(Date v) { this.fechaSolicitud = v; }
    public Date getFechaAtencion() { return fechaAtencion; }
    public void setFechaAtencion(Date v) { this.fechaAtencion = v; }
    public Date getFechaEntrega() { return fechaEntrega; }
    public void setFechaEntrega(Date v) { this.fechaEntrega = v; }
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String v) { this.descripcion = v; }
    public String getLugarEntrega() { return lugarEntrega; }
    public void setLugarEntrega(String v) { this.lugarEntrega = v; }
    public Long getCodigoCentroCostos() { return codigoCentroCostos; }
    public void setCodigoCentroCostos(Long v) { this.codigoCentroCostos = v; }
    public String getDescripcionCentroCostos() { return descripcionCentroCostos; }
    public void setDescripcionCentroCostos(String v) { this.descripcionCentroCostos = v; }
    public BigDecimal getTotal() { return total; }
    public void setTotal(BigDecimal v) { this.total = v; }
    public Integer getCuotaSolicitada() { return cuotaSolicitada; }
    public void setCuotaSolicitada(Integer v) { this.cuotaSolicitada = v; }
    public String getNombres() { return nombres; }
    public void setNombres(String v) { this.nombres = v; }
    public Long getCodigoEstadoSolicitud() { return codigoEstadoSolicitud; }
    public void setCodigoEstadoSolicitud(Long v) { this.codigoEstadoSolicitud = v; }
    public String getEstadoSolicitud() { return estadoSolicitud; }
    public void setEstadoSolicitud(String v) { this.estadoSolicitud = v; }
    public Double getValorEncaje() { return valorEncaje; }
    public void setValorEncaje(Double v) { this.valorEncaje = v; }
    public Double getValorCuota() { return valorCuota; }
    public void setValorCuota(Double v) { this.valorCuota = v; }
    public Double getTasaInteres() { return tasaInteres; }
    public void setTasaInteres(Double v) { this.tasaInteres = v; }
    public String getComentario() { return comentario; }
    public void setComentario(String v) { this.comentario = v; }
    public String getTerminosCondiciones() { return terminosCondiciones; }
    public void setTerminosCondiciones(String v) { this.terminosCondiciones = v; }
}
