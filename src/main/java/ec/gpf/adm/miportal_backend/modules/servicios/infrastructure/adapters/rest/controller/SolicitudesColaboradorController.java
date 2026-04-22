package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.rest.controller;

import ec.gpf.adm.miportal_backend.modules.servicios.application.dto.*;
import ec.gpf.adm.miportal_backend.modules.servicios.application.port.in.*;
import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.*;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.rest.dto.request.ArchivoSolicitudRequest;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.rest.dto.request.FiltrosSolicitudesRequest;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.rest.dto.request.SolicitudDetalleRequest;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.rest.dto.request.SolicitudRequest;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.rest.mapper.SolicitudDtoMapper;
import ec.gpf.adm.miportal_backend.shared.utils.InfoTransactionEntity;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.dao.DataAccessException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;
import java.util.stream.Collectors;

@CrossOrigin(origins = "*", allowedHeaders = "*")
@RestController
@RequestMapping("/api/solicitudesColaborador")
public class SolicitudesColaboradorController {

    private static final Logger logger = LoggerFactory.getLogger(SolicitudesColaboradorController.class);

    @Autowired
    private WfSolicitudesColaboradorServicePortUseCase solicitudesUseCase;
    @Autowired private WfSolicitudesColaboradorDetServicePortUseCase solicitudesDetUseCase;
    @Autowired private WfArchivosSolicitudServicePortUseCase archivosUseCase;
    @Autowired private WfPlantillaExtraordinariaServicePortUseCase plantillaExtUseCase;
    @Autowired private WfPlantillasServicePortUseCase                 plantillasUseCase;
    @Autowired private WfCambiosEstadosSolicitudServicePortUseCase cambiosEstadosUseCase;
    @Autowired private WfRegistrosFideicomisoServicePortUseCase       registrosFideicomisoUseCase;
    @Autowired private WfMovimientosFideicomisoServicePortUseCase     movimientosUseCase;
    @Autowired private WfTablaAmortizacionServicePortUseCase          tablaAmortizacionUseCase;
    @Autowired private WfRegistrosPlanDentalServicePortUseCase        planDentalUseCase;
    @Autowired private WfCelularesEmpleadosServicePortUseCase         celularesEmpleadosUseCase;
    @Autowired private WfNumbersRaffleServicePortUseCase              raffleUseCase;
    @Autowired private SolicitudDtoMapper mapper;

    @Value("${CODIGO_PROCESO_AHORROS}")   private String CODIGO_PROCESO_AHORROS;
    @Value("${CODIGO_PROCESO_RETIROS}")   private String CODIGO_PROCESO_RETIROS;
    @Value("${CODIGO_PROCESO_PRESTAMOS}") private String CODIGO_PROCESO_PRESTAMOS;

