package ec.gpf.adm.miportal_backend.modules.servicios.application.port.out;

import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfRegistrosFideicomiso;

import java.util.List;
import java.util.Optional;

public interface WfRegistrosFideicomisoRepositoryPort {
    Optional<WfRegistrosFideicomiso> buscarPorCodigoPersona(Long codigoPersona);
    List<WfRegistrosFideicomiso> buscarPorIdentificacion(String identificacion);
    WfRegistrosFideicomiso           guardar(WfRegistrosFideicomiso registro);
}
