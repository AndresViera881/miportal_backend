package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.rest.mapper;

import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfTallasItem;

import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfTallasItemPK;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.rest.dto.request.WfTallasItemRequest;

import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.rest.dto.response.WfTallasItemResponseDto;
import org.springframework.stereotype.Component;

@Component
public class WfTallasItemDtoMapper {
    public WfTallasItemResponseDto toDto(WfTallasItem domain) {
        if (domain == null) return null;

        return new WfTallasItemResponseDto(
                domain.getId().getCodigoItem(),
                domain.getId().getCodigoTalla(),
                domain.getPrecio(),
                domain.getNoDisponible(),
                domain.getCodigoJde()
        );
    }

    public WfTallasItem toDomain(WfTallasItemRequest dto) {
        if (dto == null) return null;
        WfTallasItem domain = new WfTallasItem();
        WfTallasItemPK pk = new WfTallasItemPK();
        pk.setCodigoItem(dto.getCodigoItem());
        pk.setCodigoTalla(dto.getCodigoTalla());
        domain.setId(pk);
        domain.setPrecio(dto.getPrecio());
        domain.setNoDisponible(dto.getNoDisponible());
        domain.setCodigoJde(dto.getCodigoJde());
        return domain;
    }
}
