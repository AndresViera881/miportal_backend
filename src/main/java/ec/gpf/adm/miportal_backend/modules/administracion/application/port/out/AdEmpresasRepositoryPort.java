package ec.gpf.adm.miportal_backend.modules.administracion.application.port.out;

import ec.gpf.adm.miportal_backend.modules.administracion.domain.model.EmpresaActiva;

import java.util.List;

public interface AdEmpresasRepositoryPort {
    List<EmpresaActiva> listarEmpresasActivas(List<Long> listaEmpresas);
}
