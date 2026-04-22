package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.rest.controller;

import ec.gpf.adm.miportal_backend.modules.servicios.application.dto.CambiosEstadosSolicitudDto;
import ec.gpf.adm.miportal_backend.modules.servicios.application.port.in.WfCambiosEstadosSolicitudServicePortUseCase;
import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfCambiosEstadosSolicitud;
import ec.gpf.adm.miportal_backend.shared.utils.InfoTransactionEntity;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "*", allowedHeaders = "*")
@RestController
@RequestMapping("/api/cambiosEstadosSolicitud")
public class CambiosEstadosSolicitudController {
    private static final Logger logger = LoggerFactory.getLogger(CambiosEstadosSolicitudController.class);

    @Autowired
    private WfCambiosEstadosSolicitudServicePortUseCase cambiosEstadosUseCase;

    @GetMapping("/porCodigoSolicitudColaborador/{codigoSolicitudColaborador}")
    public ResponseEntity<?> cambiosEstadosSolicitudColaborador(@PathVariable Long codigoSolicitudColaborador) {
        InfoTransactionEntity response = new InfoTransactionEntity();
        try {
            List<WfCambiosEstadosSolicitud> lista =
                    cambiosEstadosUseCase.buscarEstadosSolicitud(codigoSolicitudColaborador);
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

    @GetMapping("/porSolicitud/{codigoSolicitudColaborador}")
    public ResponseEntity<?> cambiosEstadosSolicitudResponse(@PathVariable Long codigoSolicitudColaborador) {
        InfoTransactionEntity response = new InfoTransactionEntity();
        try {
            // El UseCase retorna CambiosEstadosSolicitudDto (projection con descripción del estado)
            List<CambiosEstadosSolicitudDto> lista =
                    cambiosEstadosUseCase.buscarEstadosSolicitudResponse(codigoSolicitudColaborador);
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
