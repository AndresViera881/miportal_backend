package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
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
@Table(name="WF_REGISTROS_PLAN_DENTAL")
public class WfRegistrosPlanDentalEntity implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Column(name="CODIGO_PERSONA", updatable=false, nullable=false, precision=12)
    private Long codigoPersona;

    @Column(name="CODIGO_TIPO_PLAN", nullable=false, precision=12)
    private Long codigoTipoPlan;

    @Column(name="FECHA_INICIO")
    private Date fechaInicio;

    @Column(name="FECHA_FIN")
    private Date fechaFin;

    @Column(name="FECHA_ACTUALIZACION")
    private Date fechaActualizacion;

    @Column(name="VALOR_ACTUAL", precision=12)
    private Double valorActual;

    @Column(name="ESTADO", nullable=false, length=1)
    private String estado;
}
