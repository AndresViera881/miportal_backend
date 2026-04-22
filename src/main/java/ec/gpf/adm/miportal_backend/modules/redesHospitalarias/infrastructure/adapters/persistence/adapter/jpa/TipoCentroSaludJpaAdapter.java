package ec.gpf.adm.miportal_backend.modules.redesHospitalarias.infrastructure.adapters.persistence.adapter.jpa;

import ec.gpf.adm.miportal_backend.modules.redesHospitalarias.application.dto.CatalogoRedesDto;
import ec.gpf.adm.miportal_backend.modules.redesHospitalarias.application.dto.RedesHospitalariasDto;
import ec.gpf.adm.miportal_backend.modules.redesHospitalarias.application.ports.out.TipoCentroSaludRepositoryPort;
import ec.gpf.adm.miportal_backend.modules.redesHospitalarias.domain.model.WfTipoCentroSalud;
import ec.gpf.adm.miportal_backend.modules.redesHospitalarias.infrastructure.adapters.persistence.adapter.jpa.mapper.RedesHospitalariasEntityMapper;
import ec.gpf.adm.miportal_backend.modules.redesHospitalarias.infrastructure.adapters.persistence.adapter.jpa.repository.WfTiposCentrosSaludJpaRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class TipoCentroSaludJpaAdapter implements TipoCentroSaludRepositoryPort {

    private final WfTiposCentrosSaludJpaRepository jpaRepository;
    private final RedesHospitalariasEntityMapper mapper;

    public TipoCentroSaludJpaAdapter(WfTiposCentrosSaludJpaRepository jpaRepository,
                                     RedesHospitalariasEntityMapper mapper) {
        this.jpaRepository = jpaRepository;
        this.mapper        = mapper;
    }

    @Override
    public WfTipoCentroSalud save(WfTipoCentroSalud tipoCentroSalud) {
        return mapper.toDomain(jpaRepository.save(mapper.toEntity(tipoCentroSalud)));
    }

    @Override
    public WfTipoCentroSalud findById(Long codigo) {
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
        return mapper.toCatalogoDtoList(jpaRepository.listarTiposCentrosSslud());
    }
}
