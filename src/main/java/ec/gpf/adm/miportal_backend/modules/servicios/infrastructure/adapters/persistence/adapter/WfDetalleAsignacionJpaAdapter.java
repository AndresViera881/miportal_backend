package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter;

import ec.gpf.adm.miportal_backend.modules.servicios.application.port.out.WfDetalleAsignacionRepositoryPort;
import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfDetalleAsignacion;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter.jpa.repository.WfDetalleAsignacionJpaRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

@Component
public class WfDetalleAsignacionJpaAdapter implements WfDetalleAsignacionRepositoryPort {

    private final WfDetalleAsignacionJpaRepository jpaRepository;
    private final WfDetalleAsignacionMapper mapper;

    public WfDetalleAsignacionJpaAdapter(WfDetalleAsignacionJpaRepository jpaRepository,
                                         WfDetalleAsignacionMapper mapper) {
        this.jpaRepository = jpaRepository;
        this.mapper = mapper;
    }

    // saveAll para inserción masiva de colaboradores en una asignación
    @Override
    public List<WfDetalleAsignacion> guardarListaColaboradores(Iterable<WfDetalleAsignacion> lista) {
        List<ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.entity.WfDetalleAsignacionEntity> entities =
                StreamSupport.stream(lista.spliterator(), false)
                        .map(mapper::toEntity)
                        .collect(Collectors.toList());
        return mapper.toDomainList(jpaRepository.saveAll(entities));
    }

    // DELETE nativo — elimina todos los detalles de una asignación por su código
    @Override
    public void eliminarDetalleAsignacion(Long codigoAsignacion) {
        jpaRepository.eliminarDetalleAsignacion(codigoAsignacion);
    }
}
