package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter;

import ec.gpf.adm.miportal_backend.modules.servicios.application.dto.CambiosEstadosSolicitudDto;
import ec.gpf.adm.miportal_backend.modules.servicios.application.port.out.WfCambiosEstadosSolicitudRepositoryPort;
import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfCambiosEstadosSolicitud;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter.jpa.mapper.WfCambiosEstadosSolicitudMapper;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter.jpa.repository.WfCambiosEstadosSolicitudJpaRepository;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class WfCambiosEstadosSolicitudJpaAdapter implements WfCambiosEstadosSolicitudRepositoryPort {

    private final WfCambiosEstadosSolicitudJpaRepository jpaRepository;
    private final WfCambiosEstadosSolicitudMapper mapper;

    public WfCambiosEstadosSolicitudJpaAdapter(WfCambiosEstadosSolicitudJpaRepository jpaRepository,
                                               WfCambiosEstadosSolicitudMapper mapper) {
        this.jpaRepository = jpaRepository;
        this.mapper = mapper;
    }

    // Query con JOIN a wf_estados_solicitud — retorna CambiosEstadosSolicitudResponse (projection)
    @Override
    public List<CambiosEstadosSolicitudDto> buscarEstadosSolicitudResponse(
            Long codigoSolicitudColaborador) {
        return mapper.toDtoList(
                jpaRepository.buscarEstadosSolicitudResponse(codigoSolicitudColaborador));
    }

    @Override
    public WfCambiosEstadosSolicitud guardar(WfCambiosEstadosSolicitud cambio) {
        return mapper.toDomain(jpaRepository.save(mapper.toEntity(cambio)));
    }

    // Query simple — retorna entities completas para uso interno del service
    @Override
    public List<WfCambiosEstadosSolicitud> buscarEstadosSolicitud(
            Long codigoSolicitudColaborador) {
        return mapper.toDomainList(
                jpaRepository.buscarEstadosSolicitud(codigoSolicitudColaborador));
    }

    // Busca cambios de estado para una lista de solicitudes — usado en reportes
    @Override
    public List<WfCambiosEstadosSolicitud> buscarEstadosPorSolicitud(
            List<Long> codigosSolicitudes) {
        return mapper.toDomainList(
                jpaRepository.buscarcambiosEstadoSolicitudes(codigosSolicitudes));
    }
}
