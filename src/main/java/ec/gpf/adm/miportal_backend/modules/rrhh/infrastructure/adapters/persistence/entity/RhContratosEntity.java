package ec.gpf.adm.miportal_backend.modules.rrhh.infrastructure.adapters.persistence.entity;

import ec.gpf.adm.miportal_backend.modules.administracion.infrastructure.adapters.persistence.entity.AdEmpresasEntity;
import jakarta.persistence.*;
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
@Table(name="RH_CONTRATOS")
public class RhContratosEntity implements Serializable {
    private static final long serialVersionUID = 1L;

    @EmbeddedId
    private RhContratosPKEntity id = new RhContratosPKEntity();

    @Column(name="BANCO", precision=4)
    private BigDecimal banco;

    @Column(name="CARGO", nullable=false, precision=10)
    private long cargo;

    @Column(name="CENTRO_COSTO", nullable=false, precision=10)
    private long centroCosto;

    @Column(name="CENTRO_COSTO_NOMINA", nullable=false, precision=10)
    private long centroCostoNomina;

    @Column(name="CLASE", nullable=false, precision=5)
    private long clase;

    @Column(name="CREDITO", length=1)
    private String credito;

    @Column(name="CUENTA", precision=15)
    private BigDecimal cuenta;

    @Column(name="ESTADO", nullable=false, length=1)
    private String estado;

    @Column(name="FECHA_INGRESO", nullable=false)
    private Date fechaIngreso;

    @Column(name="FECHA_SALIDA")
    private Date fechaSalida;

    @Column(name="HORARIO", length=1)
    private String horario;

    @Column(name="MOTIVO_SALIDA", length=2000)
    private String motivoSalida;

    @Column(name="SUBCARGO", nullable=false, precision=5)
    private long subcargo;

    @Column(name="SUELDO", precision=10, scale=2)
    private Long sueldo;

    @Column(name="TIPO_SALIDA", length=2)
    private String tipoSalida;

    @Column(name="TRANSPORTE", precision=2)
    private Long transporte;

    @Column(name="UBICACION", nullable=false, precision=5)
    private long ubicacion;

    @Column(name="VALES", nullable=false, precision=10)
    private long vales;

    //bi-directional many-to-one association to AdEmpresas
    @ManyToOne
    @JoinColumn(name="EMPRESA", nullable=false, insertable=false, updatable=false)
    private AdEmpresasEntity adEmpresas;

    //bi-directional many-to-one association to RhEmpleados
    @ManyToOne
    @JoinColumn(name="EMPLEADO", nullable=false, insertable=false, updatable=false)
    private RhEmpleadosEntity rhEmpleados;
}
