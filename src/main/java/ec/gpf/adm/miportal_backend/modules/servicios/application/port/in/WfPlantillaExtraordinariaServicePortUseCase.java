package ec.gpf.adm.miportal_backend.modules.servicios.application.port.in;

import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfPlantillaExtraordinaria;

import java.util.List;

public interface WfPlantillaExtraordinariaServicePortUseCase {
    WfPlantillaExtraordinaria guardar(WfPlantillaExtraordinaria plantillaExt);
    List<WfPlantillaExtraordinaria> buscarBeneficiarios(Long codigoPlantilla);
    List<WfPlantillaExtraordinaria>    buscarBeneficiariosPorCodigoPersona(Long codigoPersona);
    void                               eliminarBeneficiario(Long codigoPlantilla);
    void                               eliminarBeneficiarioPersona(Long codigoPlantilla, Long codigoPersona);
}
