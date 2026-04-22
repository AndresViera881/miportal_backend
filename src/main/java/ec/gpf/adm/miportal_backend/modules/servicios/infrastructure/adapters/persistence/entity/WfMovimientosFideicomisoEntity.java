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
import java.util.Date;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
@Table(name="WF_MOVIMIENTOS_FIDEICOMISO")
public class WfMovimientosFideicomisoEntity implements Serializable {
    private static final long serialVersionUID = 1L;

    @EmbeddedId
    private WfMovimientosFideicomisoPK id = new WfMovimientosFideicomisoPK();

    @Column(name="TIPO_MOVIMIENTO", nullable=false, length=3)
    private String tipoMovimiento;

    @Column(name="VALOR", precision=12)
    private Double valor;

    @Column(name="INTERES", precision=12)
    private Double interes;

    @Column(name="SALDO", precision=12)
    private Double saldo;

    @Column(name="PRESTAMO", precision=12)
    private Double prestamo;

    @Column(name="FECHA_MOVIMIENTO")
    private Date fechaMovimiento;

    @Column(name="NOMBRE_USUARIO", nullable=false, length=30)
    private String nombreUsuario;
}
