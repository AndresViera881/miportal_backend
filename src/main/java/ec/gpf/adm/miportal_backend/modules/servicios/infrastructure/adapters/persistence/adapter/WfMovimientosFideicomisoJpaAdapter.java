package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter;

import ec.gpf.adm.miportal_backend.modules.servicios.application.port.out.WfMovimientosFideicomisoRepositoryPort;
import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfMovimientosFideicomiso;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter.jpa.mapper.WfMovimientosFideicomisoMapper;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter.jpa.repository.WfMovimientosFideicomisoJpaRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Component
public class WfMovimientosFideicomisoJpaAdapter implements WfMovimientosFideicomisoRepositoryPort {

    private final WfMovimientosFideicomisoJpaRepository jpaRepository;
    private final WfMovimientosFideicomisoMapper mapper;

    public WfMovimientosFideicomisoJpaAdapter(WfMovimientosFideicomisoJpaRepository jpaRepository,
                                              WfMovimientosFideicomisoMapper mapper) {
        this.jpaRepository = jpaRepository;
        this.mapper = mapper;
    }

    @Override
    public Page<WfMovimientosFideicomiso> buscarPorCodigoPersona(Long codigoPersona,
                                                                 Pageable pageable) {
        return jpaRepository.buscarPorCodigoPersona(codigoPersona, pageable)
                .map(mapper::toDomain);
    }

    // buscarUltimoRegistro usa ROWNUM=1 en Oracle para el último movimiento
    @Override
    public Optional<WfMovimientosFideicomiso> buscarUltimoRegistro(Long codigoPersona) {
        return Optional.ofNullable(
                mapper.toDomain(jpaRepository.buscarUltimoRegistro(codigoPersona)));
    }

    @Override
    public WfMovimientosFideicomiso guardar(WfMovimientosFideicomiso movimiento) {
        return mapper.toDomain(jpaRepository.save(mapper.toEntity(movimiento)));
    }

    // saveAll para inserción masiva de movimientos (ej: carga de archivo de saldos)
    @Override
    public List<WfMovimientosFideicomiso> guardarLista(List<WfMovimientosFideicomiso> lista) {
        List<ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.entity.WfMovimientosFideicomisoEntity> entities =
                lista.stream().map(mapper::toEntity).collect(Collectors.toList());
        return mapper.toDomainList(jpaRepository.saveAll(entities));
    }

    // COUNT(*) de aportaciones tipo 'AHO' — retorna Long directamente sin necesidad de mapear
    @Override
    public Long cantidadAportaciones(Long codigoPersona) {
        return jpaRepository.cantidadAportaciones(codigoPersona);
    }
}
