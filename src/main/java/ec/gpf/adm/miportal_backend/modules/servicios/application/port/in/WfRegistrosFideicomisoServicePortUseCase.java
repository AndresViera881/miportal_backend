package ec.gpf.adm.miportal_backend.modules.servicios.application.port.in;

import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfRegistrosFideicomiso;

import java.util.List;

public interface WfRegistrosFideicomisoServicePortUseCase {
    WfRegistrosFideicomiso buscarPorCodigoPersona(Long codigoPersona);
    List<WfRegistrosFideicomiso> buscarPorIdentificacion(String identificacion);
    WfRegistrosFideicomiso           guardar(WfRegistrosFideicomiso registro);
}
