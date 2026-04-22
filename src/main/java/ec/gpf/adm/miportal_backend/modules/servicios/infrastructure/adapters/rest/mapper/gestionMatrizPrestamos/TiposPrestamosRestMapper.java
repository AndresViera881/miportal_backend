package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.rest.mapper.gestionMatrizPrestamos;

import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.gestionMatrizPrestamos.WfTipoPrestamos;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.rest.dto.request.gestionMatrizPrestamos.TiposPrestamosRequest;
import org.springframework.stereotype.Component;

@Component
public class TiposPrestamosRestMapper {
    public WfTipoPrestamos toDomain(TiposPrestamosRequest r) {
        WfTipoPrestamos d = new WfTipoPrestamos();
        d.setEncaje(r.getEncaje());
        d.setMontoMax(r.getMontoMax());
        d.setMontoMin(r.getMontoMin());
        d.setPlazoMax(r.getPlazoMax());
        d.setPlazoMin(r.getPlazoMin());
        d.setTasaNominal(r.getTasaNominal());
        d.setCodigosNivelAprobacion(r.getCodigosNivelAprobacion());
        d.setActivo(r.getActivo());
        d.setUsuarioActualizacion(r.getUsuarioActualizacion());
        return d;
    }
}
