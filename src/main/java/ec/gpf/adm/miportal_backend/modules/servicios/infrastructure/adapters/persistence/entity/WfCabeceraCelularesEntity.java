package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.entity;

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
@Table(name="WF_CABECERA_CELULARES")
public class WfCabeceraCelularesEntity {
    private static final long serialVersionUID = 1L;

    @Id
    @SequenceGenerator(name="WfCcrSeq", sequenceName="WF_CCR_SEQ" ,allocationSize = 1)
    @GeneratedValue(generator="WfCcrSeq")
    @Column(name="CODIGO", updatable=false, unique=true, nullable=false, precision=12)
    private long codigo;

    @Temporal( TemporalType.DATE)
    @Column(name="FECHA_INGRESO")
    private Date fechaIngreso;

    @Column(name="MES", nullable=false, precision=2)
    private long mes;

    @Column(name="ANIO", nullable=false, precision=4)
    private long anio;

    @Column(name="NOMBRE_USUARIO", nullable=false, length=30)
    private String nombreUsuario;

    @Column(name="CODIGO_PROVEEDOR", nullable=false, precision=12)
    private long codigoProveedor;

    @ManyToOne
    @JoinColumn(name="CODIGO_PROVEEDOR", referencedColumnName="CODIGO_PERSONA", insertable=false, updatable=false)
    private WfProveedoresGPFentity wfProveedoresGPF;


    @Column(name="NO_DISPONIBLE", nullable=false, length=1)
    private String noDisponible;
}
