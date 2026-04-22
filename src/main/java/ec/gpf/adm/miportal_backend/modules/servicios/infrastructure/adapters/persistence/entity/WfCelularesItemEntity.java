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
@Table(name="WF_CELULARES_ITEM")
public class WfCelularesItemEntity implements Serializable {
    private static final long serialVersionUID = 1L;

    @EmbeddedId
    private WfCelularesItemPk id = new WfCelularesItemPk();

    @Column(name="PRECIO", nullable=false, precision=12)
    private Double precio;

    @Column(name="NO_DISPONIBLE", nullable=false, length=1)
    private String noDisponible;

    //bi-directional many-to-one association to WfItems
    @ManyToOne
    @JoinColumn(name="CODIGO_ITEM", nullable=false, insertable=false, updatable=false)
    private WfItemsEntity wfItems;

    //bi-directional many-to-one association to WfCelulares
    @ManyToOne
    @JoinColumn(name="CODIGO_CELULAR", nullable=false, insertable=false, updatable=false)
    private WfCelularesEntity wfCelulares;

    @ManyToOne
    @JoinColumn(name="CODIGO_CABECERA", nullable=false, insertable=false, updatable=false)
    private WfCabeceraCelularesEntity wfCabeceraCelulares;
}
