package ec.gpf.adm.miportal_backend.modules.redesHospitalarias.application.services;

import ec.gpf.adm.miportal_backend.modules.redesHospitalarias.application.dto.CatalogoRedesDto;
import ec.gpf.adm.miportal_backend.modules.redesHospitalarias.application.dto.RedesHospitalariasDto;
import ec.gpf.adm.miportal_backend.modules.redesHospitalarias.application.ports.in.TipoCentroSaludPortUseCase;
import ec.gpf.adm.miportal_backend.modules.redesHospitalarias.application.ports.out.TipoCentroSaludRepositoryPort;
import ec.gpf.adm.miportal_backend.modules.redesHospitalarias.domain.model.WfTipoCentroSalud;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Orquesta los casos de uso de TipoCentroSalud.
 */

@Service
public class TipoCentroSaludService implements TipoCentroSaludPortUseCase {

    private final TipoCentroSaludRepositoryPort tipoCentroSaludRepositoryPort;

    public TipoCentroSaludService(TipoCentroSaludRepositoryPort tipoCentroSaludRepositoryPort) {
        this.tipoCentroSaludRepositoryPort = tipoCentroSaludRepositoryPort;
    }

    @Override
    public WfTipoCentroSalud guardar(WfTipoCentroSalud tipoCentroSalud) {
        return tipoCentroSaludRepositoryPort.save(tipoCentroSalud);
    }

    @Override
    public WfTipoCentroSalud buscarPorCodigo(Long codigo) {
        return tipoCentroSaludRepositoryPort.findById(codigo);
    }

    @Override
    public Page<RedesHospitalariasDto> buscarFiltrosBusqueda(Long codigo, String nombre,
                                                             List<String> estadosFiltro,
                                                             Pageable pageable) {
        return tipoCentroSaludRepositoryPort.buscarFiltrosBusqueda(codigo, nombre, estadosFiltro, pageable);
    }

    @Override
    public List<CatalogoRedesDto> listarCatalogo() {
        return tipoCentroSaludRepositoryPort.listarCatalogo();
    }
}
