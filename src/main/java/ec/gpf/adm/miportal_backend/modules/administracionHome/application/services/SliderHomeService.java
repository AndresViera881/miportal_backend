package ec.gpf.adm.miportal_backend.modules.administracionHome.application.services;

import ec.gpf.adm.miportal_backend.modules.administracionHome.application.port.in.SliderHomeUseCase;
import ec.gpf.adm.miportal_backend.modules.administracionHome.application.port.out.SliderHomeRepositoryPort;
import ec.gpf.adm.miportal_backend.modules.administracionHome.domain.model.SliderHome;
import ec.gpf.adm.miportal_backend.modules.administracionHome.infrastructure.adapters.rest.dto.mapper.SliderHomeDtoMapper;
import ec.gpf.adm.miportal_backend.modules.administracionHome.infrastructure.adapters.rest.dto.response.SliderHomeResponseDto;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Implementación del caso de uso SliderHome.
 *
 * NOTA: inyecta SliderHomeDtoMapper aquí porque la conversión
 * byte[]→Base64 es parte de preparar la respuesta de este caso de uso.
 * Alternativa válida: que el mapper lo llame el controller.
 * Se elige aquí para mantener consistencia con AdminHomeService.
 */
@Service
public class SliderHomeService implements SliderHomeUseCase {

    private final SliderHomeRepositoryPort repositoryPort;
    private final SliderHomeDtoMapper dtoMapper;

    public SliderHomeService(SliderHomeRepositoryPort repositoryPort,
                             SliderHomeDtoMapper dtoMapper) {
        this.repositoryPort = repositoryPort;
        this.dtoMapper = dtoMapper;
    }

    @Override
    public List<SliderHomeResponseDto> listarSliderActivos() {
        List<SliderHome> dominios = repositoryPort.buscarImagenesActivasSlider();
        return dtoMapper.toDtoList(dominios);
    }
}
