package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.rest.mapper.gestionMatrizPrestamos;

import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.gestionMatrizPrestamos.WfNivelAprobacion;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.rest.dto.request.gestionMatrizPrestamos.NivelAprobacionRequest;
import org.springframework.stereotype.Component;

@Component
public class NivelAprobacionDtoMapper {
    public WfNivelAprobacion toDomain(NivelAprobacionRequest r) {
        WfNivelAprobacion d = new WfNivelAprobacion();
        d.setDescripcion(r.getDescripcion());
        d.setActivo(r.getActivo());
        d.setUsuarioActualizacion(r.getUsuarioActualizacion());
        return d;
    }
}
