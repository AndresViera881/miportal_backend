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
@Table(name="WF_CELULARES")
public class WfCelularesEntity implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @SequenceGenerator(name="WfCerSeq", sequenceName="WF_CER_SEQ" ,allocationSize = 1)
    @GeneratedValue(generator="WfCerSeq")
    @Column(name="CODIGO", updatable=false, unique=true, nullable=false, precision=12)
    private Long codigo;

    @Column(name="DESCRIPCION", nullable=false, length=80)
    private String descripcion;

    @Column(name="ACTIVO", nullable=false, length=80)
    private String activo;

    @Lob
    @Column(name = "IMAGEN")
    private byte[] imagen;
}
