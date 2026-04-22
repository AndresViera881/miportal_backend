package ec.gpf.adm.miportal_backend.modules.servicios.application.port.in;

import ec.gpf.adm.miportal_backend.modules.servicios.application.dto.*;
import ec.gpf.adm.miportal_backend.modules.servicios.application.dto.reporte.*;

import java.util.List;

public interface WfReportesSolicitudesServicePortUseCase {
    List<ReporteGeneralSolicitudesDto> buscarSolicitudesPorEstado(String fechaDesde, String fechaHasta, Long codigoEstadoSolicitud, Long codigoPlantilla, int fechaAtencion, int fechaSolicitud);
    List<ReporteGeneralSolicitudesDto>  buscarSolicitudesBeneficiosPorEstado(String fechaDesde, String fechaHasta, Long codigoEstadoSolicitud, Long codigoPlantilla, int fechaAtencion, int fechaSolicitud);
    List<ReporteGeneralSolicitudesDto>  reporteAhorrosAtendidos(String fechaDesde, String fechaHasta, Long codigoEstadoSolicitud, Long codigoPlantilla);
    List<ArchivoExcelPagareDto>         reporteArchivoExcelPagar(Long codigoPlantilla, String fechaDesde, String fechaHasta, Long codigoEstadoSolicitud);
    List<DevolucionAhorrosDto>          reporteDevolucionAhorros(List<String> identificaciones);
    List<ReportePlanDentalDto>          reporteAtendidasPlanDental(Long codigoPlantilla, String fechaDesde, String fechaHasta, Long codigoEstadoSolicitud);
    List<ReporteRetirosParcialesDto>    reporteRetirosParciales(Long codigoPlantilla, String fechaDesde, String fechaHasta);
    List<ReporteTblAmortizacionDto>     reporteTablasAmortizacion(Long codigoPlantilla, String fechaDesde, String fechaHasta);
    List<AfiliadosActivosPlanDentalDto> reporteAfiliadosActivos();
    List<DetalleViveresDto>             reporteDetalleViveres(String fechaDesde, String fechaHasta, Long codigoEstadoSolicitud, Long codigoPlantilla, int validacionFechaAtencion, int validacionFechaSolicitud);
    List<DetalleUniformesDto>           reporteDetalleUniformes(Long codigoPlantilla, Long codigoEstadoSolicitud, String fechaDesde, String fechaHasta, int validacionFechaAtencion, int validacionFechaSolicitud);
    List<ReporteCelularesDto>           reporteCelularesResponse(Long codigoPlantilla, String fechaDesde, String fechaHasta, Long codigoEstadoSolicitud, Long codigoOperadora);
    List<PrestamosConsolidadosDto>      reportePrestamosConsolidados(Long codigoPlantilla, String fechaDesde, String fechaHasta, Long codigoEstadoSolicitud);
}
