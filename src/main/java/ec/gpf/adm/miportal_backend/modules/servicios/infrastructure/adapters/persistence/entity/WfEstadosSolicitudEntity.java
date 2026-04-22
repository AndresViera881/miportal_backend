package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name="WF_ESTADOS_SOLICITUD")
public class WfEstadosSolicitudEntity {
    private static final long serialVersionUID = 1L;

    @Id
    @SequenceGenerator(name="WfEsdSeq", sequenceName="WF_ESD_SEQ",allocationSize=1)
    @GeneratedValue(generator="WfEsdSeq")
    @Column(name="CODIGO", updatable=false, unique=true, nullable=false, precision=12)
    private long codigo;

    @Column(name="DESCRIPCION", nullable=false, length=30)
    private String descripcion;
}
