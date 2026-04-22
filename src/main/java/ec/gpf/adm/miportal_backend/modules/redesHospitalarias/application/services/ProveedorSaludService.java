package ec.gpf.adm.miportal_backend.modules.redesHospitalarias.application.services;

import ec.gpf.adm.miportal_backend.modules.redesHospitalarias.application.dto.CatalogoRedesDto;
import ec.gpf.adm.miportal_backend.modules.redesHospitalarias.application.dto.RedesHospitalariasDto;
import ec.gpf.adm.miportal_backend.modules.redesHospitalarias.application.ports.in.ProveedorSaludPortUseCase;
import ec.gpf.adm.miportal_backend.modules.redesHospitalarias.application.ports.out.ProveedorSaludRepositoryPort;
import ec.gpf.adm.miportal_backend.modules.redesHospitalarias.domain.model.WfProveedorSalud;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Orquesta los casos de uso de ProveedorSalud.
 */
@Service
public class ProveedorSaludService implements ProveedorSaludPortUseCase {

    private final ProveedorSaludRepositoryPort proveedorSaludRepositoryPort;

    public ProveedorSaludService(ProveedorSaludRepositoryPort proveedorSaludRepositoryPort) {
        this.proveedorSaludRepositoryPort = proveedorSaludRepositoryPort;
    }

    @Override
    public WfProveedorSalud guardar(WfProveedorSalud proveedor) {
        return proveedorSaludRepositoryPort.save(proveedor);
    }

    @Override
    public WfProveedorSalud buscarPorCodigo(Long codigo) {
        return proveedorSaludRepositoryPort.findById(codigo);
    }

    @Override
    public Page<RedesHospitalariasDto> buscarFiltrosBusqueda(Long codigo, String nombre,
                                                             List<String> estadosFiltro,
                                                             Pageable pageable) {
        return proveedorSaludRepositoryPort.buscarFiltrosBusqueda(codigo, nombre, estadosFiltro, pageable);
    }

    @Override
    public List<CatalogoRedesDto> listarCatalogo() {
        return proveedorSaludRepositoryPort.listarCatalogo();
    }
}
