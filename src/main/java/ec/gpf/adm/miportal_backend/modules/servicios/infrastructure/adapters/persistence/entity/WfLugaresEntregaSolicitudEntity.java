package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.entity;

import ec.gpf.adm.miportal_backend.modules.administracion.infrastructure.adapters.persistence.entity.AdSucursalesEntity;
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
@Table(name="WF_LUGARES_ENTREGA_SOLICITUD")
public class WfLugaresEntregaSolicitudEntity implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @SequenceGenerator(name="WfLedSeq", sequenceName="WF_LED_SEQ",allocationSize = 1)
    @GeneratedValue(generator="WfLedSeq")
    @Column(name="CODIGO", updatable=false, unique=true, nullable=false, precision=12)
    private long codigo;

    @Column(name="CODIGO_PROCESO", updatable=false, nullable=false, precision=12)
    private long codigoProceso;

    @Column(name="DESCRIPCION", nullable=false, length=30)
    private String descripcion;

    @Column(name="CODIGO_SUCURSAL", precision=12)
    private long codigoSucursal;

    @Column(name="DIRECCION", length=120)
    private String direccion;

    @Column(name="REFERENCIA", length=120)
    private String referencia;

    @Column(name="TELEFONO", length=120)
    private String telefono;

    @Column(name="ACTIVO", nullable=false, length=1)
    private String activo;

    @ManyToOne
    @JoinColumn(name="CODIGO_SUCURSAL", referencedColumnName="CODIGO", nullable=false, insertable=false, updatable=false)
    private AdSucursalesEntity adSucursales;
}
