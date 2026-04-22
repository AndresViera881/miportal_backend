package ec.gpf.adm.miportal_backend.modules.seguridad.infrastructure.adapters.persistence.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "WF_ROLES")
public class WfRolesEntity {
    @Id
    @Column(name = "CODIGO", unique=true, nullable = false)
    private int codigo;

    @Column(name = "DESCRIPCION", nullable = false)
    private String descripcion;
}
