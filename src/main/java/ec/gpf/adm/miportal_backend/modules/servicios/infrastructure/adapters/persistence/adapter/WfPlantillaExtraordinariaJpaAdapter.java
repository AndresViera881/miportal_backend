package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter;

import ec.gpf.adm.miportal_backend.modules.servicios.application.port.out.WfPlantillaExtraordinariaRepositoryPort;
import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfPlantillaExtraordinaria;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter.jpa.mapper.WfPlantillaExtraordinariaMapper;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.adapter.jpa.repository.WfPlantillaExtJpaRepository;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class WfPlantillaExtraordinariaJpaAdapter implements WfPlantillaExtraordinariaRepositoryPort {

    private final WfPlantillaExtJpaRepository jpaRepository;
    private final WfPlantillaExtraordinariaMapper mapper;

    public WfPlantillaExtraordinariaJpaAdapter(WfPlantillaExtJpaRepository jpaRepository,
                                               WfPlantillaExtraordinariaMapper mapper) {
        this.jpaRepository = jpaRepository;
        this.mapper = mapper;
    }

    @Override
    public WfPlantillaExtraordinaria guardar(WfPlantillaExtraordinaria plantillaExt) {
        return mapper.toDomain(jpaRepository.save(mapper.toEntity(plantillaExt)));
    }

    @Override
    public List<WfPlantillaExtraordinaria> buscarBeneficiarios(Long codigoPlantilla) {
        return mapper.toDomainList(jpaRepository.buscarBeneficiarios(codigoPlantilla));
    }

    @Override
    public List<WfPlantillaExtraordinaria> buscarBeneficiariosPorCodigoPersona(Long codigoPersona) {
        return mapper.toDomainList(
                jpaRepository.buscarBeneficiariosPorCodigoPersona(codigoPersona));
    }

    // @Modifying DELETE nativo — elimina todos los beneficiarios de una plantilla
    @Override
    public void eliminarBeneficiario(Long codigoPlantilla) {
        jpaRepository.eliminarBeneficiario(codigoPlantilla);
    }

    // @Modifying DELETE nativo — elimina un beneficiario específico (plantilla + persona)
    @Override
    public void eliminarBeneficiarioPersona(Long codigoPlantilla, Long codigoPersona) {
        jpaRepository.eliminarBeneficiarioPersona(codigoPlantilla, codigoPersona);
    }
}
