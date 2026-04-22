package ec.gpf.adm.miportal_backend.modules.administracion.application.port.in;

import ec.gpf.adm.miportal_backend.modules.administracion.domain.model.AdEmpresa;
import ec.gpf.adm.miportal_backend.modules.administracion.domain.model.EmpresaActiva;

import java.util.List;

public interface ListarAdEmpresasUseCase {
    List<EmpresaActiva> listarEmpresasActivas(List<Long> listaEmpresas);
}
