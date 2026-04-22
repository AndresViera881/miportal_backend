package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.entity;

import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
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
@Table(name="WF_CAMBIOS_ESTADO_SOLICITUD")
public class WfCambiosEstadosSolicitudEntity implements Serializable {
    private static final long serialVersionUID = 1L;

    @EmbeddedId
    private WfCambiosEstadoSolicitudPKEntity id = new WfCambiosEstadoSolicitudPKEntity();

    @Column(name="CODIGO_ESTADO_SOLICITUD", nullable=false, precision=12)
    private long codigoEstadoSolicitud;

    @Column(name="NOMBRE_USUARIO", nullable=false, length=30)
    private String nombreUsuario;

    @Column(name="FECHA", nullable=false)
    private Date fecha;

    @Column(name="COMENTARIO")
    private String comentario;
}
