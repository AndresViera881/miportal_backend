package ec.gpf.adm.miportal_backend.modules.servicios.application.services;

import ec.gpf.adm.miportal_backend.modules.servicios.application.dto.*;
import ec.gpf.adm.miportal_backend.modules.servicios.application.dto.reporte.*;
import ec.gpf.adm.miportal_backend.modules.servicios.application.port.in.WfReportesSolicitudesServicePortUseCase;
import ec.gpf.adm.miportal_backend.modules.servicios.application.port.out.WfReportesSolicitudesRepositoryPort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class WfReportesSolicitudesService implements WfReportesSolicitudesServicePortUseCase {

    private final WfReportesSolicitudesRepositoryPort repositoryPort;

    public WfReportesSolicitudesService(WfReportesSolicitudesRepositoryPort repositoryPort) {
        this.repositoryPort = repositoryPort;
    }

    @Override
    public List<ReporteGeneralSolicitudesDto> buscarSolicitudesPorEstado(
            String fechaDesde, String fechaHasta, Long codigoEstadoSolicitud,
            Long codigoPlantilla, int fechaAtencion, int fechaSolicitud) {
        return repositoryPort.buscarSolicitudesPorEstado(fechaDesde, fechaHasta,
                codigoEstadoSolicitud, codigoPlantilla, fechaAtencion, fechaSolicitud);
    }

    @Override
    public List<ReporteGeneralSolicitudesDto> buscarSolicitudesBeneficiosPorEstado(
            String fechaDesde, String fechaHasta, Long codigoEstadoSolicitud,
            Long codigoPlantilla, int fechaAtencion, int fechaSolicitud) {
        return repositoryPort.buscarSolicitudesBeneficiosPorEstado(fechaDesde, fechaHasta,
                codigoEstadoSolicitud, codigoPlantilla, fechaAtencion, fechaSolicitud);
    }

    @Override
    public List<ReporteGeneralSolicitudesDto> reporteAhorrosAtendidos(
            String fechaDesde, String fechaHasta, Long codigoEstadoSolicitud, Long codigoPlantilla) {
        return repositoryPort.reporteAhorrosAtendidos(fechaDesde, fechaHasta,
                codigoEstadoSolicitud, codigoPlantilla);
    }

    @Override
    public List<ArchivoExcelPagareDto> reporteArchivoExcelPagar(Long codigoPlantilla, String fechaDesde, String fechaHasta, Long codigoEstadoSolicitud) {
        return repositoryPort.reporteArchivoExcelPagare(codigoPlantilla, fechaDesde,
                fechaHasta, codigoEstadoSolicitud);
    }

    @Override
    public List<DevolucionAhorrosDto> reporteDevolucionAhorros(List<String> identificaciones) {
        return repositoryPort.reporteDevolucionAhorros(identificaciones);
    }

    @Override
    public List<ReportePlanDentalDto> reporteAtendidasPlanDental(
            Long codigoPlantilla, String fechaDesde, String fechaHasta, Long codigoEstadoSolicitud) {
        return repositoryPort.reporteAtendidasPlanDental(codigoPlantilla, fechaDesde,
                fechaHasta, codigoEstadoSolicitud);
    }

    @Override
    public List<ReporteRetirosParcialesDto> reporteRetirosParciales(
            Long codigoPlantilla, String fechaDesde, String fechaHasta) {
        return repositoryPort.reporteRetirosParciales(codigoPlantilla, fechaDesde, fechaHasta);
    }

    @Override
    public List<ReporteTblAmortizacionDto> reporteTablasAmortizacion(
            Long codigoPlantilla, String fechaDesde, String fechaHasta) {
        return repositoryPort.reporteTablasAmortizacion(codigoPlantilla, fechaDesde, fechaHasta);
    }

    @Override
    public List<AfiliadosActivosPlanDentalDto> reporteAfiliadosActivos() {
        return repositoryPort.reporteAfiliadosActivos();
    }

    @Override
    public List<DetalleViveresDto> reporteDetalleViveres(
            String fechaDesde, String fechaHasta, Long codigoEstadoSolicitud,
            Long codigoPlantilla, int validacionFechaAtencion, int validacionFechaSolicitud) {
        return repositoryPort.reporteDetalleViveres(fechaDesde, fechaHasta, codigoEstadoSolicitud,
                codigoPlantilla, validacionFechaAtencion, validacionFechaSolicitud);
    }

    @Override
    public List<DetalleUniformesDto> reporteDetalleUniformes(
            Long codigoPlantilla, Long codigoEstadoSolicitud,
            String fechaDesde, String fechaHasta,
            int validacionFechaAtencion, int validacionFechaSolicitud) {
        return repositoryPort.reporteDetalleUniformes(codigoPlantilla, codigoEstadoSolicitud,
                fechaDesde, fechaHasta, validacionFechaAtencion, validacionFechaSolicitud);
    }

    @Override
    public List<ReporteCelularesDto> reporteCelularesResponse(
            Long codigoPlantilla, String fechaDesde, String fechaHasta,
            Long codigoEstadoSolicitud, Long codigoOperadora) {
        return repositoryPort.reporteCelularesResponse(codigoPlantilla, fechaDesde, fechaHasta,
                codigoEstadoSolicitud, codigoOperadora);
    }

    @Override
    public List<PrestamosConsolidadosDto> reportePrestamosConsolidados(
            Long codigoPlantilla, String fechaDesde, String fechaHasta, Long codigoEstadoSolicitud) {
        return repositoryPort.reportePrestamosConsolidados(codigoPlantilla, fechaDesde,
                fechaHasta, codigoEstadoSolicitud);
    }
}
