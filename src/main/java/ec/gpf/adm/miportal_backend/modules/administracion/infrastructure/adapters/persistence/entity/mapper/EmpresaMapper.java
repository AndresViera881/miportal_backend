package ec.gpf.adm.miportal_backend.modules.administracion.infrastructure.adapters.persistence.entity.mapper;

import ec.gpf.adm.miportal_backend.modules.administracion.domain.model.AdEmpresa;
import ec.gpf.adm.miportal_backend.modules.administracion.infrastructure.adapters.persistence.entity.AdEmpresasEntity;
import org.springframework.stereotype.Component;

@Component
public class EmpresaMapper {
    public AdEmpresa toDomain(AdEmpresasEntity entity) {
        if (entity == null) return null;

        AdEmpresa empresa = new AdEmpresa();
        empresa.setCodigo(entity.getCodigo());
        empresa.setCampo3(entity.getCampo3());
        empresa.setCampo4(entity.getCampo4());
        empresa.setTipoEmpresa(entity.getTipoEmpresa());

        return empresa;
    }
}
