package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;
import java.math.BigDecimal;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
@Table(name="WF_PLANTILLAS_DETALLE")
public class WfPlantillasDetalleEntity implements Serializable {
    @EmbeddedId
    private WfPlantillasDetallePK id = new WfPlantillasDetallePK();

    @Column(name="CANTIDAD_MAXIMA", nullable=false, precision=7)
    private int cantidadMaxima;

    @Column(name="CODIGO_ITEM", nullable=false, precision=12)
    private long codigoItem;

    @Column(name="CODIGO_ITEM_BAZAR", nullable=false, precision=12)
    private long codigoItemBazar;

    @Column(name="CODIGO_COLOR", precision=12)
    private Long codigoColor;

    @Column(name="PORCENTAJE_COLABORADOR", nullable=false, precision=6, scale=2)
    private BigDecimal porcentajeColaborador;

    @Column(name="PORCENTAJE_EMPRESA", nullable=false, precision=6, scale=2)
    private BigDecimal porcentajeEmpresa;

    @Column(name="VALOR_REFERENCIAL", nullable=true, precision=8, scale=2)
    private BigDecimal valorReferencial;

    //bi-directional many-to-one association to WfItems
    @ManyToOne
    @JoinColumn(name="CODIGO_ITEM", nullable=false, insertable=false, updatable=false)
    private WfItemsEntity wfItems;


    //bi-directional many-to-one association to WfPlantillas
//    @ManyToOne
//    @JoinColumn(name="CODIGO_PLANTILLA", nullable=false, insertable=false, updatable=false)
//    private WfPlantillasEntity wfPlantillas;
}
