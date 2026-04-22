package ec.gpf.adm.miportal_backend.modules.servicios.application.port.out;

import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfRegistrosPlanDental;

import java.util.Optional;

public interface WfRegistrosPlanDentalRepositoryPort {
    WfRegistrosPlanDental guardar(WfRegistrosPlanDental registro);
    Optional<WfRegistrosPlanDental> buscarPorCodigo(Long codigo);
    void                            eliminar(Long codigo);
    Optional<WfRegistrosPlanDental> buscarPorCodigoPersona(Long codigoPersona);
}
