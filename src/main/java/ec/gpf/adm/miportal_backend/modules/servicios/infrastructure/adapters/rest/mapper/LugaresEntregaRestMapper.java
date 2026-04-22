package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.rest.mapper;


import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfLugaresEntregaSolicitud;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.rest.dto.request.LugaresEntregaRequest;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.rest.dto.response.LugaresEntregaResponseDto;
import org.springframework.stereotype.Component;

@Component
public class LugaresEntregaRestMapper {

    public WfLugaresEntregaSolicitud toDomain(LugaresEntregaRequest r) {
        WfLugaresEntregaSolicitud d = new WfLugaresEntregaSolicitud();
        d.setCodigoProceso(r.getCodigoProceso());
        d.setDescripcion(r.getDescripcion());
        d.setCodigoSucursal(r.getCodigoSucursal());
        d.setDireccion(r.getDireccion());
        d.setReferencia(r.getReferencia());
        d.setTelefono(r.getTelefono());
        d.setActivo(r.getActivo());
        return d;
    }

    public LugaresEntregaResponseDto toDto(WfLugaresEntregaSolicitud d) {
        LugaresEntregaResponseDto dto = new LugaresEntregaResponseDto();
        dto.setCodigo(d.getCodigo());
        dto.setCodigoProceso(d.getCodigoProceso());
        dto.setDescripcion(d.getDescripcion());
        dto.setCodigoSucursal(d.getCodigoSucursal());
        dto.setDireccion(d.getDireccion());
        dto.setReferencia(d.getReferencia());
        dto.setTelefono(d.getTelefono());
        dto.setActivo(d.getActivo());
        return dto;
    }
}
