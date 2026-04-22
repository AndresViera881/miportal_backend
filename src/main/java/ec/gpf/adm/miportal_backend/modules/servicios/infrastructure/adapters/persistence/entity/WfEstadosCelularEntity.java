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
@Table(name="WF_ESTADOS_CELULAR")
public class WfEstadosCelularEntity implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @SequenceGenerator(name="WfEcrSeq", sequenceName="WF_ECR_SEQ" ,allocationSize = 1)
    @GeneratedValue(generator="WfEcrSeq")
    @Column(name="CODIGO", updatable=false, unique=true, nullable=false, precision=12)
    private long codigo;

    @Column(name="DESCRIPCION", nullable=false, length=30)
    private String descripcion;

    @Column(name="ESTADO")
    private String estado;
}
