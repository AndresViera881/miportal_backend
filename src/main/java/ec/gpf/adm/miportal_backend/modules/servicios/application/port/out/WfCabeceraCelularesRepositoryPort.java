package ec.gpf.adm.miportal_backend.modules.servicios.application.port.out;

import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfCabeceraCelulares;

public interface WfCabeceraCelularesRepositoryPort {
    WfCabeceraCelulares guardar(WfCabeceraCelulares cabeceraCelulares);
}
