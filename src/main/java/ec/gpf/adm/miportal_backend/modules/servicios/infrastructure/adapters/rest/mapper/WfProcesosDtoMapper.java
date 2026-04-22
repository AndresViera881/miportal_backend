package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.rest.mapper;

import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfProcesos;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.rest.dto.response.WfProcesoResponseDto;
import org.springframework.stereotype.Component;

@Component
public class WfProcesosDtoMapper {
    public WfProcesoResponseDto toDto(WfProcesos d) {
        if (d == null) return null;

        return new WfProcesoResponseDto(
                d.getCodigo(),
                d.getDescripcion(),
                d.getPagoCuotas(),
                d.getNombreInternoProceso(),
                d.getNombreServicio(),
                d.getParametros()
        );
    }
}
