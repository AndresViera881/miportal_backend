package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.rest.mapper.gestionMatrizPrestamos;

import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.gestionMatrizPrestamos.WfNivelFemsa;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.rest.dto.request.gestionMatrizPrestamos.NivelFemsaRequest;
import org.springframework.stereotype.Component;

@Component
public class NivelFemsaDtoMapper {
    public WfNivelFemsa toDomain(NivelFemsaRequest r) {
        WfNivelFemsa d = new WfNivelFemsa();
        d.setDescripcion(r.getDescripcion());
        d.setLimiteMenor(r.getLimiteMenor());
        d.setLimiteMayor(r.getLimiteMayor());
        d.setActivo(r.getActivo());
        d.setUsuarioActualizacion(r.getUsuarioActualizacion());
        return d;
    }
}
