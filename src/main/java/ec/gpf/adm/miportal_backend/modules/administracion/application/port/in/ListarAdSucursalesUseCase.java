package ec.gpf.adm.miportal_backend.modules.administracion.application.port.in;

import ec.gpf.adm.miportal_backend.modules.administracion.domain.model.AdSucursal;

import java.util.List;

public interface ListarAdSucursalesUseCase {
    List<AdSucursal> listarSucursales();
    List<AdSucursal> buscarPorEmpresa(Long codigoEmpresa);
}
