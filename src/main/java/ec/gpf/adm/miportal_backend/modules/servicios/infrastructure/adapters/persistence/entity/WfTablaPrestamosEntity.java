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
@Table(name="WF_TABLAS_PRESTAMOS")
public class WfTablaPrestamosEntity implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @SequenceGenerator(name="WfTpoSeq", sequenceName="WF_TPO_SEQ",allocationSize = 1)
    @GeneratedValue(generator="WfTpoSeq")
    @Column(name="CODIGO", updatable=false, unique=true, nullable=false, precision=12)
    private long codigo;

    @Column(name="MESES_TRABAJO_DESDE", nullable=false, precision=5)
    private double mesesTrabajoDesde;

    @Column(name="MESES_TRABAJO_HASTA", nullable=false, precision=5)
    private double mesesTrabajoHasta;

    @Column(name="MONTO_MAXIMO", nullable=false, precision=12)
    private double montoMaximo;

    @Column(name="TIPO")
    private String tipo;
}
