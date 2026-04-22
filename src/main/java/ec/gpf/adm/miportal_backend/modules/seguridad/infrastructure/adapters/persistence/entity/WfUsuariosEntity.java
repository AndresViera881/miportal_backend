package ec.gpf.adm.miportal_backend.modules.seguridad.infrastructure.adapters.persistence.entity;

import ec.gpf.adm.miportal_backend.modules.ab.infrastructure.adapters.persistence.adapter.jpa.entity.AbPersonaEntity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Date;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "WF_USUARIOS")
public class WfUsuariosEntity {
    @Id
    @Column(name = "NOMBRE_USUARIO", nullable = false)
    private String nombreUsuario;

    @Column(name = "CODIGO_PERSONA", nullable = false)
    private long codigoPersona;

    @Column(name = "FECHA_CREACION", nullable = false)
    private Date fechaCreacion;

    @Column(name = "ACTIVO", nullable = false)
    private String activo;

    @Column(name = "EMAIL", nullable = true)
    private String email;

    @ManyToOne
    @JoinColumn(name="CODIGO_PERSONA", insertable=false, updatable=false)
    private AbPersonaEntity abPersonas;
}
