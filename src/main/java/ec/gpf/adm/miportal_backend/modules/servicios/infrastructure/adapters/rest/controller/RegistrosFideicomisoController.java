package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.rest.controller;

import ec.gpf.adm.miportal_backend.modules.servicios.application.dto.ActualizacionSaldosDto;
import ec.gpf.adm.miportal_backend.modules.servicios.application.port.in.WfActualizacionSaldosServicePortUseCase;
import ec.gpf.adm.miportal_backend.modules.servicios.application.port.in.WfRegistrosFideicomisoServicePortUseCase;
import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfActualizacionSaldos;
import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfRegistrosFideicomiso;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.rest.dto.request.ActualizacionSaldosRequest;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.rest.mapper.ActualizacionSaldosDtoMapper;
import ec.gpf.adm.miportal_backend.shared.utils.InfoTransactionEntity;
import org.springframework.dao.DataIntegrityViolationException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.*;

@CrossOrigin(origins = "*", allowedHeaders = "*")
@RestController
@RequestMapping("/api/registrosFideicomiso")
public class RegistrosFideicomisoController {
    private static final Logger logger = LoggerFactory.getLogger(RegistrosFideicomisoController.class);

    @Autowired
    private WfRegistrosFideicomisoServicePortUseCase registrosFideicomisoUseCase;
    @Autowired private WfActualizacionSaldosServicePortUseCase actualizacionSaldosUseCase;
    @Autowired private ActualizacionSaldosDtoMapper mapper;

