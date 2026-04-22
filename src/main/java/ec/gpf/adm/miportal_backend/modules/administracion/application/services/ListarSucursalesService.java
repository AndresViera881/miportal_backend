package ec.gpf.adm.miportal_backend.modules.administracion.application.services;

import ec.gpf.adm.miportal_backend.modules.administracion.application.port.in.ListarAdSucursalesUseCase;
import ec.gpf.adm.miportal_backend.modules.administracion.application.port.out.AdSucursalesRepositoryPort;
import ec.gpf.adm.miportal_backend.modules.administracion.domain.model.AdSucursal;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ListarSucursalesService implements ListarAdSucursalesUseCase {

    private final AdSucursalesRepositoryPort repository;

    public ListarSucursalesService(AdSucursalesRepositoryPort repository) {
        this.repository = repository;
    }


    @Override
    public List<AdSucursal> listarSucursales() {
        return repository.listarSucursales();
    }

    @Override
    public List<AdSucursal> buscarPorEmpresa(Long codigoEmpresa) {
        return repository.buscarPorEmpresa(codigoEmpresa);
    }
}
