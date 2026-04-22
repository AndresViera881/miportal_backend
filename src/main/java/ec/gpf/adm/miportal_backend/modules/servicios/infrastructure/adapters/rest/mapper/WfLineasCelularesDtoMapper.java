package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.rest.mapper;

import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfLineasCelulares;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.rest.dto.response.WfLineaCelularResponseDto;
import org.springframework.stereotype.Component;

@Component
public class WfLineasCelularesDtoMapper {
    public WfLineaCelularResponseDto toDto(WfLineasCelulares d) {
        if (d == null) return null;

        return new WfLineaCelularResponseDto(
                d.getCodigo(),
                d.getNumeroLineas(),
                d.getValorDesde(),
                d.getValorHasta()
        );
    }
}
