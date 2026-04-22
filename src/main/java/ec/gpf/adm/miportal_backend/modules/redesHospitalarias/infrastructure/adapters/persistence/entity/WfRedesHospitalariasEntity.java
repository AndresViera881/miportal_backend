package ec.gpf.adm.miportal_backend.modules.redesHospitalarias.infrastructure.adapters.persistence.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;
import java.util.Date;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name="WF_REDES_HOSPITALARIAS")
public class WfRedesHospitalariasEntity implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @SequenceGenerator(name="WfRhSeq", sequenceName="WF_RH_SEQ",allocationSize = 1)
    @GeneratedValue(generator="WfRhSeq")
    @Column(name="CODIGO", updatable=false, unique=true, nullable=false, precision=12)
    private Long codigo;

    @Column(name="CODIGO_PROVEEDOR", precision=10)
    private Long codigoProveedor;

    @Column(name="CODIGO_CLASIFICACION", precision=10)
    private Long codigoClasificacion;

    @Column(name="CODIGO_TIPO", precision=10)
    private Long codigoTipo;

    @Column(name="CODIGO_PROVINCIA", nullable=false, precision=12)
    private Long codigoProvincia;

    @Column(name="CIUDAD")
    private String ciudad;

    @Column(name="NOMBRE")
    private String nombre;

    @Column(name="DIRECCION")
    private String direccion;

    @Column(name="TELEFONO")
    private String telefono;

    @Column(name="ACTIVO")
    private String activo;

    @Column(name="USUARIO_ACTUALIZACION")
    private String usuarioActualizacion;

    @Column(name="FECHA_ACTUALIZACION")
    private Date fechaActualizacion;

    @PrePersist
    public void prePersist() {
        this.fechaActualizacion = new Date();
    }
}
