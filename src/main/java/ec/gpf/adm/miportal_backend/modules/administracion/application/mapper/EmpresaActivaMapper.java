package ec.gpf.adm.miportal_backend.modules.administracion.application.mapper;

import ec.gpf.adm.miportal_backend.modules.administracion.application.dto.response.EmpresaResponse;
import ec.gpf.adm.miportal_backend.modules.administracion.domain.model.EmpresaActiva;
import org.springframework.stereotype.Component;

@Component
public class EmpresaActivaMapper {
    public EmpresaActiva fromProjection(EmpresaResponse r) {
        if (r == null) return null;

        return new EmpresaActiva(
                r.getCodigoEmpresa(),
                r.getFarmacias(),
                r.getEmpresaNomina(),
                r.getNombreEmpresa(),
                r.getTipoEmpresa(),
                r.getRazonSocial()
        );
    }
}
