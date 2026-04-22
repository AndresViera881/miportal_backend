package ec.gpf.adm.miportal_backend.modules.administracion.application.port.out;

import ec.gpf.adm.miportal_backend.modules.administracion.domain.model.AdSucursal;

import java.util.List;

public interface AdSucursalesRepositoryPort {
    List<AdSucursal> listarSucursales();
    List<AdSucursal> buscarPorEmpresa(Long empresaId);
}
