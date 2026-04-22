package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Entity
@Table(name="WF_PROCESOS")
public class WfProcesosEntity implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @SequenceGenerator(name="WfPcoSeq", sequenceName="WF_PCO_SEQ",allocationSize = 1)
    @GeneratedValue(generator="WfPcoSeq")
    @Column(name="CODIGO", updatable=false, unique=true, nullable=false, precision=12)
    private long codigo;

    @Column(name="DESCRIPCION", nullable=false, length=30)
    private String descripcion;

    @Column(name = "PAGO_CUOTAS", nullable = false, length=1)
    private String pagoCuotas;

    @Column(name = "NOMBRE_INTERNO_PROCESO", nullable = true)
    private String nombreInternoProceso;

    //@Column(name="MAIL_NOTIFICACION", length=1)
    //private String mailNotificacion;

    @Column(name="NOMBRE_SERVICIO", nullable=true, length=120)
    private String nombreServicio;

    @Column(name="PARAMETROS", nullable=true, length=120)
    private String parametros;

}
