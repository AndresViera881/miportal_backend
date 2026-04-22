package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter;


import ec.gpf.adm.miportal_backend.modules.servicios.application.dto.DetallePlantillaDto;
import ec.gpf.adm.miportal_backend.modules.servicios.application.port.out.WfPlantillasDetalleRepositoryPort;
import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfPlantillasDetalle;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter.jpa.mapper.WfPlantillasDetalleMapper;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter.jpa.repository.WfPlantillasDetalleJpaRepository;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class WfPlantillasDetalleJpaAdapter implements WfPlantillasDetalleRepositoryPort {

    private final WfPlantillasDetalleJpaRepository jpaRepository;
    private final WfPlantillasDetalleMapper mapper;

    public WfPlantillasDetalleJpaAdapter(WfPlantillasDetalleJpaRepository jpaRepository,
                                         WfPlantillasDetalleMapper mapper) {
        this.jpaRepository = jpaRepository;
        this.mapper = mapper;
    }

    @Override
    public WfPlantillasDetalle guardar(WfPlantillasDetalle detalle) {
        return mapper.toDomain(jpaRepository.save(mapper.toEntity(detalle)));
    }

    @Override
    public List<WfPlantillasDetalle> buscarPorCodigoPlantilla(Long codigoPlantilla) {
        return mapper.toDomainList(jpaRepository.buscarPorCodigoPlantilla(codigoPlantilla));
    }

    // DELETE nativo — elimina todas las líneas de detalle de una plantilla
    @Override
    public void eliminarDetallesCodigo(Long codigoPlantilla) {
        jpaRepository.eliminarDetalle(codigoPlantilla);
    }

    // Query enriquecida con JOIN a wf_items + wf_proveedores_gpfserv + ab_personas + wf_colores
    @Override
    public List<DetallePlantillaDto> buscarDetallePorCodigoPlantilla(Long codigoPlantilla) {
        return mapper.toDtoList(jpaRepository.buscarDetallePorCodigoPlantilla(codigoPlantilla));
    }
}
