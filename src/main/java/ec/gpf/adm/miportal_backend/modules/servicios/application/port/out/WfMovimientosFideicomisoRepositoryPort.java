package ec.gpf.adm.miportal_backend.modules.servicios.application.port.out;

import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfMovimientosFideicomiso;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

public interface WfMovimientosFideicomisoRepositoryPort {
    Page<WfMovimientosFideicomiso> buscarPorCodigoPersona(Long codigoPersona, Pageable pageable);
    Optional<WfMovimientosFideicomiso> buscarUltimoRegistro(Long codigoPersona);
    WfMovimientosFideicomiso          guardar(WfMovimientosFideicomiso movimiento);
    List<WfMovimientosFideicomiso> guardarLista(List<WfMovimientosFideicomiso> lista);
    Long                              cantidadAportaciones(Long codigoPersona);
}
