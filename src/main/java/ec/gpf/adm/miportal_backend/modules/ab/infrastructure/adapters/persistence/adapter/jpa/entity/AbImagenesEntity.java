package ec.gpf.adm.miportal_backend.modules.ab.infrastructure.adapters.persistence.adapter.jpa.entity;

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
@Table(name="AB_IMAGENES")
public class AbImagenesEntity implements Serializable {
    private static final long serialVersionUID = 1L;

    @EmbeddedId
    private AbImagenesPK id = new AbImagenesPK();

    @Column(nullable=false)
    private byte[] imagen;

    @Column(name="TIPO_IMAGEN", nullable=false, precision=12)
    private long tipoImagen;

    @Column(name="FECHA_CREACION", nullable=true)
    private Date fechaCreacion;

    @Column(name="USUARIO_CREACION", nullable=true)
    private String usuarioCreacion;

    @Column(name="FECHA_ACTUALIZACION", nullable=true)
    private Date fechaActualizacion;

    @Column(name="USUARIO_ACTUALIZACION", nullable=true)
    private String usuarioActualizacion;

    @Column(name="PERSONA_ADICIONAL", nullable=true)
    private Long personaAdicional;

    @Transient
    private String base64;
}
