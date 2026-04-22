package ec.gpf.adm.miportal_backend.modules.seguridad.infrastructure.adapters.persistence.adapter.jpa.adapter;

import ec.gpf.adm.miportal_backend.modules.seguridad.application.dto.PreguntaSeguridadDto;
import ec.gpf.adm.miportal_backend.modules.seguridad.application.ports.out.RespuestaResetClaveRepositoryPort;
import ec.gpf.adm.miportal_backend.modules.seguridad.domain.model.RespuestaResetClave;
import ec.gpf.adm.miportal_backend.modules.seguridad.infrastructure.adapters.persistence.mapper.RespuestaResetClaveEntityMapper;
import ec.gpf.adm.miportal_backend.modules.seguridad.infrastructure.adapters.persistence.repository.WfRespuestasResetClaveJpaRepository;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class RespuestaResetClaveJpaAdapter implements RespuestaResetClaveRepositoryPort {

    private final WfRespuestasResetClaveJpaRepository jpaRepository;
    private final RespuestaResetClaveEntityMapper mapper;

    public RespuestaResetClaveJpaAdapter(WfRespuestasResetClaveJpaRepository jpaRepository,
                                         RespuestaResetClaveEntityMapper mapper) {
        this.jpaRepository = jpaRepository;
        this.mapper        = mapper;
    }

    @Override
    public RespuestaResetClave save(RespuestaResetClave respuesta) {
        return mapper.toDomain(jpaRepository.save(mapper.toEntity(respuesta)));
    }

    @Override
    public List<RespuestaResetClave> saveAll(List<RespuestaResetClave> respuestas) {
        return mapper.toDomainList(jpaRepository.saveAll(mapper.toEntityList(respuestas)));
    }

    @Override
    public RespuestaResetClave findById(Long codigo) {
        // La PK es compuesta — se busca filtrando por la parte numérica del código
        return jpaRepository.findAll().stream()
                .filter(e -> e.getId() != null && codigo.equals(e.getId().getCodigo()))
                .findFirst()
                .map(mapper::toDomain)
                .orElse(null);
    }

    @Override
    public List<PreguntaSeguridadDto> buscarPreguntasPorUsuario(String nombreUsuario) {
        return mapper.toPreguntaDtoList(jpaRepository.buscarPreguntasPorUsuario(nombreUsuario));
    }

    @Override
    public List<PreguntaSeguridadDto> buscarPreguntasPorUsuarioConTexto(String nombreUsuario) {
        return mapper.toPreguntaDtoList(jpaRepository.buscarPreguntasPorUsuarioConTexto(nombreUsuario));
    }
}
