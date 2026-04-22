package ec.gpf.adm.miportal_backend.modules.administracion.infrastructure.adapters.persistence.entity.mapper;

import ec.gpf.adm.miportal_backend.modules.administracion.domain.model.AdProvincia;
import ec.gpf.adm.miportal_backend.modules.administracion.infrastructure.adapters.persistence.entity.AdProvinciasEntity;
import org.springframework.stereotype.Component;

@Component
public class ProvinciaMapper {
    public AdProvincia toDomain(AdProvinciasEntity entity) {
        if (entity == null) return null;

        AdProvincia provincia = new AdProvincia();
        provincia.setCodigo(entity.getCodigo());
        provincia.setNombre(entity.getNombre());

        return provincia;
    }
}
