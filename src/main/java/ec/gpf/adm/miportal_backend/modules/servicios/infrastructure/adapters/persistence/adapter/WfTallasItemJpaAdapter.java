package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter;

import ec.gpf.adm.miportal_backend.modules.servicios.application.port.out.WfTallasItemRepositoryPort;
import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfTallasItem;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter.jpa.mapper.WfTallasItemMapper;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter.jpa.repository.WfTallasItemJpaRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class WfTallasItemJpaAdapter implements WfTallasItemRepositoryPort {

    private final WfTallasItemJpaRepository jpaRepository;
    private final WfTallasItemMapper mapper;

    public WfTallasItemJpaAdapter(WfTallasItemJpaRepository jpaRepository,
                                  WfTallasItemMapper mapper) {
        this.jpaRepository = jpaRepository;
        this.mapper = mapper;
    }

    @Override
    public Page<WfTallasItem> buscarPorItem(Long codigoItem, Pageable pageable) {
        return jpaRepository.buscarPorCodigoItem(codigoItem, pageable).map(mapper::toDomain);
    }

    @Override
    public List<WfTallasItem> buscarPorCodigosItem(List<Long> codigosItems) {
        return mapper.toDomainList(jpaRepository.buscarTallasItemsPorCodigos(codigosItems));
    }

    @Override
    public WfTallasItem guardar(WfTallasItem tallasItem) {
        return mapper.toDomain(jpaRepository.save(mapper.toEntity(tallasItem)));
    }

    @Override
    public Optional<WfTallasItem> buscarPorCodigo(Long codigoItem, Long codigoTalla) {
        return Optional.ofNullable(
                mapper.toDomain(jpaRepository.buscarPorCodigo(codigoItem, codigoTalla)));
    }

    @Override
    public void eliminar(Long codigoItem, Long codigoTalla) {
        jpaRepository.eliminar(codigoItem, codigoTalla);
    }
}
