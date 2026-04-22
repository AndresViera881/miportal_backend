package ec.gpf.adm.miportal_backend.modules.servicios.application.port.out;

import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfTablasAmortizacion;

import java.util.List;

public interface WfTablasAmortizacionRepositoryPort {
    List<WfTablasAmortizacion> buscarTodo();
    WfTablasAmortizacion       guardar(WfTablasAmortizacion amortizacion);
}
