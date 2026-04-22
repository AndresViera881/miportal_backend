package ec.gpf.adm.miportal_backend.modules.vitalcard.infrastructure.adapters.persistence.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
@Table(name="VC_TARJETAS")
public class VcTarjetasEntity implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Column(name="NUMERO_TARJETA", unique=true, nullable=false, length=20)
    private String numeroTarjeta;

    @Column(name="SALDO_CUPO", precision=15)
    private BigDecimal saldoCupo;

    @Column(name="PORCENTAJE_SOBREGIRO", precision=6)
    private BigDecimal porcentajeSobregiro;

    @Column(name="FECHA_CADUCIDAD_PLASTICO")
    private Date fechaCaducidadPlastico;

    @Column(name="PAGOS", precision=15)
    private BigDecimal pagos;

    @Column(name="SALDO_CONSUMOS", precision=15)
    private Long saldoConsumos;

    @Column(name="CUPO", nullable=false, precision=15)
    private Double cupo;

    @Column(name="FECHA_RETIRO")
    private Date fechaRetiro;

    @Column(name="FECHA_RENOVACION")
    private Date fechaRenovacion;

    @Column(name="ESTADO_CUENTA", length=1)
    private String estadoCuenta;

    @Column(name="FECHA_PERDIDA")
    private Date fechaPerdida;

    @Column(name="SALDO_FAVOR", precision=15)
    private Long saldoFavor;

    @Column(name="FECHA_CADUCIDAD")
    private Date fechaCaducidad;

    @Column(name="DEBITOS", precision=15)
    private Double debitos;

    @Column(name="SALDO_TARJETA", precision=15)
    private Long saldoTarjeta;

    @Column(name="FECHA_INGRESO")
    private Date fechaIngreso;

    @Column(name="MORA_ACUMULADA", precision=15)
    private Long moraAcumulada;

    @Column(name="FECHA_CORTE")
    private Date fechaCorte;

    @Column(name="FECHA_CANCELACION")
    private Date fechaCancelacion;

    @Column(name="FECHA_EMISION")
    private Date fechaEmision;

    @Column(name="INTERES_MORA", precision=15)
    private Long interesMora;

    @Column(name="CREDITOS", precision=15)
    private Long creditos;

    @Column(name="FECHA_PROXIMO_CORTE")
    private Date fechaProximoCorte;

    @Column(name="SALDO_CUENTA", precision=15)
    private Long saldoCuenta;

    @Column(name="FECHA_PAGO")
    private Date fechaPago;

    @Column(name="DUPLICADOS", precision=3)
    private Integer duplicados;

    @Column(name="TIPO_CLIENTE", length=3)
    private String tipoCliente;

    @Column(name="FECHA_VENCIMIENTO")
    private Date fechaVencimiento;

    @Column(name="FECHA_ACTUALIZACION")
    private Date fechaActualizacion;

    @Column(name="CUPO_FARMACIA", precision=15)
    private BigDecimal cupoFarmacia;

    @Column(name="RENOVACIONES", precision=3)
    private Integer renovaciones;

    @Column(name="FECHA_ENVIO")
    private Date fechaEnvio;

    @Column(name="ESTADO_TARJETA", nullable=false, precision=2)
    private Integer estadoTarjeta;

    @Column(name="TARJETA_PRINCIPAL", length=20)
    private String tarjetaPrincipal;

    @Column(name="RADICACION_ADICIONAL", precision=10)
    private BigDecimal radicacionAdicional;

    @Column(name="NUMERO_RADICACION", precision=10)
    private Long numeroRadicacion;

    @Column(name="TARJETA_PERDIDA", length=20)
    private String tarjetaPerdida;

    @Column(name="PRODUCTO_VITALCARD", nullable=false, length=10)
    private String productoVitalcard;

    @Column(name="CODIGO_PERSONA", nullable=false, precision=12)
    private Long codigoPersona;

    @Column(name="CAUSAL_CANCELACION", length=3)
    private String causalCancelacion;

    @Column(name="CORTE", length=2)
    private String corte;

    @Column(name="FECHA_ANULACION")
    private Date fechaAnulacion;

    @Column(name="FECHA_DUPLICADO")
    private Date fechaDuplicado;

    @Column(name="DEBITO_AUTOMATICO", length=1)
    private String debitoAutomatico;

    @Column(name="NUMERO_CUENTA", length=20)
    private String numeroCuenta;

    @Column(name="TIPO_CUENTA", length=20)
    private String tipoCuenta;

    @Column(name="FECHA_REACTIVACION")
    private Date fechaReactivacion;

    @Column(name="BANCO", length=10)
    private String banco;

    @Column(name="CONVENIO", length=10)
    private String convenio;

    @Column(name="CAUSAL_ANULACION", length=3)
    private String causalAnulacion;

    @Column(name="CAUSAL_MODIFICACION_CUPO", length=3)
    private String causalModificacionCupo;

    @Column(name="CAUSAL_REACTIVACION", length=3)
    private String causalReactivacion;

    @Column(name="CENTRO_COSTOS_VITALCARD", nullable=false, precision=12)
    private Long centroCostosVitalcard;

    @Column(name="TARJETA_ORIGEN", nullable=false, length=20)
    private String tarjetaOrigen;

    @Column(name="TARJETA_CANJEADA", length=20)
    private String tarjetaCanjeada;

    @Column(name="DOCUMENTO", length=20)
    private String documento;

    @Column(name="CONTRATO", length=20)
    private String contrato;

    @Column(name="CODIGO_EMPLEADO_EMPRESA", length=20)
    private String codigoEmpleadoEmpresa;

    @Column(name="ACTIVO_FACTURACUENTA", nullable=false, length=20)
    private String activoFacturaCuenta;

    @Column(name="TRA_CORTE", length=2)
    private String traCorte;

    @Column(name="CALIFICACION_CLIENTE", length=5)
    private String calificacionCliente;

    @Column(name="COSTO_TARJETA", precision=15)
    private BigDecimal costoTarjeta;

    @Column(name="COSTO_ESTADO_CUENTA", precision=15)
    private BigDecimal costoEstadoTarjeta;

    @Column(name="IMPRIME_ESTCTA", length=2)
    private String imprimeEstCta;

    @Column(name="CUPO_ROTATIVO", precision=15)
    private Double cupoRotativo;

    @Column(name="CUPO_ACUMULADO", precision=15)
    private BigDecimal cupoAcumulado;

    @Column(name="CALIFICACION_TARJETA", length=3)
    private String calificacionTarjeta;

    @Column(name="CAMPO_NUM1", precision=12)
    private Long campoNum1;

    @Column(name="CAMPO_NUM2", precision=15)
    private Double campoNum2;

    @Column(name="CAMPO_FECHA1")
    private Date campoFecha1;

    @Column(name="CAMPO_FECHA2")
    private Date campoFecha2;

    @Column(name="CAMPO_VARC1", length=30)
    private String campoVarc1;

    @Column(name="CAMPO_VARC2", length=30)
    private String campoVarc2;
}
