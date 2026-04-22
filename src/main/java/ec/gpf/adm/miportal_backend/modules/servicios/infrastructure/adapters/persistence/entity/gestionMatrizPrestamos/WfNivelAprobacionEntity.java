package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.entity.gestionMatrizPrestamos;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;
import java.util.Date;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name="WF_NIVELES_APROBACION")
public class WfNivelAprobacionEntity implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @SequenceGenerator(name="WfNaSeq", sequenceName="WF_NA_SEQ",allocationSize = 1)
    @GeneratedValue(generator="WfNaSeq")
    @Column(name="CODIGO", updatable=false, unique=true, nullable=false, precision=12)
    private Long codigo;

    @Column(name="DESCRIPCION")
    private String descripcion;

    @Column(name="ACTIVO")
    private String activo;

    @Column(name="USUARIO_ACTUALIZACION")
    private String usuarioActualizacion;

    @Column(name="FECHA_ACTUALIZACION")
    private Date fechaActualizacion;

    @PrePersist
    public void prePersist() {
        this.fechaActualizacion = new Date();
    }
}
