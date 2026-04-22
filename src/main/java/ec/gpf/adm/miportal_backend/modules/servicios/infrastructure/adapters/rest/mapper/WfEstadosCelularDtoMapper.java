package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.rest.mapper;

import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfEstadosCelular;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.rest.dto.response.WfEstadoCelularResponseDto;
import org.springframework.stereotype.Component;

@Component
public class WfEstadosCelularDtoMapper {
    public WfEstadoCelularResponseDto toDto(WfEstadosCelular d) {
        if (d == null) return null;

        return new WfEstadoCelularResponseDto(
                d.getCodigo(),
                d.getDescripcion(),
                d.getEstado()
        );
    }
}
