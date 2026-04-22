package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Date;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Entity
@Table(name="WF_NUMBERS_RAFFLE")
public class WfNumbersRaffleEntity {
    private static final long serialVersionUID = 1L;

    @Id
    @SequenceGenerator(name = "WfRfnSeq", sequenceName = "WF_RFN_SEQ", allocationSize = 1)
    @GeneratedValue(generator = "WfRfnSeq")
    @Column(name = "CODIGO", updatable = false, unique = true, nullable = false, precision = 12)
    private Long codigo;

    @Column(name = "CODIGO_PERSONA", nullable = false, length = 30)
    private Long codigoPersona;

    @Column(name="CODIGO_SOLICITUD", nullable=false, length=30)
    private Long codigoSolicitud;

    @Column(name="ESTADO", nullable=false, length=30)
    private String estado;

    @Column(name="USUARIO_INGRESO", nullable=false, length=30)
    private String usuarioIngreso;

    @Column(name="USUARIO_ACTUALIZACION", nullable=false, length=30)
    private String usuarioActualizacion;

    @Column(name="FECHA_INGRESO", nullable=false, length=30)
    private Date fechaIngreso;

    @PrePersist
    public void prePersist() {
        this.fechaIngreso = new Date();
    }

    @Column(name="FECHA_ACTUALIZACION", nullable=false, length=30)
    private Date fechaActualizacion;
}
