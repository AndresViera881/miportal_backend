package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.rest.dto.request;

import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

@Data
public class SolicitudRequest {
    private long                        codigo;
    private long                        codigoEmpresa;
    private long                        codigoEmpleado;
    private Long                        codigoCentroCostos;
    private long                        codigoEstadoSolicitud;
    private Long                        codigoLugarEntrega;
    private Long                        codigoMotivoPrestamo;
    private Long                        codigoMotivoSolicitud;
    private long                        codigoPlantilla;
    private String                      comentario;
    private String                      notificacion;
    private String                      comentarioTramite;
    private int                         cuotaMaxima;
    private int                         cuotaSolicitada;
    private Date                        fechaAcreditacion;
    private Date fechaAnulacion;
    private Date                        fechaAtencion;
    private Date                        fechaEntrega;
    private Date                        fechaEnvio;
    private Date                        fechaPrimeraCuota;
    private String                      impreso;
    private String                      nombreUsuario;
    private String                      nuevoAportante;
    private String                      numeroTarjeta;
    private BigDecimal                  tasaInteres;
    private Long                        tipoSolicitud;
    private Double                      total;
    private String                      usuarioAtiende;
    private BigDecimal                  valorCuota;
    private BigDecimal valorEncaje;
    private String                      terminosCondiciones;
    private String                      numeroCelular;
    private String                      nuevaLinea;
    private String                      modeloEquipo;
    private Boolean                     esCesionLinea;
    private Boolean                     esCambioLinea;
    private Boolean                     esAdmin;
    private String                      aceptacionCelular;
    private Long                        codigoEstadoCelular;
    private Long                        codigoProveedor;
    private Date                        fechaRenovacion;
    private Long                        codigoProceso;
    private Boolean                     crearRegistroFideicomiso;
    private Boolean                     crearMovimientoRetiro;
    private Boolean                     borrarArchivos;
    private String                      acumulaDecimoTercero;
    private String                      acumulaDecimoCuarto;
    private List<SolicitudDetalleRequest> listaDetalleSolicitud;
    private List<ArchivoSolicitudRequest>  archivosSolicitud;
}
