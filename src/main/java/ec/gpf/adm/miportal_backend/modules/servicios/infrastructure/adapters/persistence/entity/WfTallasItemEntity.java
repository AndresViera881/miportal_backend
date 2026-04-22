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
@Table(name="WF_TALlAS_ITEM")
public class WfTallasItemEntity implements Serializable {
    private static final long serialVersionUID = 1L;

    @EmbeddedId
    private WfTallasItemPK id = new WfTallasItemPK();

    @Column(name="PRECIO", nullable=false, precision=12)
    private Double precio;

    @Column(name="NO_DISPONIBLE", nullable=false, length=1)
    private String noDisponible;


    @Column(name="CODIGO_JDE")
    private String codigoJde;

    @ManyToOne
    @JoinColumn(name="CODIGO_TALLA", nullable=false, insertable=false, updatable=false)
    private WfTallasEntity wfTallas;
}
