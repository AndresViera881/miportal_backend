package ec.gpf.adm.miportal_backend.modules.servicios.application.port.in;

import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfRegistrosPlanDental;

public interface WfRegistrosPlanDentalServicePortUseCase {
    WfRegistrosPlanDental  guardar(WfRegistrosPlanDental registro);
    WfRegistrosPlanDental buscarPorCodigo(Long codigo);
    void                   eliminar(Long codigo);
    WfRegistrosPlanDental  buscarPorCodigoPersona(Long codigoPersona);
}
