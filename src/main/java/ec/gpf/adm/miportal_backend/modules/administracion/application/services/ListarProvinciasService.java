package ec.gpf.adm.miportal_backend.modules.administracion.application.services;

import ec.gpf.adm.miportal_backend.modules.administracion.application.port.out.AdProvinciasRepositoryPort;
import ec.gpf.adm.miportal_backend.modules.administracion.application.port.in.ListarAdProvinciasUseCase;
import ec.gpf.adm.miportal_backend.modules.administracion.domain.model.AdProvincia;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ListarProvinciasService implements ListarAdProvinciasUseCase{
    private final AdProvinciasRepositoryPort repository;

    public ListarProvinciasService(AdProvinciasRepositoryPort repository) {
        this.repository = repository;
    }

    @Override
    public List<AdProvincia> ejecutar() {
        return repository.listarProvincias();
    }
}
