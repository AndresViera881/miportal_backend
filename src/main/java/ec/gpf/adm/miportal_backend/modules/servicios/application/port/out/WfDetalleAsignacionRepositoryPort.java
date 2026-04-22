package ec.gpf.adm.miportal_backend.modules.servicios.application.port.out;

import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfDetalleAsignacion;

import java.util.List;

public interface WfDetalleAsignacionRepositoryPort {
    List<WfDetalleAsignacion> guardarListaColaboradores(Iterable<WfDetalleAsignacion> lista);
    void                      eliminarDetalleAsignacion(Long codigoAsignacion);
}
