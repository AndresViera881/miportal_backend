package ec.gpf.adm.miportal_backend.modules.administracion.application.dto.response;

import ec.gpf.adm.miportal_backend.modules.administracion.domain.model.EmpresaActiva;
import org.springframework.stereotype.Component;

@Component
public class EmpresaResponseMapper {
    public EmpresaResponse toResponse(EmpresaActiva domain) {
        return new EmpresaResponseImpl(
                domain.getCodigoEmpresa(),
                domain.getFarmacias(),
                domain.getEmpresaNomina(),
                domain.getNombreEmpresa(),
                domain.getTipoEmpresa(),
                domain.getRazonSocial()
        );
    }
}
