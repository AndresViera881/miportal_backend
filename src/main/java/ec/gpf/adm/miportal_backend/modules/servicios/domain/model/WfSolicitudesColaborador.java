package ec.gpf.adm.miportal_backend.modules.servicios.domain.model;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

/**
 * Domain model: WF_SOLICITUDES_COLABORADOR. PK: codigo (long, sequence WF_SCR_SEQ).
 * fechaSolicitud se setea por @PrePersist en la entidad JPA.
 */
public class WfSolicitudesColaborador implements Serializable {
    private long       codigo;
    private long       codigoEmpresa;
    private long       codigoEmpleado;
    private Long       codigoCentroCostos;
    private long       codigoEstadoSolicitud;
    private Long       codigoLugarEntrega;
    private Long       codigoMotivoPrestamo;
    private Long       codigoMotivoSolicitud;
    private long       codigoPlantilla;
    private String     comentario;
    private int        cuotaMaxima;
    private int        cuotaSolicitada;
    private String     impreso;
    private Date       fechaSolicitud;
    private Date       fechaEnvio;
    private Date       fechaAtencion;
    private Date       fechaEntrega;
    private Date       fechaPrimeraCuota;
    private Date       fechaAnulacion;
    private Date       fechaAcreditacion;
    private String     nombreUsuario;
    private Double     total;
    private BigDecimal valorCuota;
    private BigDecimal tasaInteres;
    private BigDecimal valorEncaje;
    private Long       codigoEstadoCelular;
    private String     usuarioAtiende;
    private Long       tipoSolicitud;
    private String     comentarioTramite;
    private String     numeroTarjeta;
    private String     acumulaDecimoTercero;
    private String     acumulaDecimoCuarto;
    private String     nuevoAportante;
    private String     notificacion;
    private String     terminosCondiciones;

    public WfSolicitudesColaborador() {}
    public long getCodigo() { return codigo; }
    public void setCodigo(long v) { this.codigo = v; }
    public long getCodigoEmpresa() { return codigoEmpresa; }
    public void setCodigoEmpresa(long v) { this.codigoEmpresa = v; }
    public long getCodigoEmpleado() { return codigoEmpleado; }
    public void setCodigoEmpleado(long v) { this.codigoEmpleado = v; }
    public Long getCodigoCentroCostos() { return codigoCentroCostos; }
    public void setCodigoCentroCostos(Long v) { this.codigoCentroCostos = v; }
    public long getCodigoEstadoSolicitud() { return codigoEstadoSolicitud; }
    public void setCodigoEstadoSolicitud(long v) { this.codigoEstadoSolicitud = v; }
    public Long getCodigoLugarEntrega() { return codigoLugarEntrega; }
    public void setCodigoLugarEntrega(Long v) { this.codigoLugarEntrega = v; }
    public Long getCodigoMotivoPrestamo() { return codigoMotivoPrestamo; }
    public void setCodigoMotivoPrestamo(Long v) { this.codigoMotivoPrestamo = v; }
    public Long getCodigoMotivoSolicitud() { return codigoMotivoSolicitud; }
    public void setCodigoMotivoSolicitud(Long v) { this.codigoMotivoSolicitud = v; }
    public long getCodigoPlantilla() { return codigoPlantilla; }
    public void setCodigoPlantilla(long v) { this.codigoPlantilla = v; }
    public String getComentario() { return comentario; }
    public void setComentario(String v) { this.comentario = v; }
    public int getCuotaMaxima() { return cuotaMaxima; }
    public void setCuotaMaxima(int v) { this.cuotaMaxima = v; }
    public int getCuotaSolicitada() { return cuotaSolicitada; }
    public void setCuotaSolicitada(int v) { this.cuotaSolicitada = v; }
    public String getImpreso() { return impreso; }
    public void setImpreso(String v) { this.impreso = v; }
    public Date getFechaSolicitud() { return fechaSolicitud; }
    public void setFechaSolicitud(Date v) { this.fechaSolicitud = v; }
    public Date getFechaEnvio() { return fechaEnvio; }
    public void setFechaEnvio(Date v) { this.fechaEnvio = v; }
    public Date getFechaAtencion() { return fechaAtencion; }
    public void setFechaAtencion(Date v) { this.fechaAtencion = v; }
    public Date getFechaEntrega() { return fechaEntrega; }
    public void setFechaEntrega(Date v) { this.fechaEntrega = v; }
    public Date getFechaPrimeraCuota() { return fechaPrimeraCuota; }
    public void setFechaPrimeraCuota(Date v) { this.fechaPrimeraCuota = v; }
    public Date getFechaAnulacion() { return fechaAnulacion; }
    public void setFechaAnulacion(Date v) { this.fechaAnulacion = v; }
    public Date getFechaAcreditacion() { return fechaAcreditacion; }
    public void setFechaAcreditacion(Date v) { this.fechaAcreditacion = v; }
    public String getNombreUsuario() { return nombreUsuario; }
    public void setNombreUsuario(String v) { this.nombreUsuario = v; }
    public Double getTotal() { return total; }
    public void setTotal(Double v) { this.total = v; }
    public BigDecimal getValorCuota() { return valorCuota; }
    public void setValorCuota(BigDecimal v) { this.valorCuota = v; }
    public BigDecimal getTasaInteres() { return tasaInteres; }
    public void setTasaInteres(BigDecimal v) { this.tasaInteres = v; }
    public BigDecimal getValorEncaje() { return valorEncaje; }
    public void setValorEncaje(BigDecimal v) { this.valorEncaje = v; }
    public Long getCodigoEstadoCelular() { return codigoEstadoCelular; }
    public void setCodigoEstadoCelular(Long v) { this.codigoEstadoCelular = v; }
    public String getUsuarioAtiende() { return usuarioAtiende; }
    public void setUsuarioAtiende(String v) { this.usuarioAtiende = v; }
    public Long getTipoSolicitud() { return tipoSolicitud; }
    public void setTipoSolicitud(Long v) { this.tipoSolicitud = v; }
    public String getComentarioTramite() { return comentarioTramite; }
    public void setComentarioTramite(String v) { this.comentarioTramite = v; }
    public String getNumeroTarjeta() { return numeroTarjeta; }
    public void setNumeroTarjeta(String v) { this.numeroTarjeta = v; }
    public String getAcumulaDecimoTercero() { return acumulaDecimoTercero; }
    public void setAcumulaDecimoTercero(String v) { this.acumulaDecimoTercero = v; }
    public String getAcumulaDecimoCuarto() { return acumulaDecimoCuarto; }
    public void setAcumulaDecimoCuarto(String v) { this.acumulaDecimoCuarto = v; }
    public String getNuevoAportante() { return nuevoAportante; }
    public void setNuevoAportante(String v) { this.nuevoAportante = v; }
    public String getNotificacion() { return notificacion; }
    public void setNotificacion(String v) { this.notificacion = v; }
    public String getTerminosCondiciones() { return terminosCondiciones; }
    public void setTerminosCondiciones(String v) { this.terminosCondiciones = v; }
}
