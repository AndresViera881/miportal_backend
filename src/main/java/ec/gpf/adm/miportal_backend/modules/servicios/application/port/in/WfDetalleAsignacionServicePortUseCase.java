package ec.gpf.adm.miportal_backend.modules.servicios.application.port.in;

import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfDetalleAsignacion;

import java.util.List;

public interface WfDetalleAsignacionServicePortUseCase {
    List<WfDetalleAsignacion> guardarListaColaboradores(Iterable<WfDetalleAsignacion> lista);
    void                      eliminarDetalleAsignacion(Long codigoAsignacion);
}
