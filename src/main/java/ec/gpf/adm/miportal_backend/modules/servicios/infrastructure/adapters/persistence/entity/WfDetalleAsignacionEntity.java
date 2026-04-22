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
@Table(name = "WF_DETALLE_ASIGNACION")
public class WfDetalleAsignacionEntity implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @SequenceGenerator(name="WfAtsdSeq", sequenceName="WF_ATSD_SEQ",allocationSize=1)
    @GeneratedValue(generator="WfAtsdSeq")
    @Column(name="CODIGO", unique=true, nullable=false, precision=12)
    private Long codigo;

    @Column(name="CODIGO_ASIGNACION")
    private Long codigoAsignacion;

    @Column(name="IDENTIFICACION")
    private String identificacion;
}
