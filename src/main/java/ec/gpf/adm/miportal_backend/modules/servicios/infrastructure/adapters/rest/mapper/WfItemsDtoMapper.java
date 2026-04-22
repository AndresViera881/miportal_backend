package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.rest.mapper;

import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfItems;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.rest.dto.request.WfItemsRequest;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.rest.dto.response.WfItemsResponseDto;
import org.springframework.stereotype.Component;

import java.util.Base64;

@Component
public class WfItemsDtoMapper {
    public WfItems toDomain(WfItemsRequest r) {
        if (r == null) return null;

        WfItems d = new WfItems();
        d.setCodigo(r.getCodigo());
        d.setDescripcion(r.getDescripcion());
        d.setGenero(r.getGenero());
        d.setCodigoProceso(r.getCodigoProceso());
        d.setCodigoProveedor(r.getCodigoProveedor());
        d.setPrecio(r.getPrecio());
        d.setNoDisponible(r.getNoDisponible());
        d.setTipo(r.getTipo());
        d.setActivo(r.getActivo());

        if (r.getBase64() != null) {
            String[] imageString = r.getBase64().split(",");
            d.setImagen(Base64.getDecoder().decode(imageString[1]));
        }

        return d;
    }

    public WfItemsResponseDto toDto(WfItems d) {
        if (d == null) return null;

        WfItemsResponseDto dto = new WfItemsResponseDto();
        dto.setCodigo(d.getCodigo());
        dto.setDescripcion(d.getDescripcion());
        dto.setGenero(d.getGenero());
        dto.setCodigoProceso(d.getCodigoProceso());
        dto.setCodigoProveedor(d.getCodigoProveedor());
        dto.setPrecio(d.getPrecio());
        dto.setNoDisponible(d.getNoDisponible());
        dto.setTipo(d.getTipo());
        dto.setActivo(d.getActivo());

        if (d.getImagen() != null) {
            dto.setImagenBase64(Base64.getEncoder().encodeToString(d.getImagen()));
        }

        return dto;
    }
}
