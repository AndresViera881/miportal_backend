package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.rest.controller;

import ec.gpf.adm.miportal_backend.modules.servicios.application.dto.*;
import ec.gpf.adm.miportal_backend.modules.servicios.application.dto.reporte.*;
import ec.gpf.adm.miportal_backend.modules.servicios.application.port.in.WfReportesSolicitudesServicePortUseCase;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.rest.dto.request.FiltrosSolicitudesRequest;
import ec.gpf.adm.miportal_backend.shared.utils.InfoTransactionEntity;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.List;

@CrossOrigin(origins = "*", allowedHeaders = "*")
@RestController
@RequestMapping("/api/reportes")
public class ReportesController {

    private static final Logger logger = LoggerFactory.getLogger(ReportesController.class);

    @Autowired
    private WfReportesSolicitudesServicePortUseCase reportesUseCase;

    @PostMapping("/archivoExcelPagare")
    public ResponseEntity<?> reporteArchivoExcelPagare(@RequestBody FiltrosSolicitudesRequest filtros) {
        InfoTransactionEntity response = new InfoTransactionEntity();
        try {
            List<ArchivoExcelPagareDto> lista = reportesUseCase.reporteArchivoExcelPagar(
                    filtros.getCodigoPlantilla(), filtros.getFechaDesde(), filtros.getFechaHasta(),
                    Long.parseLong(filtros.getEstadosSolicitud()));
            response.setDato(lista);
            response.setMensaje(lista.isEmpty() ? "La lista se encuentra vacía" : "Información cargada exitósamente");
            response.setError(null);
            return ResponseEntity.ok(response);
        } catch (DataAccessException e) {
            response.setDato(null);
            response.setMensaje("Error al realizar la consulta en la base de datos");
            response.setError(e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    @PostMapping("/solicitudesPorEstado")
    public ResponseEntity<?> reportarSolicitudesPorEstado(@RequestBody FiltrosSolicitudesRequest filtros) {
        InfoTransactionEntity response = new InfoTransactionEntity();
        try {
            List<ReporteGeneralSolicitudesDto> lista = reportesUseCase.buscarSolicitudesPorEstado(
                    filtros.getFechaDesde(), filtros.getFechaHasta(),
                    Long.parseLong(filtros.getEstadosSolicitud()), filtros.getCodigoPlantilla(),
                    Boolean.TRUE.equals(filtros.getFiltrarFechaAtencion()) ? 1 : 0,
                    !Boolean.TRUE.equals(filtros.getFiltrarFechaAtencion()) ? 1 : 0);
            response.setDato(lista);
            response.setMensaje(lista.isEmpty() ? "La lista se encuentra vacía" : "Información cargada exitósamente");
            response.setError(null);
            return ResponseEntity.ok(response);
        } catch (DataAccessException e) {
            response.setDato(null);
            response.setMensaje("Error al realizar la consulta en la base de datos");
            response.setError(e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    @PostMapping("/solicitudesBeneficiosPorEstado")
    public ResponseEntity<?> reportarSolicitudesBeneficiosPorEstado(@RequestBody FiltrosSolicitudesRequest filtros) {
        InfoTransactionEntity response = new InfoTransactionEntity();
        try {
            List<ReporteGeneralSolicitudesDto> lista = reportesUseCase.buscarSolicitudesBeneficiosPorEstado(
                    filtros.getFechaDesde(), filtros.getFechaHasta(),
                    Long.parseLong(filtros.getEstadosSolicitud()), filtros.getCodigoPlantilla(),
                    Boolean.TRUE.equals(filtros.getFiltrarFechaAtencion()) ? 1 : 0,
                    !Boolean.TRUE.equals(filtros.getFiltrarFechaAtencion()) ? 1 : 0);
            response.setDato(lista);
            response.setMensaje(lista.isEmpty() ? "La lista se encuentra vacía" : "Información cargada exitósamente");
            response.setError(null);
            return ResponseEntity.ok(response);
        } catch (DataAccessException e) {
            response.setDato(null);
            response.setMensaje("Error al realizar la consulta en la base de datos");
            response.setError(e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    @PostMapping("/solicitudesAhorrosAtendidas")
    public ResponseEntity<?> reportarAhorrosAtendidos(@RequestBody FiltrosSolicitudesRequest filtros) {
        InfoTransactionEntity response = new InfoTransactionEntity();
        try {
            List<ReporteGeneralSolicitudesDto> lista = reportesUseCase.reporteAhorrosAtendidos(
                    filtros.getFechaDesde(), filtros.getFechaHasta(),
                    Long.parseLong(filtros.getEstadosSolicitud()), filtros.getCodigoPlantilla());
            response.setDato(lista);
            response.setMensaje(lista.isEmpty() ? "La lista se encuentra vacía" : "Información cargada exitósamente");
            response.setError(null);
            return ResponseEntity.ok(response);
        } catch (DataAccessException e) {
            logger.error(e.getMessage());
            response.setDato(null);
            response.setMensaje("Error al realizar la consulta en la base de datos");
            response.setError(e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    @PostMapping("/devolucionAhorros")
    public ResponseEntity<?> reportarDevolucionAhorros(
            @RequestParam(defaultValue = "") String identificaciones) {
        InfoTransactionEntity response = new InfoTransactionEntity();
        List<String> lista = Arrays.asList(identificaciones.split(","));
        List<DevolucionAhorrosDto> resultado = reportesUseCase.reporteDevolucionAhorros(lista);
        response.setDato(resultado);
        response.setMensaje(resultado == null ? "La lista de encuentra vacia." : "Se ha cargado exitosamente la información");
        response.setError(null);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/reportePlanDental")
    public ResponseEntity<?> reportePlanDental(@RequestBody FiltrosSolicitudesRequest filtros) {
        InfoTransactionEntity response = new InfoTransactionEntity();
        try {
            List<ReportePlanDentalDto> lista = reportesUseCase.reporteAtendidasPlanDental(
                    filtros.getCodigoPlantilla(), filtros.getFechaDesde(), filtros.getFechaHasta(),
                    Long.parseLong(filtros.getEstadosSolicitud()));
            response.setDato(lista);
            response.setMensaje(lista.isEmpty() ? "La lista se encuentra vacía" : "Información cargada exitósamente");
            response.setError(null);
            return ResponseEntity.ok(response);
        } catch (DataAccessException e) {
            logger.error(e.getMessage());
            response.setDato(null);
            response.setMensaje("Error al realizar la consulta en la base de datos");
            response.setError(e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    @GetMapping("/afiliadosActivosPlanDental")
    public ResponseEntity<?> reporteAfiliadosActivosPD() {
        InfoTransactionEntity response = new InfoTransactionEntity();
        try {
            List<AfiliadosActivosPlanDentalDto> lista = reportesUseCase.reporteAfiliadosActivos();
            response.setDato(lista);
            response.setMensaje(lista.isEmpty() ? "La lista se encuentra vacía" : "Información cargada exitósamente");
            response.setError(null);
            return ResponseEntity.ok(response);
        } catch (DataAccessException e) {
            logger.error(e.getMessage());
            response.setDato(null);
            response.setMensaje("Error al realizar la consulta en la base de datos");
            response.setError(e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    @PostMapping("/retirosParciales")
    public ResponseEntity<?> retirosParciales(@RequestBody FiltrosSolicitudesRequest filtros) {
        InfoTransactionEntity response = new InfoTransactionEntity();
        try {
            List<ReporteRetirosParcialesDto> lista = reportesUseCase.reporteRetirosParciales(
                    filtros.getCodigoPlantilla(), filtros.getFechaDesde(), filtros.getFechaHasta());
            response.setDato(lista);
            response.setMensaje(lista.isEmpty() ? "La lista se encuentra vacía" : "Información cargada exitósamente");
            response.setError(null);
            return ResponseEntity.ok(response);
        } catch (DataAccessException e) {
            logger.error(e.getMessage());
            response.setDato(null);
            response.setMensaje("Error al realizar la consulta en la base de datos");
            response.setError(e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    @PostMapping("/tablasAmortizacion")
    public ResponseEntity<?> tablasAmortizacion(@RequestBody FiltrosSolicitudesRequest filtros) {
        InfoTransactionEntity response = new InfoTransactionEntity();
        try {
            List<ReporteTblAmortizacionDto> lista = reportesUseCase.reporteTablasAmortizacion(
                    filtros.getCodigoPlantilla(), filtros.getFechaDesde(), filtros.getFechaHasta());
            response.setDato(lista);
            response.setMensaje(lista.isEmpty() ? "La lista se encuentra vacía" : "Información cargada exitósamente");
            response.setError(null);
            return ResponseEntity.ok(response);
        } catch (DataAccessException e) {
            logger.error(e.getMessage());
            response.setDato(null);
            response.setMensaje("Error al realizar la consulta en la base de datos");
            response.setError(e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    @PostMapping("/detalleViveres")
    public ResponseEntity<?> detalleViveres(@RequestBody FiltrosSolicitudesRequest filtros) {
        InfoTransactionEntity response = new InfoTransactionEntity();
        try {
            List<DetalleViveresDto> lista = reportesUseCase.reporteDetalleViveres(
                    filtros.getFechaDesde(), filtros.getFechaHasta(),
                    Long.parseLong(filtros.getEstadosSolicitud()), filtros.getCodigoPlantilla(),
                    Boolean.TRUE.equals(filtros.getFiltrarFechaAtencion()) ? 1 : 0,
                    !Boolean.TRUE.equals(filtros.getFiltrarFechaAtencion()) ? 1 : 0);
            response.setDato(lista);
            response.setMensaje(lista.isEmpty() ? "La lista se encuentra vacía" : "Información cargada exitósamente");
            response.setError(null);
            return ResponseEntity.ok(response);
        } catch (DataAccessException e) {
            logger.error(e.getMessage());
            response.setDato(null);
            response.setMensaje("Error al realizar la consulta en la base de datos");
            response.setError(e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    @PostMapping("/detalleUniformes")
    public ResponseEntity<?> detalleUniformes(@RequestBody FiltrosSolicitudesRequest filtros) {
        InfoTransactionEntity response = new InfoTransactionEntity();
        try {
            List<DetalleUniformesDto> lista = reportesUseCase.reporteDetalleUniformes(
                    filtros.getCodigoPlantilla(), Long.parseLong(filtros.getEstadosSolicitud()),
                    filtros.getFechaDesde(), filtros.getFechaHasta(),
                    Boolean.TRUE.equals(filtros.getFiltrarFechaAtencion()) ? 1 : 0,
                    !Boolean.TRUE.equals(filtros.getFiltrarFechaAtencion()) ? 1 : 0);
            response.setDato(lista);
            response.setMensaje(lista.isEmpty() ? "La lista se encuentra vacía" : "Información cargada exitósamente");
            response.setError(null);
            return ResponseEntity.ok(response);
        } catch (DataAccessException e) {
            logger.error(e.getMessage());
            response.setDato(null);
            response.setMensaje("Error al realizar la consulta en la base de datos");
            response.setError(e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    @PostMapping("/solicitudesAtendidasCelulares")
    public ResponseEntity<?> reportarSolicitudesAtendidasCelulares(@RequestBody FiltrosSolicitudesRequest filtros) {
        InfoTransactionEntity response = new InfoTransactionEntity();
        try {
            List<ReporteCelularesDto> lista = reportesUseCase.reporteCelularesResponse(
                    filtros.getCodigoPlantilla(), filtros.getFechaDesde(), filtros.getFechaHasta(),
                    Long.parseLong(filtros.getEstadosSolicitud()), filtros.getCodigoOperadora());
            response.setDato(lista);
            response.setMensaje(lista.isEmpty() ? "La lista se encuentra vacía" : "Información cargada exitósamente");
            response.setError(null);
            return ResponseEntity.ok(response);
        } catch (DataAccessException e) {
            logger.error(e.getMessage());
            response.setDato(null);
            response.setMensaje("Error al realizar la consulta en la base de datos");
            response.setError(e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    @PostMapping("/prestamosConsolidados")
    public ResponseEntity<?> prestamosConsolidados(@RequestBody FiltrosSolicitudesRequest filtros) {
        InfoTransactionEntity response = new InfoTransactionEntity();
        try {
            List<PrestamosConsolidadosDto> lista = reportesUseCase.reportePrestamosConsolidados(
                    filtros.getCodigoPlantilla(), filtros.getFechaDesde(), filtros.getFechaHasta(),
                    Long.parseLong(filtros.getEstadosSolicitud()));
            response.setDato(lista);
            response.setMensaje(lista.isEmpty() ? "La lista se encuentra vacía" : "Información cargada exitósamente");
            response.setError(null);
            return ResponseEntity.ok(response);
        } catch (DataAccessException e) {
            logger.error(e.getMessage());
            response.setDato(null);
            response.setMensaje("Error al realizar la consulta en la base de datos");
            response.setError(e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }
}
