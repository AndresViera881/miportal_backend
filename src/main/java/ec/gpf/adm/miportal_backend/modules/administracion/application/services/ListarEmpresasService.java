package ec.gpf.adm.miportal_backend.modules.administracion.application.services;

import ec.gpf.adm.miportal_backend.modules.administracion.application.port.in.ListarAdEmpresasUseCase;
import ec.gpf.adm.miportal_backend.modules.administracion.application.port.out.AdEmpresasRepositoryPort;
import ec.gpf.adm.miportal_backend.modules.administracion.domain.model.AdEmpresa;
import ec.gpf.adm.miportal_backend.modules.administracion.domain.model.EmpresaActiva;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ListarEmpresasService implements ListarAdEmpresasUseCase {
    private final AdEmpresasRepositoryPort repository;

    public ListarEmpresasService(AdEmpresasRepositoryPort repository) {
        this.repository = repository;
    }

    @Override
    public List<EmpresaActiva> listarEmpresasActivas(List<Long> listaEmpresas) {
        return repository.listarEmpresasActivas(listaEmpresas);
    }
}
