package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Embeddable
public class WfCambiosEstadoSolicitudPKEntity implements Serializable {
    private static final long serialVersionUID = 1L;

    @Column(name="CODIGO_SOLICITUD_COLABORADOR", unique=true, nullable=false, precision=12)
    private long codigoSolicitudColaborador;

    @Column(name="CODIGO", unique=true, nullable=false, precision=4)
    private long codigo;
}
