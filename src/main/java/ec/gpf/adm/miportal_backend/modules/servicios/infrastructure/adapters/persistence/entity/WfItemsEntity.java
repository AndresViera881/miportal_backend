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
@Table(name="WF_ITEMS")
public class WfItemsEntity implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @SequenceGenerator(name="WfItmSeq", sequenceName="WF_ITM_SEQ",allocationSize = 1)
    @GeneratedValue(generator="WfItmSeq")
    @Column(name="CODIGO", updatable=false, unique=true, nullable=false, precision=12)
    private long codigo;

    @Column(name="DESCRIPCION", nullable=false, length=120)
    private String descripcion;

    @Column(name="GENERO", length=1)
    private String genero;

    @Column(name="CODIGO_PROCESO", nullable=false, precision=12)
    private long codigoProceso;

    @Column(name="CODIGO_PROVEEDOR", nullable=false, precision=12)
    private long codigoProveedor;

    @Column(name="PRECIO", nullable=false, precision=12)
    private Double precio;

    @Column(name="NO_DISPONIBLE", nullable=false, length=1)
    private String noDisponible;

    @Column(name="TIPO", nullable=false, precision=12)
    private Long tipo;

    @Column(name="ACTIVO", nullable=false, precision=12)
    private String activo;

    @Lob
    @Column(name = "IMAGEN")
    private byte[] imagen;

    @Transient
    private String base64;

    @ManyToOne
    @JoinColumn(name="CODIGO_PROVEEDOR", insertable=false, updatable=false)
    private WfProveedoresGPFentity wfProveedoresGPF;
}
