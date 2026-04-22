package ec.gpf.adm.miportal_backend.modules.servicios.application.port.in;

import ec.gpf.adm.miportal_backend.modules.servicios.application.dto.ResponseBandejaEntradaDto;
import ec.gpf.adm.miportal_backend.modules.servicios.application.dto.SolicitudesColaboradorDto;
import ec.gpf.adm.miportal_backend.modules.servicios.application.dto.SolicitudesDto;
import ec.gpf.adm.miportal_backend.modules.servicios.application.dto.SolicitudesPendientesRegistroDto;
import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfSolicitudesColaborador;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface WfSolicitudesColaboradorServicePortUseCase {
    Long                                   buscarUltimoRegistro();
    List<WfSolicitudesColaborador>         listarTodas();
    List<WfSolicitudesColaborador> listarPorPlantillaEmpleado(Long codigoPlantilla, Long codigoEmpleado);
    WfSolicitudesColaborador               buscarSolicitudNumeroCelular(String numeroCelular);
    List<SolicitudesPendientesRegistroDto> buscarSolicitudesPendientes(long procesoAhorro, long procesoRetiro, long procesoPrestamo, Long codigoEmpleado, List<Long> estadosAhorro, List<Long> estadosRetiro, List<Long> estadosPrestamos);
    Page<WfSolicitudesColaborador> listarTodas(Pageable pageable);
    Page<SolicitudesDto>                   listarSolicitudesAtencionFechas(String supervisorRh, Long codigoPlantilla, Long codigoSolicitud, String identificacion, Long codigoEmpresa, List<Long> estados, String nuevoAportante, String fechaDesde, String fechaHasta, Pageable pageable);
    Page<SolicitudesColaboradorDto>        listarSolPr(Long codigoProceso, Long codigoEmpleado, String fechaIngresoEmpresa, Pageable pageable);
    WfSolicitudesColaborador               buscarPorId(Long id);
    WfSolicitudesColaborador               guardar(WfSolicitudesColaborador solicitud);
    Page<ResponseBandejaEntradaDto>        listarBandejaEntrada(Long codigoPersona, List<Long> codigosProceso, Pageable pageable);
    List<SolicitudesColaboradorDto>        listarSolicitudesPorFiltros(Long codigoProceso, Long codigoSolicitud, String identificacion);
}
