package ec.gpf.adm.miportal_backend.modules.seguridad.infrastructure.adapters.persistence.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "WF_APLICACIONES")
public class WfAplicacionesEntity {
    @Id
    @Column(name = "CODIGO", nullable = false, length=3)
    private String codigo;

    @Column(name = "DESCRIPCION", nullable = false, length=80)
    private String descripcion;

    @Column(name = "EJECUTABLE", nullable = false, length=1)
    private String ejecutable;

    @Column(name = "URL", length=120)
    private String url;

    @Column(name = "SISTEMA", length=20)
    private String sistema;

    @Transient
    private List<WfOpcionesMenuEntity> menus;
}