    @GetMapping("/porCodigoPersona/{codigoPersona}")
    public ResponseEntity<?> buscarPorCodigoPersona(@PathVariable Long codigoPersona) {
        InfoTransactionEntity response = new InfoTransactionEntity();
        try {
            WfRegistrosFideicomiso entity = registrosFideicomisoUseCase.buscarPorCodigoPersona(codigoPersona);
            response.setDato(entity);
            response.setMensaje(entity == null ? "La lista se encuentra vacía" : "Información cargada exitósamente");
            response.setError(null);
            return ResponseEntity.ok(response);
        } catch (DataAccessException e) {
            logger.error(e.getMessage());
            response.setDato(null);
            response.setMensaje("Error al realizar el insert en la base de datos");
            response.setError(e.getMessage().concat(" : ").concat(e.getMostSpecificCause().getMessage()));
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    @GetMapping("/porIdentificacion/{identificacion}")
    public ResponseEntity<?> buscarPorIdentificacion(@PathVariable String identificacion) {
        InfoTransactionEntity response = new InfoTransactionEntity();
        try {
            List<WfRegistrosFideicomiso> lista = registrosFideicomisoUseCase.buscarPorIdentificacion(identificacion);
            response.setDato(lista);
            response.setMensaje(lista == null ? "La lista se encuentra vacía" : "Información cargada exitósamente");
            response.setError(null);
            return ResponseEntity.ok(response);
        } catch (DataAccessException e) {
            logger.error(e.getMessage());
            response.setDato(null);
            response.setMensaje("Error al realizar el insert en la base de datos");
            response.setError(e.getMessage().concat(" : ").concat(e.getMostSpecificCause().getMessage()));
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    @PostMapping("/validarDatosActualizacionSaldos")
    public ResponseEntity<?> validarDatosActualizacionSaldos(
            @RequestBody List<ActualizacionSaldosRequest> saldosRequest,
            @RequestParam String fechaActualizacion) {
        InfoTransactionEntity response = new InfoTransactionEntity();
        try {
            LocalDate fechaBase = LocalDate.parse(fechaActualizacion, DateTimeFormatter.ofPattern("yyyy-MM-dd"));
            Date fechaFinal = Date.from(
                    LocalDateTime.of(fechaBase, LocalTime.now()).atZone(ZoneId.systemDefault()).toInstant());
            List<WfActualizacionSaldos> saldos = mapper.toDomainList(saldosRequest);
            for (WfActualizacionSaldos s : saldos) s.setFecha(fechaFinal);

            actualizacionSaldosUseCase.guardarLista(saldos);
            actualizacionSaldosUseCase.actualizarSaldos();

            List<ActualizacionSaldosDto> nulos        = actualizacionSaldosUseCase.buscarNulosActualizacionSaldos();
            List<ActualizacionSaldosDto> duplicados   = actualizacionSaldosUseCase.buscarDuplicadosActualizacionSaldos();
            List<ActualizacionSaldosDto> noExistRegFid = actualizacionSaldosUseCase.buscarCodigosNoExistenteRegFid();
            List<ActualizacionSaldosDto> noExistMovFid = actualizacionSaldosUseCase.buscarCodigosNoExistentesMovFid();

            if (!noExistRegFid.isEmpty() || !noExistMovFid.isEmpty()) {
                Map<String, Object> jsonMap = new HashMap<>();
                jsonMap.put("datosNulos",         nulos.isEmpty()        ? null : nulos);
                jsonMap.put("datosDuplicados",    duplicados.isEmpty()   ? null : duplicados);
                jsonMap.put("errorRegFideicomiso", noExistRegFid.isEmpty() ? null : noExistRegFid);
                jsonMap.put("errorMovFideicomiso", noExistMovFid.isEmpty() ? null : noExistMovFid);
                response.setDato(jsonMap);
                response.setMensaje("El archivo cargado contiene errores de datos.");
                actualizacionSaldosUseCase.eliminarDatosActualizacionSaldos();
            } else {
                response.setDato(null);
                response.setMensaje("El archivo ha sido validado correctamente");
            }
            response.setError(null);
            return ResponseEntity.ok(response);
        } catch (DataAccessException e) {
            logger.error(e.getMessage());
            response.setDato(null);
            response.setMensaje("No se ha podido validar los datos del archivo");
            response.setError(e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    @PostMapping("/actualizarSaldoss/{codigo}")
    public ResponseEntity<?> actualizarSaldos(@PathVariable String codigo,
                                              @RequestBody List<ActualizacionSaldosRequest> saldosRequest) {
        InfoTransactionEntity response = new InfoTransactionEntity();
        Calendar c = new GregorianCalendar();
        String fechaMovimiento = c.get(Calendar.YEAR) + "/" + (c.get(Calendar.MONTH) + 1) + "/" + c.get(Calendar.DATE);
        try {
            actualizacionSaldosUseCase.actualizarRegistroFideicomiso();
            actualizacionSaldosUseCase.borrarUltimoMovimiento(fechaMovimiento);
            actualizacionSaldosUseCase.actualizarMovimientosFideicomiso();
            actualizacionSaldosUseCase.eliminarDatosActualizacionSaldos();
            response.setDato(null);
            response.setMensaje("Los saldos han sido actualizado correctamente!");
            response.setError(null);
            return ResponseEntity.status(HttpStatus.CREATED).body(response);
        } catch (DataAccessException e) {
            logger.error(e.getMessage());
            response.setDato(null);
            response.setMensaje("Error al realizar el insert en la base de datos");
            response.setError(e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    @PostMapping("/crearNuevoAportante/{codigoPersona}")
    public ResponseEntity<?> crearNuevoAportante(@PathVariable Long codigoPersona) {
        InfoTransactionEntity response = new InfoTransactionEntity();
        try {
            WfRegistrosFideicomiso nuevo = buildRegistroFideicomiso(codigoPersona);
            registrosFideicomisoUseCase.guardar(nuevo);
            response.setDato(nuevo);
            response.setMensaje("Se ha creado el registro del nuevo aportante con éxito!");
            response.setError(null);
            return ResponseEntity.status(HttpStatus.CREATED).body(response);
        } catch (DataAccessException e) {
            logger.error(e.getMessage());
            response.setDato(null);
            response.setMensaje("Error al realizar al insertar el registro en la base de datos");
            response.setError(e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    @DeleteMapping("/eliminarActualizacionSaldos/{codigo}")
    public ResponseEntity<?> delete(@PathVariable String codigo) {
        InfoTransactionEntity response = new InfoTransactionEntity();
        try {
            actualizacionSaldosUseCase.borrarActualizarSaldos(codigo);
            response.setDato(null);
            response.setMensaje("Registro eliminado con éxito");
            response.setError(null);
            return ResponseEntity.ok(response);
        } catch (DataIntegrityViolationException e) {
            logger.error(e.getMessage());
            response.setDato(null);
            response.setMensaje("El registro actual esta siendo utilizado en otro proceso.");
            response.setError(e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return ResponseEntity.status(HttpStatus.CONFLICT).body(response);
        } catch (DataAccessException e) {
            logger.error(e.getMessage());
            response.setDato(null);
            response.setMensaje("Error al eliminar el registro.");
            response.setError(e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    private static WfRegistrosFideicomiso buildRegistroFideicomiso(Long codigoPersona) {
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
}

