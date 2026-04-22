package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
@Table(name="WF_ESTADOS_PLANTILLA")
public class WfEstadosPlantilla implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @SequenceGenerator(name="WfEplSeq", sequenceName="WF_EPL_SEQ",allocationSize = 1)
    @GeneratedValue(generator="WfEplSeq")
    @Column(name="CODIGO", unique=true, nullable=false, precision=12)
    private long codigo;

    @Column(name="DESCRIPCION", nullable=false, length=120)
    private String descripcion;
}
