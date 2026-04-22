package ec.gpf.adm.miportal_backend.modules.redesHospitalarias.infrastructure.adapters.persistence.adapter.jpa;

import ec.gpf.adm.miportal_backend.modules.redesHospitalarias.application.dto.CatalogoRedesDto;
import ec.gpf.adm.miportal_backend.modules.redesHospitalarias.application.dto.RedesHospitalariasDto;
import ec.gpf.adm.miportal_backend.modules.redesHospitalarias.application.ports.out.ClasificacionRedesRepositoryPort;
import ec.gpf.adm.miportal_backend.modules.redesHospitalarias.domain.model.WfClasificacionRedes;
import ec.gpf.adm.miportal_backend.modules.redesHospitalarias.infrastructure.adapters.persistence.adapter.jpa.mapper.RedesHospitalariasEntityMapper;
import ec.gpf.adm.miportal_backend.modules.redesHospitalarias.infrastructure.adapters.persistence.adapter.jpa.repository.WfClasificacionRedesJpaRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class ClasificacionRedesJpaAdapter implements ClasificacionRedesRepositoryPort {

    private final WfClasificacionRedesJpaRepository jpaRepository;
    private final RedesHospitalariasEntityMapper mapper;

    public ClasificacionRedesJpaAdapter(WfClasificacionRedesJpaRepository jpaRepository,
                                        RedesHospitalariasEntityMapper mapper) {
        this.jpaRepository = jpaRepository;
        this.mapper        = mapper;
    }

    @Override
    public WfClasificacionRedes save(WfClasificacionRedes clasificacionRedes) {
        return mapper.toDomain(jpaRepository.save(mapper.toEntity(clasificacionRedes)));
    }

    @Override
    public WfClasificacionRedes findById(Long codigo) {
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
    public List<CatalogoRedesDto> listarCatalogoRedes() {
        return mapper.toCatalogoDtoList(jpaRepository.listarClasificacionRedes());
    }
}
