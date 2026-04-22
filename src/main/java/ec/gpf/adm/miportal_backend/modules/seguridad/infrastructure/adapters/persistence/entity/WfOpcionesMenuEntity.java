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
@Table(name = "WF_OPCIONES_MENU")
public class WfOpcionesMenuEntity {
    @Id
    @Column(name = "CODIGO", nullable = false)
    private String codigo;

    @Column(name = "CODIGO_PADRE", nullable = true)
    private String codigoPadre;

    @Column(name = "CODIGO_APLICACION", nullable = false)
    private String codigoAplicacion;

    @Column(name = "DESCRIPCION", nullable = false)
    private String descripcion;

    @Column(name = "EJECUTABLE", nullable = false)
    private String ejecutable;

    @Column(name = "URL", nullable = true)
    private String url;

    @Column(name = "ORDEN", nullable = false)
    private int orden;

    @ManyToMany(fetch = FetchType.LAZY,cascade = CascadeType.ALL)
    @JoinTable(name = "WF_OPCIONES_MENU_ROL",
            joinColumns=
            @JoinColumn(name = "CODIGO_OPCION_MENU",referencedColumnName = "CODIGO"),
            inverseJoinColumns=
            @JoinColumn(name = "CODIGO_ROL",referencedColumnName = "CODIGO"))
    private List<WfRolesEntity> roles;

    @OneToMany(mappedBy = "codigoPadre")
    private List<WfOpcionesMenuEntity> opcionesMenu;
}
