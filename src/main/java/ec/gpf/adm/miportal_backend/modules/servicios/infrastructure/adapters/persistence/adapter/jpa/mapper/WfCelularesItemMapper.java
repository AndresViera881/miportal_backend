package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter.jpa.mapper;

import ec.gpf.adm.miportal_backend.modules.servicios.application.dto.CelularesItemsDto;
import ec.gpf.adm.miportal_backend.modules.servicios.application.dto.response.CelularesItemsResponse;
import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfCelularesItem;
import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfCelularesItemPK;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.entity.WfCelularesItemEntity;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.entity.WfCelularesItemPk;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class WfCelularesItemMapper {

    public WfCelularesItem toDomain(WfCelularesItemEntity e) {
        if (e == null) return null;
        WfCelularesItem d = new WfCelularesItem();
        if (e.getId() != null) {
            WfCelularesItemPK pk = new WfCelularesItemPK();
            pk.setCodigoItem(e.getId().getCodigoItem());
            pk.setCodigoCelular(e.getId().getCodigoCelular());
            pk.setCodigoCabecera(e.getId().getCodigoCabecera());
            d.setId(pk);
        }
        d.setPrecio(e.getPrecio());
        d.setNoDisponible(e.getNoDisponible());
        // Las relaciones @ManyToOne (wfItems, wfCelulares, wfCabeceraCelulares)
        // se ignoran — el dominio solo necesita los códigos de la PK
        return d;
    }

    public WfCelularesItemEntity toEntity(WfCelularesItem d) {
        if (d == null) return null;
        WfCelularesItemEntity e = new WfCelularesItemEntity();
        if (d.getId() != null) {
            WfCelularesItemPk pk = new WfCelularesItemPk();
            pk.setCodigoItem(d.getId().getCodigoItem());
            pk.setCodigoCelular(d.getId().getCodigoCelular());
            pk.setCodigoCabecera(d.getId().getCodigoCabecera());
            e.setId(pk);
        }
        e.setPrecio(d.getPrecio());
        e.setNoDisponible(d.getNoDisponible());
        return e;
    }

    // CelularesItemsResponse viene del JOIN con wf_celulares + wf_cabecera_celulares
    public CelularesItemsDto toDto(CelularesItemsResponse r) {
        if (r == null) return null;
        CelularesItemsDto dto = new CelularesItemsDto();
        dto.setCodigoCabecera(r.getCodigoCabecera());
        dto.setCodigoItem(r.getCodigoItem());
        dto.setPrecioCabecera(r.getPrecioCabecera());
        dto.setNoDisponibleCelularItem(r.getNoDisponibleCelularItem());
        dto.setCodigoCelular(r.getCodigoCelular());
        dto.setDescripcionCelular(r.getDescripcionCelular());
        dto.setNombreUsuario(r.getNombreUsuario());
        dto.setFechaIngreso(r.getFechaIngreso());
        dto.setAnio(r.getAnio());
        dto.setMes(r.getMes());
        dto.setNoDisponibleCabecera(r.getNoDisponibleCabecera());
        dto.setCodigoProveedor(r.getCodigoProveedor());
        dto.setEquipoActivo(r.getEquipoActivo());
        return dto;
    }

    public List<WfCelularesItem> toDomainList(List<WfCelularesItemEntity> list) {
        if (list == null) return List.of();
        return list.stream().map(this::toDomain).collect(Collectors.toList());
    }

    public List<CelularesItemsDto> toDtoList(List<CelularesItemsResponse> list) {
        if (list == null) return List.of();
        return list.stream().map(this::toDto).collect(Collectors.toList());
    }
}
