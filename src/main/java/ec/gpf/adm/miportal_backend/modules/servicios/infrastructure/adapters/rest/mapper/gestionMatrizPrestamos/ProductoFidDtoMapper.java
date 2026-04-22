package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.rest.mapper.gestionMatrizPrestamos;

import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.gestionMatrizPrestamos.WfProductoFid;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.rest.dto.request.gestionMatrizPrestamos.ProductoFidRequest;
import org.springframework.stereotype.Component;

@Component
public class ProductoFidDtoMapper {
    public WfProductoFid toDomain(ProductoFidRequest r) {
        WfProductoFid d = new WfProductoFid();
        d.setCodigoFid(r.getCodigoFid());
        d.setDescripcion(r.getDescripcion());
        d.setDestinoGeneral(r.getDestinoGeneral());
        d.setActivo(r.getActivo());
        d.setUsuarioActualizacion(r.getUsuarioActualizacion());
        return d;
    }
}
