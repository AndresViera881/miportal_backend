package ec.gpf.adm.miportal_backend.modules.administracion.infrastructure.adapters.persistence.adapter;

import ec.gpf.adm.miportal_backend.modules.administracion.application.dto.response.EmpresaResponse;
import ec.gpf.adm.miportal_backend.modules.administracion.application.mapper.EmpresaActivaMapper;
import ec.gpf.adm.miportal_backend.modules.administracion.application.port.out.AdEmpresasRepositoryPort;
import ec.gpf.adm.miportal_backend.modules.administracion.domain.model.EmpresaActiva;
import ec.gpf.adm.miportal_backend.modules.administracion.infrastructure.adapters.persistence.entity.mapper.EmpresaMapper;
import ec.gpf.adm.miportal_backend.modules.administracion.infrastructure.adapters.persistence.repository.AdEmpresasJpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class AdEmpresasRepositoryAdapter implements AdEmpresasRepositoryPort {
    
    private final AdEmpresasJpaRepository jpaRepository;
    private final EmpresaActivaMapper mapper;

    public AdEmpresasRepositoryAdapter(AdEmpresasJpaRepository jpaRepository, EmpresaActivaMapper mapper) {
        this.jpaRepository = jpaRepository;
        this.mapper = mapper;
    }


    @Override
    public List<EmpresaActiva> listarEmpresasActivas(List<Long> listaEmpresas) {
        return jpaRepository.listarEmpresasActivas(listaEmpresas)
                .stream()
                .map(mapper::fromProjection)
                .toList();
    }
}
