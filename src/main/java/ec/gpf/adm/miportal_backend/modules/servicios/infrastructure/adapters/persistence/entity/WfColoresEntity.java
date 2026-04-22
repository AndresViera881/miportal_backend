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
@Table(name="WF_COLORES")
public class WfColoresEntity implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @SequenceGenerator(name="WfClrSeq", sequenceName="WF_CLR_SEQ",allocationSize=1)
    @GeneratedValue(generator="WfClrSeq")
    @Column(name="CODIGO", unique=true, nullable=false, precision=12)
    private long codigo;

    @Column(name="DESCRIPCION", nullable=false, length=120)
    private String descripcion;

    @Column(name="ACTIVO", nullable=false, length=120)
    private String activo;
}
