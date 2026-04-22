package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter;

import ec.gpf.adm.miportal_backend.modules.servicios.application.dto.ResponseProveedoresGPFDto;
import ec.gpf.adm.miportal_backend.modules.servicios.application.dto.response.ResponseProveedoresGPF;
import ec.gpf.adm.miportal_backend.modules.servicios.application.port.out.WfProveedoresGPFRepositoryPort;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter.jpa.mapper.WfProveedoresGPFMapper;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter.jpa.repository.WfProveedoresGPFJpaRepository;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class WfProveedoresGPFJpaAdapter implements WfProveedoresGPFRepositoryPort {

    private final WfProveedoresGPFJpaRepository jpaRepository;
    private final WfProveedoresGPFMapper mapper;

    public WfProveedoresGPFJpaAdapter(WfProveedoresGPFJpaRepository jpaRepository,
                                      WfProveedoresGPFMapper mapper) {
        this.jpaRepository = jpaRepository;
        this.mapper = mapper;
    }

    // buscarProveedores() hace JOIN con ab_personas para obtener nombres y razonSocial
    // — retorna List<ResponseProveedoresGPF> (projection) que el mapper convierte a Dto
    @Override
    public List<ResponseProveedoresGPFDto> listarTodo() {
        List<ResponseProveedoresGPF> responses = jpaRepository.buscarProveedores();
        return mapper.toDtoList(responses);
    }
}
