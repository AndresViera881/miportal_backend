package ec.gpf.adm.miportal_backend.modules.servicios.application.services;

import ec.gpf.adm.miportal_backend.modules.servicios.application.dto.ResponseBandejaEntradaDto;
import ec.gpf.adm.miportal_backend.modules.servicios.application.dto.SolicitudesColaboradorDto;
import ec.gpf.adm.miportal_backend.modules.servicios.application.dto.SolicitudesDto;
import ec.gpf.adm.miportal_backend.modules.servicios.application.dto.SolicitudesPendientesRegistroDto;
import ec.gpf.adm.miportal_backend.modules.servicios.application.port.in.WfSolicitudesColaboradorServicePortUseCase;
import ec.gpf.adm.miportal_backend.modules.servicios.application.port.out.WfSolicitudesColaboradorRepositoryPort;
import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfSolicitudesColaborador;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class WfSolicitudesColaboradorService implements WfSolicitudesColaboradorServicePortUseCase {

    private final WfSolicitudesColaboradorRepositoryPort repositoryPort;
    public WfSolicitudesColaboradorService(WfSolicitudesColaboradorRepositoryPort repositoryPort) {
        this.repositoryPort = repositoryPort;
    }
    @Override public Long buscarUltimoRegistro() {
        return repositoryPort.buscarUltimoRegistro();
    }
    @Override public List<WfSolicitudesColaborador> listarTodas() {
        return repositoryPort.listarTodas();
    }
    @Override public List<WfSolicitudesColaborador> listarPorPlantillaEmpleado(Long cp, Long ce) {
        return repositoryPort.listarPorPlantillaEmpleado(cp, ce);
    }
    @Override public WfSolicitudesColaborador buscarSolicitudNumeroCelular(String nc) {
        return repositoryPort.buscarSolicitudNumeroCelular(nc).orElse(null);
    }
    @Override public List<SolicitudesPendientesRegistroDto> buscarSolicitudesPendientes(long pa, long pr, long pp, Long ce, List<Long> ea, List<Long> er, List<Long> ep) {
        return repositoryPort.buscarSolicitudesPendientes(pa, pr, pp, ce, ea, er, ep);
    }
    @Override public Page<WfSolicitudesColaborador> listarTodas(Pageable p) {
        return repositoryPort.listarTodas(p);
    }
    @Override public Page<SolicitudesDto> listarSolicitudesAtencionFechas(String srh, Long cp, Long cs, String id, Long ce, List<Long> e, String na, String fd, String fh, Pageable p) {
        return repositoryPort.listarSolicitudesAtencionFechas(srh, cp, cs, id, ce, e, na, fd, fh, p);
    }
    @Override public Page<SolicitudesColaboradorDto> listarSolPr(Long cp, Long ce, String fi, Pageable p) {
        return repositoryPort.listarSolPr(cp, ce, fi, p);
    }
    @Override public WfSolicitudesColaborador buscarPorId(Long id) {
        return repositoryPort.buscarPorId(id).orElse(null);
    }
    @Override public WfSolicitudesColaborador guardar(WfSolicitudesColaborador s) {
        return repositoryPort.guardar(s);
    }
    @Override public Page<ResponseBandejaEntradaDto> listarBandejaEntrada(Long cp, List<Long> cps, Pageable p) {
        return repositoryPort.listarBandejaEntrada(cp, cps, p);
    }
    @Override public List<SolicitudesColaboradorDto> listarSolicitudesPorFiltros(Long cp, Long cs, String id) {
        return repositoryPort.listarSolicitudesPorFiltros(cp, cs, id);
    }
}
