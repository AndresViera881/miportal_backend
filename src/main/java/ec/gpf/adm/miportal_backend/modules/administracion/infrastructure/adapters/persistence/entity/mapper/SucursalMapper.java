package ec.gpf.adm.miportal_backend.modules.administracion.infrastructure.adapters.persistence.entity.mapper;

import ec.gpf.adm.miportal_backend.modules.administracion.domain.model.AdSucursal;
import ec.gpf.adm.miportal_backend.modules.administracion.infrastructure.adapters.persistence.entity.AdSucursalesEntity;
import org.springframework.stereotype.Component;

@Component
public class SucursalMapper {
    public AdSucursal toDomain(AdSucursalesEntity entity) {
        if (entity == null) return null;

        AdSucursal sucursal = new AdSucursal();
        sucursal.setCodigo(entity.getCodigo());
        sucursal.setNombre(entity.getNombre());
        sucursal.setEmpresa(entity.getEmpresa());
        sucursal.setInstalaRRHH(entity.getInstalaRRHH());
        sucursal.setCampo7(entity.getCampo7());

        return sucursal;
    }
}
