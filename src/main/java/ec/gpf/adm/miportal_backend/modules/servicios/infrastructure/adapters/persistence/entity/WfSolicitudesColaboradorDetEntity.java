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
@Table(name="WF_SOLICITUDES_COLABORADOR_DET")
public class WfSolicitudesColaboradorDetEntity implements Serializable {
    @EmbeddedId
    private WfSolicitudesColaboradoresDetPK id = new WfSolicitudesColaboradoresDetPK();
    @Column(name="CANTIDAD_MAXIMA", nullable=false, precision=7)
    private int cantidadMaxima;

    @Column(name="CANTIDAD_SOLICITADA", nullable=false, precision=7)
    private int cantidadSolicitada;

    @Column(name="CODIGO_ITEM", nullable=false, precision=12)
    private long codigoItem;

    @Column(name="CODIGO_ITEM_BAZAR", nullable=false, precision=12)
    private long codigoItemBazar;

    @Column(name="CODIGO_TALLA",nullable=true, precision=12)
    private Long codigoTalla;

    @Column(name="CODIGO_CELULAR", precision=12)
    private Long codigoCelular;

    @Column(name="CODIGO_CABECERA", precision=12)
    private Long codigoCabecera;

    @Column(name="CODIGO_COLOR", precision=12)
    private Long codigoColor;

    @Column(name="EQUIPO_INCLUIDO", nullable=false, length=1)
    private String equipoIncluido;

    @Column(name="NOTA", length=120)
    private String nota;

    @Column(name="PORCENTAJE_COLABORADOR", nullable=false, precision=6, scale=2)
    private BigDecimal porcentajeColaborador;

    @Column(name="PORCENTAJE_EMPRESA", nullable=false, precision=6, scale=2)
    private BigDecimal porcentajeEmpresa;

    @Column(name="PRECIO_TOTAL", nullable=false, precision=12, scale=2)
    private BigDecimal precioTotal;

    @Column(name="PRECIO_UNITARIO", nullable=false, precision=12, scale=2)
    private BigDecimal precioUnitario;

    @Column(name="SUBSIDIO_TOTAL", nullable=false, precision=12, scale=2)
    private BigDecimal subsidioTotal;

    @Column(name="SUBSIDIO_UNITARIO", nullable=false, precision=12, scale=2)
    private BigDecimal subsidioUnitario;

    @Column(name="VALOR_REFERENCIAL", nullable=true, precision=12, scale=2)
    private BigDecimal valorReferencial;

    @Column(name="TOTAL", nullable=false, precision=12, scale=2)
    private BigDecimal total;

    @Column(name="NUMERO_CELULAR", nullable=true, length=15)
    private String numeroCelular;

    @Column(name="ID_PADRES", nullable=true, length=500)
    private String idPadres;

    @Column(name="NOMBRE_PADRES", nullable=true, length=500)
    private String nombrePadres;

    @ManyToOne
    @JoinColumn(name="CODIGO_ITEM", nullable=false, insertable=false, updatable=false)
    private WfItemsEntity wfItems;

    @Transient
    private String modeloEquipo;
}
