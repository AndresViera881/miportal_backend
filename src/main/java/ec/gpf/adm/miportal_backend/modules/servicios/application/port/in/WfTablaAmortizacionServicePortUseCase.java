package ec.gpf.adm.miportal_backend.modules.servicios.application.port.in;

import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfTablasAmortizacion;

import java.util.List;

public interface WfTablaAmortizacionServicePortUseCase {
    List<WfTablasAmortizacion> buscarTodo();
    WfTablasAmortizacion       guardar(WfTablasAmortizacion amortizacion);
}
