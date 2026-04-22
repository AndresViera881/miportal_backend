package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.entity;

import ec.gpf.adm.miportal_backend.modules.ab.infrastructure.adapters.persistence.adapter.jpa.entity.AbPersonaEntity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.Formula;

import java.io.Serializable;
import java.util.Date;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
@Table(name="WF_REGISTROS_FIDEICOMISO")
public class WfRegistrosFideicomisoEntity implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Column(name="CODIGO_PERSONA", updatable=false, unique=true, nullable=false, precision=12)
    private long codigoPersona;

    @Column(name="ACTIVO", nullable=false, length=1)
    private String activo;

    @Column(name="FECHA_INGRESO")
    private Date fechaIngreso;

    @Column(name="FECHA_SALIDA")
    private Date fechaSalida;

    @Column(name="VALOR_ACTUAL_AHORRO", precision=12)
    private Double valorActualAhorro;

    @Column(name="SALDO_INICIAL", precision=12)
    private Double saldoInicial;

    @Column(name="TRANSFIERE_FONDOS", nullable=false, length=1)
    private String transfiereFondos;

    @Column(name="CAPITAL_AHORRADO", precision=12)
    private Double capitalAhorrado;

    @Column(name="INTERES_AHORRADO", precision=12)
    private Double interesAhorrado;

    @Formula(value="capital_ahorrado + interes_ahorrado")
    private Double totalAhorrado;

    @Column(name="FECHA_ACTUALIZACION_AHORRO", nullable=true)
    private Date fechaActualizacionAhorro;

    @Column(name="SALDO_PRESTAMO_ACTUAL", precision=12)
    private Double saldoPrestamoActual;

    @Column(name="FECHA_ACTUALIZACION_PRESTAMO", nullable=true)
    private Date fechaActualizacionPrestamo;

    @Column(name="CALIFICACION_RIESGO", length=24)
    private String calificacionRiesgo;

    @Column(name="OBSERVACION_CALIFICACION", length=4000)
    private String observacionCalificacion;

    @OneToOne
    @JoinColumn(name="CODIGO_PERSONA", referencedColumnName="CODIGO", insertable=false, updatable=false)
    private AbPersonaEntity abPersonas;
}
