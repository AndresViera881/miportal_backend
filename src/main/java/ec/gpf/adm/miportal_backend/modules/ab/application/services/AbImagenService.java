package ec.gpf.adm.miportal_backend.modules.ab.application.services;

import ec.gpf.adm.miportal_backend.modules.ab.application.port.in.AbImagenServicePort;
import ec.gpf.adm.miportal_backend.modules.ab.application.port.out.AbImagenRepositoryPort;
import ec.gpf.adm.miportal_backend.modules.ab.domain.model.AbImagen;
import ec.gpf.adm.miportal_backend.modules.ab.domain.model.AbImagenId;
import org.springframework.stereotype.Service;

/**
 * Orquesta los casos de uso de Imagen.
 * Solo depende del output port — nunca toca JPA directamente.
 */
@Service
public class AbImagenService implements AbImagenServicePort{

    private final AbImagenRepositoryPort repositoryPort;

    public AbImagenService(AbImagenRepositoryPort repositoryPort) {
        this.repositoryPort = repositoryPort;
    }

    @Override
    public AbImagen findOneByUsername(String usuario) {
        return repositoryPort.findOneByUsername(usuario);
    }

    @Override
    public AbImagen findById(AbImagenId id) {
        return repositoryPort.findById(id);
    }

    @Override
    public AbImagen guardar(AbImagen imagen) {
        // input port dice guardar(), output port dice save() — se traducen aquí
        return repositoryPort.save(imagen);
    }
}
