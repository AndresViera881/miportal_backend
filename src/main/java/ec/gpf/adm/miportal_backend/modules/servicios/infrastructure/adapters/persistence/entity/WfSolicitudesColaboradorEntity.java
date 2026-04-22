package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name="WF_SOLICITUDES_COLABORADOR")
public class WfSolicitudesColaboradorEntity implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @SequenceGenerator(name="WfScrSeq", sequenceName="WF_SCR_SEQ",allocationSize = 1)
    @GeneratedValue(generator="WfScrSeq")
    @Column(name="CODIGO", updatable=false, unique=true, nullable=false, precision=12)
    private long codigo;

    @Column(name="CODIGO_EMPRESA", precision=10)
    private long codigoEmpresa;

    @Column(name="CODIGO_EMPLEADO", precision=10)
    private long codigoEmpleado;

    @Column(name="CODIGO_CENTRO_COSTOS", precision=10)
    private Long codigoCentroCostos;

    @Column(name="CODIGO_ESTADO_SOLICITUD", nullable=false, precision=12)
    private long codigoEstadoSolicitud;

    @Column(name="CODIGO_LUGAR_ENTREGA", precision=12)
    private Long codigoLugarEntrega;

    @Column(name="CODIGO_MOTIVO_PRESTAMO", precision=12)
    private Long codigoMotivoPrestamo;

    @Column(name="CODIGO_MOTIVO_SOLICITUD", precision=12)
    private Long codigoMotivoSolicitud;

    @Column(name="CODIGO_PLANTILLA", nullable=false, precision=12)
    private long codigoPlantilla;

    @Column(name="COMENTARIO")
    private String comentario;

    @Column(name="CUOTA_MAXIMA", nullable=false, precision=7)
    private int cuotaMaxima;

    @Column(name="CUOTA_SOLICITADA", nullable=false, precision=7)
    private int cuotaSolicitada;

    @Column(name="IMPRESO", nullable=false, length=1)
    private String impreso;

    @Column(name="FECHA_SOLICITUD", nullable=false)
    private Date fechaSolicitud;
    @PrePersist
    public void prePersist() {
        this.fechaSolicitud = new Date();
    }

    @Column(name="FECHA_ENVIO")
    private Date fechaEnvio;

    @Column(name="FECHA_ATENCION")
    private Date fechaAtencion;

    @Column(name="FECHA_ENTREGA")
    private Date fechaEntrega;

    @Column(name="FECHA_PRIMERA_CUOTA")
    private Date fechaPrimeraCuota;

    @Column(name="FECHA_ANULACION")
    private Date fechaAnulacion;

    @Column(name="FECHA_ACREDITACION")
    private Date fechaAcreditacion;

    @Column(name="NOMBRE_USUARIO", nullable=false, length=30)
    private String nombreUsuario;

    @Column(name="TOTAL", nullable=false, precision=12)
    private Double total;

    @Column(name="VALOR_CUOTA", nullable=false, precision=12,scale=2)
    private BigDecimal valorCuota;

    @Column(name="TASA_INTERES", nullable=true, precision=6,scale=2)
    private BigDecimal tasaInteres;

    @Column(name="VALOR_ENCAJE", nullable=true, precision=12,scale=2)
    private BigDecimal valorEncaje;

    @Column(name="CODIGO_ESTADO_CELULAR", precision=12)
    private Long codigoEstadoCelular;

    @Column(name="USUARIO_ATIENDE", length=30)
    private String usuarioAtiende;

    @Column(name="TIPO_SOLICITUD", precision=12)
    private Long tipoSolicitud;

    @Column(name="COMENTARIO_TRAMITE")
    private String comentarioTramite;

    @Column(name="NUMERO_TARJETA")
    private String numeroTarjeta;

    @Column(name="ACUMULA_DECIMO_TERCERO")
    private String acumulaDecimoTercero;

    @Column(name="ACUMULA_DECIMO_CUARTO")
    private String acumulaDecimoCuarto;

    @Column(name="NUEVO_APORTANTE")
    private String nuevoAportante;

    @Column(name="NOTIFICACION")
    private String notificacion;

    @Column(name="TERMINOS_CONDICIONES")
    private String terminosCondiciones;
}
