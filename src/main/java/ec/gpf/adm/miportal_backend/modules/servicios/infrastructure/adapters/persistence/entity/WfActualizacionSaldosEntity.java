package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.entity;

import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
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
@Table(name="WF_ACTUALIZACION_SALDOS")
public class WfActualizacionSaldosEntity implements Serializable {
    private static final long serialVersionUID = 1L;

    @EmbeddedId
    private WfActualizacionSaldosPKEntity id = new WfActualizacionSaldosPKEntity();

    @Column(name = "AHORRO_SIN_INTERES", nullable = false)
    private BigDecimal ahorroSinInteres;

    @Column(name = "AHORRO_CON_INTERES", nullable = false)
    private BigDecimal ahorroConInteres;

    @Column(name = "CUOTA_AHORRO_MENSUAL", nullable = false)
    private BigDecimal cuotaAhorroMensual;

    @Column(name = "IDENTIFICACION")
    private String identificacion;

    @Column(name = "INTERES")
    private BigDecimal interes;

    @Column(name = "SALDO_PRESTAMO", nullable = false)
    private BigDecimal saldoPrestamo;

    @Column(name = "FECHA")
    private Date fecha;

    @Column(name = "NOMBRE_USUARIO")
    private String nombreUsuario;

    @Column(name = "CODIGO_PERSONA")
    private Long codigoPersona;
}
