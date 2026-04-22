package ec.gpf.adm.miportal_backend.modules.administracionHome.infrastructure.adapters.persistence.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Date;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name="WF_SLIDER_HOME")
public class WfSliderHomeEntity {
    private static final long serialVersionUID = 1L;
    @Id
    @SequenceGenerator(name="WfShSeq", sequenceName="WF_SH_SEQ",allocationSize = 1)
    @GeneratedValue(generator="WfShSeq")
    @Column(name="CODIGO", updatable=false, unique=true, nullable=false, precision=12)
    private Long codigo;

    @Column(name="DESCRIPCION")
    private String descripcion;

    @Column(name="ACTIVO")
    private String activo;

    @Lob
    @Column(name = "IMAGEN")
    private byte[] imagen;

    @Transient
    private String base64;

    @Column(name="USUARIO_ACTUALIZACION")
    private String usuarioActualizacion;

    @Column(name="FECHA_ACTUALIZACION")
    private Date fechaActualizacion;

    @PrePersist
    public void prePersist() {
        this.fechaActualizacion = new Date();
    }
}
