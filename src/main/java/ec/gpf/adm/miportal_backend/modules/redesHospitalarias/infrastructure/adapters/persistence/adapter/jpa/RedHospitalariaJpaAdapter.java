package ec.gpf.adm.miportal_backend.modules.redesHospitalarias.infrastructure.adapters.persistence.adapter.jpa;

import ec.gpf.adm.miportal_backend.modules.redesHospitalarias.application.dto.RedesHospitalariasDto;
import ec.gpf.adm.miportal_backend.modules.redesHospitalarias.application.ports.out.RedHospitalariaRepositoryPort;
import ec.gpf.adm.miportal_backend.modules.redesHospitalarias.domain.model.WfRedHospitalaria;
import ec.gpf.adm.miportal_backend.modules.redesHospitalarias.infrastructure.adapters.persistence.adapter.jpa.mapper.RedesHospitalariasEntityMapper;
import ec.gpf.adm.miportal_backend.modules.redesHospitalarias.infrastructure.adapters.persistence.adapter.jpa.repository.WfRedesHospitalariasJpaRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class RedHospitalariaJpaAdapter implements RedHospitalariaRepositoryPort {

    private final WfRedesHospitalariasJpaRepository jpaRepository;
    private final RedesHospitalariasEntityMapper mapper;

    public RedHospitalariaJpaAdapter(WfRedesHospitalariasJpaRepository jpaRepository,
                                     RedesHospitalariasEntityMapper mapper) {
        this.jpaRepository = jpaRepository;
        this.mapper        = mapper;
    }

    @Override
    public WfRedHospitalaria save(WfRedHospitalaria redHospitalaria) {
        return mapper.toDomain(jpaRepository.save(mapper.toEntity(redHospitalaria)));
    }

    @Override
    public WfRedHospitalaria findById(Long codigo) {
        return jpaRepository.findById(codigo)
                .map(mapper::toDomain)
                .orElse(null);
    }

    @Override
    public Page<RedesHospitalariasDto> buscarFiltrosBusqueda(Long codigoClasificacion,
                                                             Long codigoTipo,
                                                             String codigoProvincia,
                                                             String ciudad,
                                                             String nombre,
                                                             List<String> estadosFiltro,
                                                             Pageable pageable) {
        return mapper.toRedesDtoPage(
                jpaRepository.buscarFiltrosBusqueda(
                        codigoClasificacion, codigoTipo, codigoProvincia,
                        ciudad, nombre, estadosFiltro, pageable));
    }

    @Override
    public List<RedesHospitalariasDto> reporteRedesHospitalarias(Long codigoClasificacion,
                                                                 Long codigoTipo,
                                                                 String codigoProvincia,
                                                                 String ciudad,
                                                                 String nombre,
                                                                 List<String> estadosFiltro) {
        return mapper.toRedesDtoList(
                jpaRepository.reporteRedesHospitalarias(
                        codigoClasificacion, codigoTipo, codigoProvincia,
                        ciudad, nombre, estadosFiltro));
    }

    @Override
    public List<RedesHospitalariasDto> catalogoNombres() {
        return mapper.toRedesDtoList(jpaRepository.listaNombresRedesHospitalarias());
    }
}
