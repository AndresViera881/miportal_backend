package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.rest.mapper;

import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfCuotas;
import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfCuotasPK;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.rest.dto.request.WfCuotasRequest;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.rest.dto.response.WfCuotasResponseDto;
import org.springframework.stereotype.Component;

@Component
public class WfCuotasDtoMapper {

    // DOMAIN → DTO
    public WfCuotasResponseDto toDto(WfCuotas d) {
        if (d == null || d.getId() == null) return null;
        return new WfCuotasResponseDto(
                d.getId().getCodigo(),
                d.getId().getCodigoProceso(),
                d.getNumeroCuotas(),
                d.getValorDesde(),
                d.getValorHasta()
        );
    }

    // REQUEST → DOMAIN
    public WfCuotas toDomain(WfCuotasRequest r) {
        if (r == null) return null;
        WfCuotas d = new WfCuotas();
        WfCuotasPK id = new WfCuotasPK();
        id.setCodigo(r.getCodigo());
        id.setCodigoProceso(r.getCodigoProceso());
        d.setId(id);
        d.setNumeroCuotas(r.getNumeroCuotas());
        d.setValorDesde(r.getValorDesde());
        d.setValorHasta(r.getValorHasta());
        return d;
    }
}
