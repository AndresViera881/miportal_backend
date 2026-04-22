package ec.gpf.adm.miportal_backend.modules.redesHospitalarias.infrastructure.adapters.persistence.adapter.jpa;

import ec.gpf.adm.miportal_backend.modules.redesHospitalarias.application.dto.CatalogoRedesDto;
import ec.gpf.adm.miportal_backend.modules.redesHospitalarias.application.dto.RedesHospitalariasDto;
import ec.gpf.adm.miportal_backend.modules.redesHospitalarias.application.ports.out.ProveedorSaludRepositoryPort;
import ec.gpf.adm.miportal_backend.modules.redesHospitalarias.domain.model.WfProveedorSalud;
import ec.gpf.adm.miportal_backend.modules.redesHospitalarias.infrastructure.adapters.persistence.adapter.jpa.mapper.RedesHospitalariasEntityMapper;
import ec.gpf.adm.miportal_backend.modules.redesHospitalarias.infrastructure.adapters.persistence.adapter.jpa.repository.WfProveedoresSaludJpaRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class ProveedorSaludJpaAdapter implements ProveedorSaludRepositoryPort {

    private final WfProveedoresSaludJpaRepository jpaRepository;
    private final RedesHospitalariasEntityMapper mapper;

    public ProveedorSaludJpaAdapter(WfProveedoresSaludJpaRepository jpaRepository,
                                    RedesHospitalariasEntityMapper mapper) {
        this.jpaRepository = jpaRepository;
        this.mapper        = mapper;
    }

    @Override
    public WfProveedorSalud save(WfProveedorSalud proveedor) {
        return mapper.toDomain(jpaRepository.save(mapper.toEntity(proveedor)));
    }

    @Override
    public WfProveedorSalud findById(Long codigo) {
        return jpaRepository.findById(codigo)
                .map(mapper::toDomain)
                .orElse(null);
    }

    @Override
    public Page<RedesHospitalariasDto> buscarFiltrosBusqueda(Long codigo, String nombre,
                                                             List<String> estadosFiltro,
                                                             Pageable pageable) {
        return mapper.toRedesDtoPage(jpaRepository.buscarFiltrosBusqueda(codigo, nombre, estadosFiltro, pageable));
    }

    @Override
    public List<CatalogoRedesDto> listarCatalogo() {
        return mapper.toCatalogoDtoList(jpaRepository.listarProveedoresSalud());
    }
}
