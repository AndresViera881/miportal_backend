package ec.gpf.adm.miportal_backend.modules.seguridad.infrastructure.adapters.persistence.entity;

import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "WF_RESPUESTAS_RESET_CLAVE")
public class WfRespuestasResetClaveEntity {
    @EmbeddedId
    private RespuestasRestClavePK id = new RespuestasRestClavePK();

    @Column(name = "CODIGO_PREGUNTA", nullable = false)
    private long codigoPregunta;

    @Column(name = "VALOR_TEXTO", nullable = true)
    private String valorTexto;
}
