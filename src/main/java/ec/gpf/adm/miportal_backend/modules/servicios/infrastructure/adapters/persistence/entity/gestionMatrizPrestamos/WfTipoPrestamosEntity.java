package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.entity.gestionMatrizPrestamos;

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
@Table(name="WF_TIPOS_PRESTAMOS")
public class WfTipoPrestamosEntity implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @SequenceGenerator(name="WfTpfSeq", sequenceName="WF_TPF_SEQ",allocationSize = 1)
    @GeneratedValue(generator="WfTpfSeq")
    @Column(name="CODIGO", updatable=false, unique=true, nullable=false, precision=12)
    private Long codigo;

    @Column(name="CODIGO_PRODUCTO")
    private Long codigoProducto;

    @Column(name="CODIGO_NIVEL_FEMSA")
    private Long codigoNivelFemsa;

    @Column(name="CODIGOS_NIVEL_APROBACION")
    private String codigosNivelAprobacion;

    @Column(name="ENCAJE", precision=2)
    private Double encaje;

    @Column(name="MONTO_MAX", precision=12)
    private Double montoMax;

    @Column(name="MONTO_MIN", precision=12)
    private Double montoMin;

    @Column(name="PLAZO_MAX", precision=2)
    private Double plazoMax;

    @Column(name="PLAZO_MIN", precision=2)
    private Double plazoMin;

    @Column(name="TASA_NOMINAL", precision=2)
    private Double tasaNominal;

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
