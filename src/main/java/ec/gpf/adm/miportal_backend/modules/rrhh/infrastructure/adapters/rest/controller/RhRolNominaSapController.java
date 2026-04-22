package ec.gpf.adm.miportal_backend.modules.rrhh.infrastructure.adapters.rest.controller;

import ec.gpf.adm.miportal_backend.modules.rrhh.application.port.in.RhRolNominaSapServicePortUseCase;
import ec.gpf.adm.miportal_backend.modules.rrhh.infrastructure.adapters.rest.dto.mapper.RrhhDtoMapper;
import ec.gpf.adm.miportal_backend.modules.rrhh.infrastructure.adapters.rest.dto.response.RhColaboradoresTotalResponseDto;
import ec.gpf.adm.miportal_backend.shared.utils.InfoTransactionEntity;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST controller para RhRolNominaSap.
 * Original mapping: /api/rh_rol_nomina
 * Preserva exactamente el endpoint, HTTP status y estructura del original.
 */

@CrossOrigin(origins = "*", allowedHeaders = "*")
@RestController
@RequestMapping("/api/rh_rol_nomina")
public class RhRolNominaSapController {

    private static final Logger logger = LoggerFactory.getLogger(RhRolNominaSapController.class);

    private final RhRolNominaSapServicePortUseCase rhRolNominaSapServicePortUseCase;
    private final RrhhDtoMapper dtoMapper;

    public RhRolNominaSapController(RhRolNominaSapServicePortUseCase rhRolNominaSapServicePortUseCase,
                                    RrhhDtoMapper dtoMapper) {
        this.rhRolNominaSapServicePortUseCase = rhRolNominaSapServicePortUseCase;
        this.dtoMapper = dtoMapper;
    }

    /**
     * Retorna la cantidad de colaboradores asignados a un supervisor.
     * Se usa para validaciones antes de cargar la lista completa.
     */
    @GetMapping("/totalColaboradores")
    public ResponseEntity<?> buscarTotalColaboradores(
            @RequestParam(value = "supervisorRh") String supervisorRh) {

        InfoTransactionEntity response = new InfoTransactionEntity();
        try {
            int total = rhRolNominaSapServicePortUseCase
                    .buscarTotalColaboradoresSupervisor(supervisorRh);

            // Retorna DTO en vez del int crudo
            RhColaboradoresTotalResponseDto dto = dtoMapper.toTotalDto(total);
            response.setDato(dto);
            response.setMensaje("Información cargada exitosamente");
            response.setError(null);
            return new ResponseEntity<>(response, HttpStatus.OK);
        } catch (DataAccessException e) {
            logger.error("Error al buscar total de colaboradores para {}: {}", supervisorRh, e.getMessage());
            response.setDato(null);
            response.setMensaje("Error al realizar la consulta en la base de datos");
            response.setError(e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    /**
     * Retorna la lista de identificaciones de los colaboradores de un supervisor.
     * El use case ya existía pero no tenía endpoint REST expuesto.
     */
    @GetMapping("/listaColaboradores")
    public ResponseEntity<?> listarColaboradores(
            @RequestParam(value = "supervisorRh") String supervisorRh) {

        InfoTransactionEntity response = new InfoTransactionEntity();
        try {
            List<String> identificaciones = rhRolNominaSapServicePortUseCase
                    .obtenerListaColaboradores(supervisorRh);

            RhColaboradoresTotalResponseDto dto = dtoMapper.toColaboradoresDto(identificaciones);
            response.setDato(dto);
            response.setMensaje(identificaciones.isEmpty()
                    ? "El supervisor no tiene colaboradores asignados"
                    : "Información cargada exitosamente");
            response.setError(null);
            return new ResponseEntity<>(response, HttpStatus.OK);
        } catch (DataAccessException e) {
            logger.error("Error al listar colaboradores para {}: {}", supervisorRh, e.getMessage());
            response.setDato(null);
            response.setMensaje("Error al realizar la consulta en la base de datos");
            response.setError(e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
