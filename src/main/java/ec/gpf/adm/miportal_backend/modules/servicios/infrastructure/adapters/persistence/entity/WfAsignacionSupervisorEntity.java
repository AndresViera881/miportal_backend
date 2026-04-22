package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.entity;

import jakarta.persistence.*;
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
@Table(name = "WF_ASIGNACION_SUPERVISOR")
public class WfAsignacionSupervisorEntity implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @SequenceGenerator(name="WfAtsSeq", sequenceName="WF_ATS_SEQ",allocationSize=1)
    @GeneratedValue(generator="WfAtsSeq")
    @Column(name="CODIGO", unique=true, nullable=false, precision=12)
    private Long codigo;

    @Column(name="SUPERVISOR_ACTUAL")
    private String supervisorActual;

    @Column(name="SUPERVISOR_TEMPORAL")
    private String supervisorTemporal;

    @Column(name="MOTIVO")
    private String motivo;

    @Column(name="ACTIVO")
    private String activo;

    @Column(name="FECHA_ASIGNACION")
    private Date fechaAsignacion;

    @PrePersist
    public void prePersist() {
        this.fechaAsignacion = new Date();
    }

    @Column(name="FECHA_FINALIZACION")
    private Date fechaFinalizacion;

    @Column(name="ASIGNADOR")
    private String asignador;
}
