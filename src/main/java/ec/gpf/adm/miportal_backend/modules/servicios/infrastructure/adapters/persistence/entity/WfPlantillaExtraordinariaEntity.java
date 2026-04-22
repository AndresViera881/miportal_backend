package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;
import java.util.Date;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
@Table(name="WF_PLANTILLA_EXTRAORDINARIA")
public class WfPlantillaExtraordinariaEntity implements Serializable {
    @EmbeddedId
    private WfPlantillaExtraordinariaPK id = new WfPlantillaExtraordinariaPK();

    @Column(name="FECHA_INICIAL", nullable=false)
    private Date fechaInicial;

    @Column(name="CUOTA", nullable=true, precision=12)
    private Double cuota;

    @Column(name="MONTO", nullable=true, precision=12)
    private Double monto;

    @Column(name="PLAZO", nullable=true,precision=12)
    private int plazo;

    @Column(name="INTERES", nullable=true,precision=12)
    private Double interes;

    @Column(name="CODIGO_MOTIVO_PRESTAMO")
    private Long codigoMotivoPrestamo;

    @PrePersist
    public void prePersist() {
        this.fechaInicial = new Date();
    }
    @Transient
    private String identificacion;
}
