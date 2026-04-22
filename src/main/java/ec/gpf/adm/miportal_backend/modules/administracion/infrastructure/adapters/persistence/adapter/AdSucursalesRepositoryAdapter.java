package ec.gpf.adm.miportal_backend.modules.administracion.infrastructure.adapters.persistence.adapter;

import ec.gpf.adm.miportal_backend.modules.administracion.application.port.out.AdSucursalesRepositoryPort;
import ec.gpf.adm.miportal_backend.modules.administracion.domain.model.AdSucursal;
import ec.gpf.adm.miportal_backend.modules.administracion.infrastructure.adapters.persistence.entity.mapper.SucursalMapper;
import ec.gpf.adm.miportal_backend.modules.administracion.infrastructure.adapters.persistence.repository.AdSucursalesJpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
public class AdSucursalesRepositoryAdapter implements AdSucursalesRepositoryPort {
    private final AdSucursalesJpaRepository jpaRepository;
    private final SucursalMapper mapper;

    public AdSucursalesRepositoryAdapter(AdSucursalesJpaRepository jpaRepository, SucursalMapper mapper) {
        this.jpaRepository = jpaRepository;
        this.mapper = mapper;
    }

    @Override
    public List<AdSucursal> listarSucursales() {
        return jpaRepository.findAll()
                .stream()
                .map(mapper::toDomain)
                .toList();
    }

    @Override
    public List<AdSucursal> buscarPorEmpresa(Long empresaId) {
        return jpaRepository.buscarPorEmpresa(empresaId)
                .stream()
                .map(mapper::toDomain)
                .toList();
    }
}
