package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.rest.controller;

import ec.gpf.adm.miportal_backend.modules.servicios.application.port.in.WfMovimientosFideicomisoServicePortUseCase;
import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfMovimientosFideicomiso;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.rest.dto.response.MovimientosFideicomisoResponseDto;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.rest.mapper.MovimientosFideicomisoDtoMapper;
import ec.gpf.adm.miportal_backend.shared.utils.InfoTransactionEntity;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = "*", allowedHeaders = "*")
@RestController
@RequestMapping("/api/fideicomiso")
public class MovimientosFideicomisoController {

    private static final Logger logger = LoggerFactory.getLogger(MovimientosFideicomisoController.class);

    @Autowired
    private WfMovimientosFideicomisoServicePortUseCase movimientosUseCase;
    @Autowired private MovimientosFideicomisoDtoMapper mapper;

    @GetMapping("/listarMovimientosFideicomiso")
    public ResponseEntity<?> listarMovimientosfideicomiso(
            @RequestParam(defaultValue = "0") Long codigoPersona,
            @RequestParam(defaultValue = "0")  Integer pagina,
            @RequestParam(defaultValue = "10") Integer cantidad) {
        InfoTransactionEntity response = new InfoTransactionEntity();
        Pageable pageable = PageRequest.of(pagina, cantidad);
        try {
            Page<WfMovimientosFideicomiso> lista = movimientosUseCase.buscarPorCodigoPersona(codigoPersona, pageable);
            Page<MovimientosFideicomisoResponseDto> dtoPage = lista.map(mapper::toDto);
            response.setDato(dtoPage);
            response.setMensaje(dtoPage.isEmpty() ? "La lista se encuentra vacía" : "Información cargada exitósamente");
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

    @GetMapping("/buscarUltimoMovimiento/{codigoPersona}")
    public ResponseEntity<?> buscarUltimoMovimiento(@PathVariable Long codigoPersona) {
        InfoTransactionEntity response = new InfoTransactionEntity();
        try {
            WfMovimientosFideicomiso ultimo = movimientosUseCase.buscarUltimoRegistro(codigoPersona);
            response.setDato(ultimo != null ? mapper.toDto(ultimo) : null);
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

    @GetMapping("/cantidadAportaciones/{codigoPersona}")
    public ResponseEntity<?> contarAportaciones(@PathVariable Long codigoPersona) {
        InfoTransactionEntity response = new InfoTransactionEntity();
        try {
            Long cantidad = movimientosUseCase.cantidadAportaciones(codigoPersona);
            response.setDato(cantidad);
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

}
