package ec.gpf.adm.miportal_backend.modules.redesHospitalarias.infrastructure.adapters.persistence.entity;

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
@Table(name="WF_TIPOS_CENTROS_SALUD")
public class WfTipoCentrosSaludEntity implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @SequenceGenerator(name="WfTcsSeq", sequenceName="WF_TCS_SEQ",allocationSize = 1)
    @GeneratedValue(generator="WfTcsSeq")
    @Column(name="CODIGO", updatable=false, unique=true, nullable=false, precision=12)
    private Long codigo;

    @Column(name="NOMBRE")
    private String nombre;

    @Column(name="COMENTARIO")
    private String comentario;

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
