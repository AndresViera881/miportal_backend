package ec.gpf.adm.miportal_backend.modules.vitalcard.infrastructure.adapters.rest.controller;

import ec.gpf.adm.miportal_backend.modules.vitalcard.application.dto.TransaccionesTarjetaDto;
import ec.gpf.adm.miportal_backend.modules.vitalcard.application.port.in.VcTarjetasServicePortUseCase;
import ec.gpf.adm.miportal_backend.modules.vitalcard.application.port.in.VcTransaccionesServicePortUseCase;
import ec.gpf.adm.miportal_backend.modules.vitalcard.domain.model.VcTarjetas;
import ec.gpf.adm.miportal_backend.modules.vitalcard.infrastructure.adapters.rest.controller.dto.mapper.VitalcardDtoMapper;
import ec.gpf.adm.miportal_backend.modules.vitalcard.infrastructure.adapters.rest.controller.dto.response.TransaccionesTarjetaResponseDto;
import ec.gpf.adm.miportal_backend.modules.vitalcard.infrastructure.adapters.rest.controller.dto.response.VcTarjetasResponseDto;
import ec.gpf.adm.miportal_backend.shared.utils.InfoTransactionEntity;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST controller para el módulo Vitalcard.
 * Mapping: /api/tarjetas — 3 endpoints GET, todos de solo lectura.
 */
@CrossOrigin(origins = "*", allowedHeaders = "*")
@RestController
@RequestMapping("/api/tarjetas")
public class VitalcardController {
    private static final Logger logger = LoggerFactory.getLogger(VitalcardController.class);

    private final VcTarjetasServicePortUseCase      vcTarjetasServicePort;
    private final VcTransaccionesServicePortUseCase vcTransaccionesServicePort;
    private final VitalcardDtoMapper mapper;

    public VitalcardController(VcTarjetasServicePortUseCase vcTarjetasServicePort,
                               VcTransaccionesServicePortUseCase vcTransaccionesServicePort,
                               VitalcardDtoMapper mapper) {
        this.vcTarjetasServicePort      = vcTarjetasServicePort;
        this.vcTransaccionesServicePort = vcTransaccionesServicePort;
        this.mapper                     = mapper;
    }

    /**
     * GET /api/tarjetas/tarjetasPorEmpleado/{codigoPersona}
     * Retorna las tarjetas VCON activas (estado_tarjeta=1) de un empleado.
     */
    @GetMapping("/tarjetasPorEmpleado/{codigoPersona}")
    public ResponseEntity<?> buscarTarjetasPorEmpleado(@PathVariable Long codigoPersona) {
        InfoTransactionEntity response = new InfoTransactionEntity();
        try {
            List<VcTarjetas> lista = vcTarjetasServicePort.buscarTarjetasEmpleado(codigoPersona);
            List<VcTarjetasResponseDto> dtoList = mapper.toDtoList(lista);
            response.setDato(dtoList);
            response.setMensaje(dtoList.isEmpty()
                    ? "La lista se encuentra vacía"
                    : "Información cargada exitósamente");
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

    /**
     * GET /api/tarjetas/consultarTransaccionesTarjeta
     * Retorna las transacciones de una tarjeta filtradas por mes y año.
     */
    @GetMapping("/consultarTransaccionesTarjeta")
    public ResponseEntity<?> consultarTransaccionesTarjeta(
            @RequestParam String numeroTarjeta,
            @RequestParam String mesConsulta,
            @RequestParam String anioConsulta) {
        InfoTransactionEntity response = new InfoTransactionEntity();
        try {
            List<TransaccionesTarjetaDto> lista =
                    vcTransaccionesServicePort.buscarTransaccionesTarjeta(
                            numeroTarjeta, mesConsulta, anioConsulta);
            List<TransaccionesTarjetaResponseDto> dtoList = mapper.toDtoTransList(lista);
            response.setDato(dtoList);
            response.setMensaje(dtoList.isEmpty()
                    ? "La lista se encuentra vacía"
                    : "Información cargada exitósamente");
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

    /**
     * GET /api/tarjetas/consultarCuposTarjetasEmpleado
     * Retorna los cupos utilizados de las tarjetas de un empleado en un mes/año.
     */
    @GetMapping("/consultarCuposTarjetasEmpleado")
    public ResponseEntity<?> consultarCuposTarjetasEmpleado(
            @RequestParam String identificacion,
            @RequestParam String mesConsulta,
            @RequestParam String anioConsulta) {
        InfoTransactionEntity response = new InfoTransactionEntity();
        try {
            List<TransaccionesTarjetaDto> lista =
                    vcTransaccionesServicePort.buscarCuposTarjetasEmpleado(
                            identificacion, mesConsulta, anioConsulta);
            List<TransaccionesTarjetaResponseDto> dtoList = mapper.toDtoTransList(lista);
            response.setDato(dtoList);
            response.setMensaje(dtoList.isEmpty()
                    ? "La lista se encuentra vacía"
                    : "Información cargada exitósamente");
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
