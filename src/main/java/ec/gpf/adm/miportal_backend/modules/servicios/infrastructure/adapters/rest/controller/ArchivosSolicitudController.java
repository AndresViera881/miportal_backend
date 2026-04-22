package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.rest.controller;

import ec.gpf.adm.miportal_backend.modules.servicios.application.dto.ResponseArchivosDto;
import ec.gpf.adm.miportal_backend.modules.servicios.application.port.in.WfArchivosSolicitudServicePortUseCase;
import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfArchivosSolicitud;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.rest.dto.request.ArchivoSolicitudRequest;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.rest.dto.request.FiltrosRequest;
import ec.gpf.adm.miportal_backend.shared.utils.InfoTransactionEntity;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.Base64;
import java.util.List;

@CrossOrigin(origins = "*", allowedHeaders = "*")
@RestController
@RequestMapping("/api/archivosSolicitud")
public class ArchivosSolicitudController {
    private static final Logger logger = LoggerFactory.getLogger(ArchivosSolicitudController.class);

    @Autowired
    private WfArchivosSolicitudServicePortUseCase archivosUseCase;

    @GetMapping("/porCodigoSolicitud/{codigoSolicitudColaborador}")
    public ResponseEntity<?> buscarporCodigoSolicitud(@PathVariable Long codigoSolicitudColaborador) {
        InfoTransactionEntity response = new InfoTransactionEntity();
        try {
            // ResponseArchivosDto ya es DTO de aplicación — se retorna directo
            List<ResponseArchivosDto> lista = archivosUseCase.buscarPorCodigoSolicitud(codigoSolicitudColaborador);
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

    @GetMapping("/consultarPorCodigo/{id}")
    public ResponseEntity<?> consultarPorCodigo(@PathVariable Long id) {
        InfoTransactionEntity response = new InfoTransactionEntity();
        WfArchivosSolicitud actual = archivosUseCase.buscarPorId(id);
        if (actual == null) {
            response.setDato(null);
            response.setMensaje("No se pudo editar, el ID: " + id + " no existe en la base de datos!");
            response.setError(null);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }
        response.setDato(actual);
        response.setMensaje("Información cargada exitósamente");
        response.setError(null);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/actualizar/{codigo}")
    public ResponseEntity<?> update(@RequestBody ArchivoSolicitudRequest request, @PathVariable Long codigo) {
        InfoTransactionEntity response = new InfoTransactionEntity();
        WfArchivosSolicitud actual = archivosUseCase.buscarPorId(codigo);
        if (actual == null) {
            response.setDato(null);
            response.setMensaje("No se pudo editar, el ID: " + codigo + " no existe en la base de datos!");
            response.setError(null);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }
        try {
            if (request.getBase64() != null) {
                String[] parts = request.getBase64().split(",");
                actual.setContenido(Base64.getDecoder().decode(parts[1]));
            }
            actual.setDescripcion(request.getDescripcion());
            actual.setNombreUsuario(request.getNombreUsuario());
            actual.setFullFileName(request.getFullFileName());
            actual.setFileName(request.getFileName());
            actual.setMimeType(request.getMimeType());
            actual.setValidacionSolicitud(request.getValidacionSolicitud());
            actual.setUsuarioValidacion(request.getUsuarioValidacion());
            WfArchivosSolicitud actualizado = archivosUseCase.guardar(actual);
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

    @GetMapping("/validarArchivoSolicitud/{codigo}/{validacion}/{usuarioValidacion}")
    public ResponseEntity<?> validarArchivoSolicitud(@PathVariable Long codigo,
                                                     @PathVariable String validacion,
                                                     @PathVariable String usuarioValidacion) {
        InfoTransactionEntity response = new InfoTransactionEntity();
        try {
            archivosUseCase.validarArchivo(codigo, validacion, usuarioValidacion);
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

    @PostMapping("/buscarContenidoCodigos")
    public ResponseEntity<?> buscarContenidoCodigos(@RequestBody FiltrosRequest filtrosRequest) {
        InfoTransactionEntity response = new InfoTransactionEntity();
        String[] arr = filtrosRequest.listaCodigosArchivos.split(",");
        List<String> codigosArchivos = new ArrayList<>();
        for (String c : arr) {
            codigosArchivos.add(c.trim());
        }
        try {
            List<WfArchivosSolicitud> lista = archivosUseCase.buscarContenidoListaCodigo(codigosArchivos);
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