    @GetMapping("/consultarPorCodigo/{id}")
    public ResponseEntity<?> show(@PathVariable Long id) {
        InfoTransactionEntity response = new InfoTransactionEntity();
        try {
            WfSolicitudesColaborador entity = solicitudesUseCase.buscarPorId(id);
            response.setDato(entity);
            response.setMensaje(entity == null ? "No encontrado" : "La información se ha cargado exitósamente");
            response.setError(null);
            return ResponseEntity.ok(response);
        } catch (DataAccessException e) {
            logger.error(e.getMessage());
            response.setDato(null);
            response.setMensaje("Error al realizar el query en la base de datos");
            response.setError(e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    @GetMapping("/detallePorCodigoSolicitud/{codigoSolicitud}")
    public ResponseEntity<?> detallesPorCodigoSolicitud(@PathVariable Long codigoSolicitud) {
        InfoTransactionEntity response = new InfoTransactionEntity();
        try {
            List<WfSolicitudesColaboradorDet> lista = solicitudesDetUseCase.buscarPorCodigoSolicitud(codigoSolicitud);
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

    @GetMapping("/detalleResponsePorCodigoSolicitud/{codigoSolicitud}")
    public ResponseEntity<?> buscarDetalleResponsePorCodigo(@PathVariable Long codigoSolicitud) {
        InfoTransactionEntity response = new InfoTransactionEntity();
        try {
            List<DetalleSolicitudDto> lista = solicitudesDetUseCase.listarDetallePorCodigoSolicitud(codigoSolicitud);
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

    @PostMapping("/listarPorFiltros")
    public ResponseEntity<?> listarSolicitudesFiltros(
            @RequestBody FiltrosSolicitudesRequest filtros,
            @RequestParam(defaultValue = "0")  Integer pagina,
            @RequestParam(defaultValue = "10") Integer cantidad) {
        InfoTransactionEntity response = new InfoTransactionEntity();
        Pageable pageable = PageRequest.of(pagina, cantidad);
        List<Long> estados = Arrays.stream(filtros.getEstadosSolicitud().split(","))
                .map(Long::parseLong).collect(Collectors.toList());
        Page<SolicitudesDto> lista = solicitudesUseCase.listarSolicitudesAtencionFechas(
                filtros.getSupervisorRh(), filtros.getCodigoPlantilla(), filtros.getCodigoSolicitud(),
                filtros.getIdentificacion(), filtros.getCodigoEmpresa(), estados,
                filtros.getNuevoAportante(), filtros.getFechaDesde(), filtros.getFechaHasta(), pageable);
        response.setDato(lista);
        response.setMensaje(lista == null ? "La lista de encuentra vacia." : "Se ha cargado exitosamente la información");
        response.setError(null);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/ultimoRegistro")
    public ResponseEntity<?> mostrarUltimoRegistro() {
        InfoTransactionEntity response = new InfoTransactionEntity();
        try {
            Long ultimo = solicitudesUseCase.buscarUltimoRegistro();
            return ResponseEntity.ok(ultimo);
        } catch (DataAccessException e) {
            logger.error(e.getMessage());
            response.setDato(null);
            response.setMensaje("Error al realizar el query en la base de datos");
            response.setError(e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    @GetMapping("/buscarPorPlantillaEmpleado")
    public ResponseEntity<?> buscarPorPlantillaEmpleado(@RequestParam Long codigoPlantilla,
                                                        @RequestParam Long codigoEmpleado) {
        InfoTransactionEntity response = new InfoTransactionEntity();
        try {
            List<WfSolicitudesColaborador> lista =
                    solicitudesUseCase.listarPorPlantillaEmpleado(codigoPlantilla, codigoEmpleado);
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

    @GetMapping("/solicitudesColaboradorProceso/{codigoProceso}")
    public ResponseEntity<?> listarSolicitudesColaboradorProceso(
            @PathVariable Long codigoProceso,
            @RequestParam Long codigoEmpleado,
            @RequestParam String fechaIngresoEmpresa,
            @RequestParam(defaultValue = "0")  Integer pagina,
            @RequestParam(defaultValue = "10") Integer cantidad) {
        InfoTransactionEntity response = new InfoTransactionEntity();
        Pageable pageable = PageRequest.of(pagina, cantidad);
        try {
            Page<SolicitudesColaboradorDto> lista = solicitudesUseCase.listarSolPr(
                    codigoProceso, codigoEmpleado, fechaIngresoEmpresa, pageable);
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

    @GetMapping("/solicitudesBandejaEntrada/{codigoEmpleado}")
    public ResponseEntity<?> listarSolicitudesBandejaEntrada(
            @PathVariable Long codigoEmpleado,
            @RequestParam(defaultValue = "0") String codigoProceso,
            @RequestParam(defaultValue = "0")  Integer pagina,
            @RequestParam(defaultValue = "10") Integer cantidad) {
        InfoTransactionEntity response = new InfoTransactionEntity();
        Pageable pageable = PageRequest.of(pagina, cantidad);
        List<Long> procesos = Arrays.stream(codigoProceso.split(","))
                .map(Long::parseLong).collect(Collectors.toList());
        try {
            Page<ResponseBandejaEntradaDto> solicitudes =
                    solicitudesUseCase.listarBandejaEntrada(codigoEmpleado, procesos, pageable);
            List<Long> codigosSolicitud = solicitudes.getContent().stream()
                    .map(ResponseBandejaEntradaDto::getCodigo).collect(Collectors.toList());
            List<WfCambiosEstadosSolicitud> cambiosEstados =
                    cambiosEstadosUseCase.buscarEstadosPorSolicitud(codigosSolicitud);
            Map<String, Object> resultado = new HashMap<>();
            resultado.put("solicitudes", solicitudes);
            resultado.put("cambiosEstados", cambiosEstados);
            response.setDato(resultado);
            response.setMensaje(solicitudes.isEmpty() ? "La lista se encuentra vacía" : "Información cargada exitósamente");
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

    @PostMapping("/solicitudesColaborador")
    public ResponseEntity<?> crear(@RequestBody SolicitudRequest request) {
        InfoTransactionEntity response = new InfoTransactionEntity();
        WfSolicitudesColaborador nueva = mapper.toDomain(request);
        // Gestionar beneficiarios extraordinarios
        gestionarBeneficiarios(nueva);
        try {
            solicitudesUseCase.guardar(nueva);
            guardarArchivos(nueva, request);
            if (request.getEsCesionLinea() != null && request.getEsCesionLinea() && request.getListaDetalleSolicitud() != null) {
                SolicitudDetalleRequest primer = request.getListaDetalleSolicitud().get(0);
                gestionarCesionLinea(primer, request, nueva.getCodigoEmpleado());
            }
            guardarDetalle(nueva.getCodigo(), request);
            guardarCambioEstado(nueva, request.getComentario());
            response.setDato(nueva);
            response.setMensaje("La solicitud ha sido creado con éxito!");
            response.setError(null);
            return ResponseEntity.status(HttpStatus.CREATED).body(response);
        } catch (DataAccessException e) {
            logger.error(e.getMessage());
            response.setDato(null);
            response.setMensaje("Error al realizar el query en la base de datos");
            response.setError(e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    @PostMapping("/crearSolicitudViveresRifa")
    public ResponseEntity<?> crearSolicitudViveresRifa(@RequestBody SolicitudRequest request) {
        InfoTransactionEntity response = new InfoTransactionEntity();
        WfSolicitudesColaborador nueva = mapper.toDomain(request);
        try {
            solicitudesUseCase.guardar(nueva);
            guardarArchivos(nueva, request);
            guardarDetalle(nueva.getCodigo(), request);
            guardarCambioEstado(nueva, request.getComentario());
            String codigosInsertados = "";
            if (request.getListaDetalleSolicitud() != null && !request.getListaDetalleSolicitud().isEmpty()) {
                SolicitudDetalleRequest primer = request.getListaDetalleSolicitud().get(0);
                codigosInsertados = raffleUseCase.crearNumerosRifa(
                        primer.getCantidadSolicitada(), request.getCodigoEmpleado(),
                        nueva.getNombreUsuario(), nueva.getCodigo(), "A");
            }
            response.setDato(codigosInsertados);
            response.setMensaje("La solicitud ha sido creado con éxito!:" + nueva.getComentario());
            response.setError(null);
            return ResponseEntity.status(HttpStatus.CREATED).body(response);
        } catch (DataAccessException e) {
            logger.error(e.getMessage());
            response.setDato(null);
            response.setMensaje("Error al realizar el query en la base de datos");
            response.setError(e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    @GetMapping("/consultarNumerosPorCodigoPersona/{codigoSolicitud}/{codigoPersona}")
    public ResponseEntity<?> buscarNumerosRifa(@PathVariable Long codigoSolicitud, @PathVariable Long codigoPersona) {
        InfoTransactionEntity response = new InfoTransactionEntity();
        try {
            List<WfNumbersRaffle> lista = raffleUseCase.buscarNumerosPorCodigoPersona(codigoSolicitud, codigoPersona);
            response.setDato(lista);
            response.setMensaje("La información se ha cargado exitósamente");
            response.setError(null);
            return ResponseEntity.ok(response);
        } catch (DataAccessException e) {
            logger.error(e.getMessage());
            response.setDato(null);
            response.setMensaje("Error al realizar el query en la base de datos");
            response.setError(e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    @PutMapping("/actualizarEstado/{id}")
    public ResponseEntity<?> actualizarEstado(@RequestBody SolicitudRequest request, @PathVariable Long id) {
        InfoTransactionEntity response = new InfoTransactionEntity();
        WfSolicitudesColaborador actual = solicitudesUseCase.buscarPorId(id);
        if (actual == null) {
            response.setDato(null);
            response.setMensaje("No se puede editar, el codigo: " + id + " no existe en la base de datos!");
            response.setError(null);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }
        long codigoEstadoActual = actual.getCodigoEstadoSolicitud();
        procesarCambiosEstadoCelular(request, actual);
        try {
            if (request.getFechaAtencion()     != null) actual.setFechaAtencion(new Date());
            if (request.getFechaAnulacion()    != null) actual.setFechaAnulacion(new Date());
            if (request.getFechaEntrega()      != null) actual.setFechaEntrega(request.getFechaEntrega());
            if (request.getFechaAcreditacion() != null) actual.setFechaAcreditacion(request.getFechaAcreditacion());
            actual.setUsuarioAtiende(request.getUsuarioAtiende());
            actual.setCodigoEstadoSolicitud(request.getCodigoEstadoSolicitud());
            actual.setNuevoAportante(request.getNuevoAportante());
            actual.setNotificacion(request.getNotificacion());
            actual.setComentario(request.getComentario());
            WfSolicitudesColaborador actualizada = solicitudesUseCase.guardar(actual);
            accionGuardarArchivos(request);
            if (request.getCodigoEstadoSolicitud() == 6)
                request.setNombreUsuario(actual.getNombreUsuario());
            accionGuardarCambiosEstado(codigoEstadoActual, actual, request);
            if (request.getCrearMovimientoRetiro() != null && request.getCrearMovimientoRetiro()) {
                WfMovimientosFideicomiso ultimo = movimientosUseCase.buscarUltimoRegistro(request.getCodigoEmpleado());
                movimientosUseCase.guardar(buildMovimientoRetiro(request, ultimo));
            }
            if (request.getCrearRegistroFideicomiso() != null && request.getCrearRegistroFideicomiso())
                registrosFideicomisoUseCase.guardar(buildRegistroFideicomiso(request.getCodigoEmpleado()));
            if (request.getCodigoEstadoSolicitud() == 2L
                    && request.getCodigoProceso() != null && request.getCodigoProceso() == 4L) {
                double interes = (request.getTasaInteres().doubleValue() / 100) / 12;
                List<WfTablasAmortizacion> tablas = generarTablaAmortizacion(request.getTotal(), request.getCuotaSolicitada(), interes);
                for (WfTablasAmortizacion t : tablas) {
                    t.getId().setCodigoSolicitudColaborador(request.getCodigo());
                    tablaAmortizacionUseCase.guardar(t);
                }
            }
            response.setDato(actualizada);
            response.setMensaje("La solicitud ha sido actualizado con éxito!");
            response.setError(null);
            return ResponseEntity.status(HttpStatus.CREATED).body(response);
        } catch (DataAccessException e) {
            logger.error(e.getMessage());
            response.setDato(null);
            response.setMensaje("Error al realizar el query en la base de datos");
            response.setError(e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    @PutMapping("/actualizarEstadoMasivamente")
    public ResponseEntity<?> actualizarEstadoMasivo(@RequestBody List<SolicitudRequest> requests) {
        InfoTransactionEntity response = new InfoTransactionEntity();
        WfSolicitudesColaborador ultima = null;
        Calendar cal = Calendar.getInstance();
        Date today = cal.getTime();
        cal.add(Calendar.YEAR, 1);
        Date nextYear = cal.getTime();
        for (SolicitudRequest req : requests) {
            WfSolicitudesColaborador actual = solicitudesUseCase.buscarPorId(req.getCodigo());
            try {
                if (req.getFechaAtencion()  != null) actual.setFechaAtencion(new Date());
                if (req.getFechaAnulacion() != null) actual.setFechaAnulacion(new Date());
                if (req.getFechaEntrega()   != null) actual.setFechaEntrega(req.getFechaEntrega());
                actual.setUsuarioAtiende(req.getUsuarioAtiende());
                actual.setCodigoEstadoSolicitud(req.getCodigoEstadoSolicitud());
                actual.setNuevoAportante(req.getNuevoAportante());
                actual.setNotificacion(req.getNotificacion());
                actual.setComentario(req.getComentario());
                ultima = solicitudesUseCase.guardar(actual);
                accionGuardarCambiosEstado(actual.getCodigoEstadoSolicitud(), actual, req);
                response.setDato(ultima);
                response.setMensaje("Los registros se han actualizado con éxito");
                response.setError(null);
            } catch (DataAccessException e) {
                logger.error(e.getMessage());
                response.setDato(null);
                response.setMensaje("Error al actualizar");
                response.setError(e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            }
        }
        return ultima == null
                ? ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response)
                : ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PutMapping("/actualizar/{id}")
    public ResponseEntity<?> actualizar(@RequestBody SolicitudRequest request, @PathVariable Long id) {
        InfoTransactionEntity response = new InfoTransactionEntity();
        WfSolicitudesColaborador actual = solicitudesUseCase.buscarPorId(id);
        if (actual == null) {
            response.setDato(null);
            response.setMensaje("No se editar la solicitud con codigo: " + id + " no existe en la base de datos!");
            response.setError(null);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }
        long codigoEstadoActual = actual.getCodigoEstadoSolicitud();
        try {
            // Actualizar todos los campos del domain
            WfSolicitudesColaborador updated = mapper.toDomain(request);
            updated.setCodigo(actual.getCodigo());
            WfSolicitudesColaborador actualizada = solicitudesUseCase.guardar(updated);
            solicitudesDetUseCase.eliminarDetallesSolicitudCodigo(actual.getCodigo());
            guardarDetalle(actual.getCodigo(), request);
            if (request.getBorrarArchivos() != null && request.getBorrarArchivos())
                archivosUseCase.borrarArchivosSolicitud(request.getCodigo());
            accionGuardarArchivos(request);
            accionGuardarCambiosEstado(codigoEstadoActual, actual, request);
            response.setDato(actualizada);
            response.setMensaje("El estado de la solicitud ha sido actualizado con éxito!");
            response.setError(null);
            return ResponseEntity.status(HttpStatus.CREATED).body(response);
        } catch (DataAccessException e) {
            logger.error(e.getMessage());
            response.setDato(null);
            response.setMensaje("Error al realizar el query en la base de datos");
            response.setError(e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    @GetMapping("/obtenerSolicitudesPendientes")
    public ResponseEntity<?> obtenerSolicitudesPendientes(
            @RequestParam Long codigoEmpleado,
            @RequestParam String estadosAhorro,
            @RequestParam String estadosRetiro,
            @RequestParam String estadosPrestamo) {
        InfoTransactionEntity response = new InfoTransactionEntity();
        List<Long> listAhorro    = parseLongList(estadosAhorro);
        List<Long> listRetiro    = parseLongList(estadosRetiro);
        List<Long> listPrestamos = parseLongList(estadosPrestamo);
        try {
            List<SolicitudesPendientesRegistroDto> lista = solicitudesUseCase.buscarSolicitudesPendientes(
                    Long.parseLong(CODIGO_PROCESO_AHORROS), Long.parseLong(CODIGO_PROCESO_RETIROS),
                    Long.parseLong(CODIGO_PROCESO_PRESTAMOS),
                    codigoEmpleado, listAhorro, listRetiro, listPrestamos);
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

    @GetMapping("/solicitudPorNumeroCelular/{numeroCelular}")
    public ResponseEntity<?> buscarPorNumeroCelular(@PathVariable String numeroCelular) {
        InfoTransactionEntity response = new InfoTransactionEntity();
        try {
            WfSolicitudesColaborador entity = solicitudesUseCase.buscarSolicitudNumeroCelular(numeroCelular);
            response.setDato(entity);
            response.setMensaje("Información cargada exitósamente");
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

    @PostMapping("/solicitudesColaboradorFiltros")
    public ResponseEntity<?> buscarSolicitudesColaboradorFiltros(@RequestBody FiltrosSolicitudesRequest filtros) {
        InfoTransactionEntity response = new InfoTransactionEntity();
        try {
            List<SolicitudesColaboradorDto> lista = solicitudesUseCase.listarSolicitudesPorFiltros(
                    filtros.getCodigoProceso(), filtros.getCodigoSolicitud(), filtros.getIdentificacion());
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

    // ── Helpers privados ──────────────────────────────────────────────────────

    private void gestionarBeneficiarios(WfSolicitudesColaborador nueva) {
        List<WfPlantillaExtraordinaria> retirosExt =
                plantillaExtUseCase.buscarBeneficiarios(nueva.getCodigoPlantilla());
        if (retirosExt == null || retirosExt.isEmpty()) return;
        List<WfPlantillaExtraordinaria> persona = retirosExt.stream()
                .filter(e -> nueva.getCodigoEmpleado() == e.getId().getCodigoPersona())
                .collect(Collectors.toList());
        if (persona.isEmpty()) return;
        for (WfPlantillaExtraordinaria ext : persona)
            plantillaExtUseCase.eliminarBeneficiarioPersona(
                    ext.getId().getCodigoPlantilla(), ext.getId().getCodigoPersona());
        WfPlantillas plantilla = plantillasUseCase.buscarPoId(nueva.getCodigoPlantilla());
        int restante = retirosExt.size() - persona.size();
        plantilla.setPlantillaExtraordinaria(restante > 0 ? "S" : "N");
        plantillasUseCase.guardar(plantilla);
    }

    private void guardarArchivos(WfSolicitudesColaborador nueva, SolicitudRequest request) {
        if (request.getArchivosSolicitud() == null) return;
        for (ArchivoSolicitudRequest archivo : request.getArchivosSolicitud()) {
            if (archivo.getBase64() == null) continue;
            String[] parts = archivo.getBase64().split(",");
            WfArchivosSolicitud a = new WfArchivosSolicitud();
            a.setArchivoEmergente(nueva.getCodigoEstadoSolicitud() == 1
                    && request.getCodigoProceso() != null && request.getCodigoProceso() == 4 ? "S" : "N");
            a.setCodigoSolicitudColaborador(nueva.getCodigo());
            a.setFullFileName(archivo.getFullFileName());
            a.setFileName(archivo.getFileName());
            a.setMimeType(archivo.getMimeType());
            a.setNombreUsuario(request.getNombreUsuario());
            a.setContenido(java.util.Base64.getDecoder().decode(parts[1]));
            a.setCodigoDocumento(archivo.getCodigoDocumento());
            a.setValidacionSolicitud(archivo.getValidacionSolicitud());
            archivosUseCase.guardar(a);
        }
    }

    private void accionGuardarArchivos(SolicitudRequest request) {
        if (request.getArchivosSolicitud() == null) return;
        for (ArchivoSolicitudRequest archivo : request.getArchivosSolicitud()) {
            if (archivo.getBase64() == null) continue;
            String[] parts = archivo.getBase64().split(",");
            WfArchivosSolicitud a = new WfArchivosSolicitud();
            if (archivo.getCodigo() != null) {
                a.setCodigo(archivo.getCodigo());
                a.setFechaCreacion(new Date());
            }
            a.setCodigoSolicitudColaborador(request.getCodigo());
            a.setFullFileName(archivo.getFullFileName());
            a.setFileName(archivo.getFileName());
            a.setMimeType(archivo.getMimeType());
            a.setNombreUsuario(request.getNombreUsuario());
            a.setContenido(java.util.Base64.getDecoder().decode(parts[1]));
            a.setCodigoDocumento(archivo.getCodigoDocumento());
            a.setValidacionSolicitud(archivo.getValidacionSolicitud());
            archivosUseCase.guardar(a);
        }
    }

    private void guardarDetalle(long codigoSolicitud, SolicitudRequest request) {
        if (request.getListaDetalleSolicitud() == null) return;
        long linea = 1;
        for (SolicitudDetalleRequest det : request.getListaDetalleSolicitud()) {
            solicitudesDetUseCase.guardar(mapper.toDetalleDomain(det, codigoSolicitud, linea++));
        }
    }

    private void guardarCambioEstado(WfSolicitudesColaborador solicitud, String comentario) {
        WfCambiosEstadosSolicitud cambio = new WfCambiosEstadosSolicitud();
        WfCambiosEstadoSolicitudPK pk = new WfCambiosEstadoSolicitudPK();
        int total = cambiosEstadosUseCase.buscarEstadosSolicitud(solicitud.getCodigo()).size() + 1;
        pk.setCodigo(total);
        pk.setCodigoSolicitudColaborador(solicitud.getCodigo());
        cambio.setId(pk);
        cambio.setCodigoEstadoSolicitud(solicitud.getCodigoEstadoSolicitud());
        cambio.setFecha(new Date());
        cambio.setNombreUsuario(solicitud.getNombreUsuario());
        cambio.setComentario(comentario);
        cambiosEstadosUseCase.guardar(cambio);
    }

    private void accionGuardarCambiosEstado(long codigoEstadoActual,
                                            WfSolicitudesColaborador actual,
                                            SolicitudRequest request) {
        WfCambiosEstadosSolicitud cambio = new WfCambiosEstadosSolicitud();
        WfCambiosEstadoSolicitudPK pk = new WfCambiosEstadoSolicitudPK();
        int total = cambiosEstadosUseCase.buscarEstadosSolicitud(actual.getCodigo()).size() + 1;
        pk.setCodigoSolicitudColaborador(actual.getCodigo());

        if (codigoEstadoActual == 1L && request.getCodigoProceso() != null
                && request.getCodigoProceso() == 4L && request.getCodigoEstadoSolicitud() == 30L) {
            pk.setCodigo(total); cambio.setId(pk);
            cambio.setComentario("Adjuntar documentos"); cambio.setCodigoEstadoSolicitud(12L); cambio.setFecha(new Date());
            cambio.setNombreUsuario(Boolean.TRUE.equals(request.getEsAdmin()) ? request.getUsuarioAtiende() : request.getNombreUsuario());
            cambiosEstadosUseCase.guardar(cambio); total++;
        }
        if (codigoEstadoActual == 1L && request.getCodigoProceso() != null
                && request.getCodigoProceso() == 8L && "S".equals(request.getNuevoAportante())
                && request.getCodigoEstadoSolicitud() == 2L) {
            for (long e : new long[]{17L, 30L}) {
                pk.setCodigo(total); cambio.setId(pk); cambio.setComentario(""); cambio.setCodigoEstadoSolicitud(e); cambio.setFecha(new Date());
                cambio.setNombreUsuario(Boolean.TRUE.equals(request.getEsAdmin()) ? request.getUsuarioAtiende() : request.getNombreUsuario());
                cambiosEstadosUseCase.guardar(cambio); total++;
            }
        }
        if (codigoEstadoActual == 1L && request.getCodigoProceso() != null
                && request.getCodigoProceso() == 3L && request.getCodigoEstadoSolicitud() == 2L) {
            for (long e : new long[]{17L, 8L}) {
                pk.setCodigo(total); cambio.setId(pk); cambio.setComentario(""); cambio.setCodigoEstadoSolicitud(e); cambio.setFecha(new Date());
                cambio.setNombreUsuario(Boolean.TRUE.equals(request.getEsAdmin()) ? request.getUsuarioAtiende() : request.getNombreUsuario());
                cambiosEstadosUseCase.guardar(cambio); total++;
            }
        }
        pk.setCodigo(total); pk.setCodigoSolicitudColaborador(actual.getCodigo());
        cambio.setId(pk);
        cambio.setCodigoEstadoSolicitud(actual.getCodigoEstadoSolicitud());
        cambio.setFecha(new Date());
        cambio.setNombreUsuario(Boolean.TRUE.equals(request.getEsAdmin()) ? request.getUsuarioAtiende() : request.getNombreUsuario());
        cambio.setComentario(request.getNotificacion());
        cambiosEstadosUseCase.guardar(cambio);
    }

    private void gestionarCesionLinea(SolicitudDetalleRequest detalle, SolicitudRequest request, long codigoEmpleado) {
        WfCelularesEmpleados cel = celularesEmpleadosUseCase.consultarPorNumero(detalle.getNumeroCelular());
        if (cel == null) {
            WfCelularesEmpleados nuevo = new WfCelularesEmpleados();
            nuevo.setNumeroCelular(detalle.getNumeroCelular());
            nuevo.setCodigoPersona(codigoEmpleado);
            nuevo.setAceptacion("N");
            nuevo.setModeloEquipo(detalle.getModeloEquipo());
            nuevo.setReporte(0L);
            nuevo.setActivo("S");
            nuevo.setUltimoEstadoCelular(request.getCodigoEstadoCelular());
            nuevo.setCodigoEstadoCelular(request.getCodigoEstadoCelular());
            nuevo.setCodigoProveedor(request.getCodigoProveedor());
            celularesEmpleadosUseCase.guardar(nuevo);
        } else {
            cel.setCodigoEstadoCelular(request.getCodigoEstadoCelular());
            cel.setFechaAceptacion(request.getFechaEntrega());
            cel.setAceptacion(request.getAceptacionCelular());
            cel.setFechaRenovacion(request.getFechaRenovacion());
            celularesEmpleadosUseCase.guardar(cel);
        }
    }

    private void procesarCambiosEstadoCelular(SolicitudRequest request, WfSolicitudesColaborador actual) {
        if (request.getCodigoEstadoSolicitud() == 9 && request.getCodigoProceso() != null && request.getCodigoProceso() == 2) {
            List<WfNumbersRaffle> numeros = raffleUseCase.buscarNumerosPorCodigoPersona(request.getCodigo(), request.getCodigoEmpleado());
            if (!numeros.isEmpty())
                raffleUseCase.actualizarEstadoNumero(request.getCodigoEmpleado(), request.getUsuarioAtiende(), "I");
        }
    }

    private static WfMovimientosFideicomiso buildMovimientoRetiro(SolicitudRequest r, WfMovimientosFideicomiso ultimo) {
        WfMovimientosFideicomiso m = new WfMovimientosFideicomiso();
        WfMovimientosFideicomisoPK pk = new WfMovimientosFideicomisoPK();
        pk.setCodigoPersona(ultimo.getId().getCodigoPersona());
        pk.setCodigo(ultimo.getId().getCodigo() + 1L);
        m.setId(pk);
        m.setTipoMovimiento("RET");
        m.setValor(r.getTotal());
        m.setInteres(0.00);
        m.setSaldo(ultimo.getSaldo() - r.getTotal());
        m.setPrestamo(0.00);
        m.setFechaMovimiento(new Date());
        m.setNombreUsuario(r.getNombreUsuario());
        return m;
    }

    private static WfRegistrosFideicomiso buildRegistroFideicomiso(long codigoPersona) {
        WfRegistrosFideicomiso r = new WfRegistrosFideicomiso();
        r.setCodigoPersona(codigoPersona);
        r.setFechaIngreso(new Date());
        r.setFechaSalida(null);
        r.setValorActualAhorro(0.00);
        r.setSaldoInicial(0.00);
        r.setActivo("S");
        r.setCapitalAhorrado(0.00);
        r.setInteresAhorrado(0.00);
        r.setFechaActualizacionAhorro(new Date());
        r.setSaldoPrestamoActual(0.00);
        r.setTransfiereFondos("N");
        r.setFechaActualizacionPrestamo(new Date());
        return r;
    }

    private List<Long> parseLongList(String csv) {
        return Arrays.stream(csv.split(",")).map(Long::parseLong).collect(Collectors.toList());
    }

    /** Genera tabla de amortización — misma lógica que Util.java del proyecto original */
    private List<WfTablasAmortizacion> generarTablaAmortizacion(Double capital, int plazo, Double interes) {
        List<WfTablasAmortizacion> tabla = new ArrayList<>();
        Double saldo = capital;
        Calendar fechaCuota = Calendar.getInstance();
        Double cuota = capital * interes * Math.pow(1 + interes, plazo) / (Math.pow(1 + interes, plazo) - 1);
        for (int i = 0; i < plazo; i++) {
            fechaCuota.add(Calendar.MONTH, 1);
            WfTablasAmortizacion fila = new WfTablasAmortizacion();
            WfTablasAmortizacionPK pk = new WfTablasAmortizacionPK();
            pk.setNumeroCuota(i + 1L);
            fila.setId(pk);
            Double valorInteres = saldo * interes;
            Double amortizacion = cuota - valorInteres;
            fila.setFechaCuota(fechaCuota.getTime());
            fila.setCapital(saldo);
            fila.setInteres(valorInteres);
            fila.setAlicuota(cuota);
            fila.setAmortizacion(amortizacion);
            fila.setValorActual(cuota / Math.pow(1 + interes, i + 1));
            fila.setPorcentajeMensual(amortizacion / capital * 100);
            saldo -= amortizacion;
            tabla.add(fila);
        }
        return tabla;
    }
}
