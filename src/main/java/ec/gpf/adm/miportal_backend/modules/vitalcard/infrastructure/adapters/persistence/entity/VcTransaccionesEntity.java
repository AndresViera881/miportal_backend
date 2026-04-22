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
@Table(name="VC_TRANSACCIONES")
public class VcTransaccionesEntity implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @Column(name="CODIGO", unique=true, nullable=false, precision=12)
    private BigDecimal codigo;

    @Column(name="CAMPO_FECHA1")
    private Date campoFecha1;

    @Column(name="CAMPO_FECHA2")
    private Date campoFecha2;

    @Column(name="CAMPO_NUM1", precision=5)
    private BigDecimal campoNum1;

    @Column(name="CAMPO_NUM2", precision=15, scale=4)
    private BigDecimal campoNum2;

    @Column(name="CAMPO_VARC1", length=30)
    private String campoVarc1;

    @Column(name="CAMPO_VARC2", length=30)
    private String campoVarc2;

    @Column(name="CENTRO_COSTOS_VITALCARD", nullable=false, precision=12)
    private long centroCostosVitalcard;

    @Column(name="CUOTA_ACTUAL", precision=5)
    private BigDecimal cuotaActual;

    @Column(name="DOCUMENTO", length=20)
    private String documento;

    @Column(name="DOMICILIO", length=1)
    private String domicilio;

    @Column(name="FARMACIA", precision=12)
    private BigDecimal farmacia;

    @Column(name="FECHA_FACTURA")
    private Date fechaFactura;

    @Column(name="FECHA_TRANSACCION", nullable=false)
    private Date fechaTransaccion;

    @Column(name="FORMA_PAGO", length=3)
    private String formaPago;

    @Column(name="INTERES_DOCUMENTO", precision=8, scale=4)
    private BigDecimal interesDocumento;

    @Column(name="LLEVADO", length=1)
    private String llevado;

    @Column(name="NOTA_AJUSTE", length=3)
    private String notaAjuste;

    @Column(name="NUMERO_FACTURA", length=20)
    private String numeroFactura;

    @Column(name="NUMERO_PLAZOS", precision=3)
    private BigDecimal numeroPlazos;

    @Column(name="NUMERO_TARJETA", nullable=false, length=20)
    private String numeroTarjeta;

    @Column(name="PENDIENTE", length=1)
    private String pendiente;

    @Column(name="PROTESTADO", length=1)
    private String protestado;

    @Column(name="SALDO", precision=15, scale=4)
    private BigDecimal saldo;

    @Column(name="SALDO_INTERES", precision=15, scale=4)
    private BigDecimal saldoInteres;

    @Column(name="TIPO_CREDITO", length=3)
    private String tipoCredito;

    @Column(name="USUARIO", length=30)
    private String usuario;

    @Column(name="VALOR", precision=15, scale=4)
    private BigDecimal valor;

    @Column(name="VALOR_CUOTA", precision=15, scale=4)
    private BigDecimal valorCuota;

    @Column(name="VALOR_INTERES", precision=15, scale=4)
    private BigDecimal valorInteres;

    @Column(name="VALOR_IVA", precision=15, scale=4)
    private BigDecimal valorIva;

    @Column(name="VALOR_PROTESTO", precision=15, scale=4)
    private BigDecimal valorProtesto;

    @Column(name="CLASIFICACION_MOVIMIENTO", nullable=false, length=3)
    private String clasificacionMovimiento;

    @Column(name="TIPO_MOVIMIENTO", nullable=false, length=3)
    private String tipoMovimiento;

}
