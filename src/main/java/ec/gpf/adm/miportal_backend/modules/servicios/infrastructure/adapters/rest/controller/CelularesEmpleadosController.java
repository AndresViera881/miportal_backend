package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.rest.controller;

import ec.gpf.adm.miportal_backend.modules.servicios.application.dto.CelularesEmpleadosDto;
import ec.gpf.adm.miportal_backend.modules.servicios.application.port.in.WfCelularesEmpleadosServicePortUseCase;
import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfCelularesEmpleados;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.rest.dto.request.CelularesEmpleadosRequest;
import ec.gpf.adm.miportal_backend.shared.utils.InfoTransactionEntity;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.List;

@CrossOrigin(origins = "*", allowedHeaders = "*")
@RestController
@RequestMapping("/api/celularesEmpleados")
public class CelularesEmpleadosController {

    private static final Logger logger = LoggerFactory.getLogger(CelularesEmpleadosController.class);

    @Autowired
    private WfCelularesEmpleadosServicePortUseCase celularesEmpleadosUseCase;

    @GetMapping("/listarPorCodigoPersona/{codigoPersona}")
    public ResponseEntity<?> listarPorCodigoPersona(@PathVariable Long codigoPersona) {
        InfoTransactionEntity response = new InfoTransactionEntity();
        try {
            List<CelularesEmpleadosDto> lista = celularesEmpleadosUseCase.listarPorCodigoPersona(codigoPersona);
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

    @GetMapping("/listarTodosPorCodigoPersona/{codigoPersona}")
    public ResponseEntity<?> listarTodosPorCodigoPersona(@PathVariable Long codigoPersona) {
        InfoTransactionEntity response = new InfoTransactionEntity();
        try {
            List<CelularesEmpleadosDto> lista = celularesEmpleadosUseCase.listarTodosPorCodigoPersona(codigoPersona);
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

    @GetMapping("/listarLineasPorCodigoPersona/{codigoPersona}")
    public ResponseEntity<?> listarLineasPorCodigoPersona(@PathVariable Long codigoPersona) {
        InfoTransactionEntity response = new InfoTransactionEntity();
        try {
            List<CelularesEmpleadosDto> lista = celularesEmpleadosUseCase.listarLineasPorCodigoPersona(codigoPersona);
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

    @GetMapping("/porNumeroCelular/{numeroCelular}")
    public ResponseEntity<?> consultarPorNumeroCelular(@PathVariable String numeroCelular) {
        InfoTransactionEntity response = new InfoTransactionEntity();
        try {
            WfCelularesEmpleados celular = celularesEmpleadosUseCase.consultarPorNumero(numeroCelular);
            response.setDato(celular);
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

    @PutMapping("/cambiaraPrepago/{codigoPersona}")
    public ResponseEntity<?> cambiara(@PathVariable Long codigoPersona,
                                      @RequestBody CelularesEmpleadosRequest request) {
        InfoTransactionEntity response = new InfoTransactionEntity();
        try {
            celularesEmpleadosUseCase.cambiaraPrepagoPorAdmin(
                    new Date(), request.getUsuarioModificacion(),
                    request.getComentario(), request.getNumeroCelular());
            response.setDato(null);
            response.setMensaje("El registro ha sido actualizado con éxito!");
            response.setError(null);
            return ResponseEntity.status(HttpStatus.CREATED).body(response);
        } catch (DataAccessException e) {
            logger.error(e.getMessage());
            response.setDato(null);
            response.setMensaje("Error al actualizar");
            response.setError(e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    @PutMapping("/actualizar/{numeroCelular}")
    public ResponseEntity<?> update(@RequestBody CelularesEmpleadosRequest request,
                                    @PathVariable String numeroCelular) {
        InfoTransactionEntity response = new InfoTransactionEntity();
        WfCelularesEmpleados actual = celularesEmpleadosUseCase.consultarPorNumero(numeroCelular);
        if (actual == null) {
            response.setDato(null);
            response.setMensaje("No se pudo editar, el número " + numeroCelular + " no existe en la base de datos!");
            response.setError(null);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }
        try {
            if (request.getCodigoEstadoCelular() != null)
                actual.setCodigoEstadoCelular(request.getCodigoEstadoCelular());
            if (request.getFechaAceptacion() != null)
                actual.setFechaAceptacion(request.getFechaAceptacion());
            if (request.getFechaRenovacion() != null)
                actual.setFechaRenovacion(request.getFechaRenovacion());
            actual.setUsuarioModificacion(request.getUsuarioModificacion());
            actual.setUltimoEstadoCelular(request.getUltimoEstadoCelular());
            actual.setComentario(request.getComentario());
            actual.setActivo(request.getActivo());
            actual.setFechaModificacion(new Date());
            WfCelularesEmpleados actualizado = celularesEmpleadosUseCase.guardar(actual);
            response.setDato(actualizado);
            response.setMensaje("El registro ha sido actualizado con éxito!");
            response.setError(null);
            return ResponseEntity.status(HttpStatus.CREATED).body(response);
        } catch (DataAccessException e) {
            logger.error(e.getMessage());
            response.setDato(null);
            response.setMensaje("Error al actualizar");
            response.setError(e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    @PutMapping("/eliminarCelularEmpleado")
    public ResponseEntity<?> eliminarNumero(@RequestBody CelularesEmpleadosRequest request) {
        InfoTransactionEntity response = new InfoTransactionEntity();
        try {
            celularesEmpleadosUseCase.eliminarNumeroCelular(
                    request.getCodigoPersona(), request.getNumeroCelular());
            response.setDato(null);
            response.setMensaje("El registro ha sido actualizado con éxito!");
            response.setError(null);
            return ResponseEntity.status(HttpStatus.CREATED).body(response);
        } catch (DataAccessException e) {
            logger.error(e.getMessage());
            response.setDato(null);
            response.setMensaje("Error al actualizar");
            response.setError(e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }
}
