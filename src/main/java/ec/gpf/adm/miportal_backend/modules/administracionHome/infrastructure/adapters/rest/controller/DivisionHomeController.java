package ec.gpf.adm.miportal_backend.modules.administracionHome.infrastructure.adapters.rest.controller;

import ec.gpf.adm.miportal_backend.modules.administracionHome.application.dto.request.DivisionHomeFiltroRequest;
import ec.gpf.adm.miportal_backend.modules.administracionHome.application.dto.request.DivisionHomeRequest;
import ec.gpf.adm.miportal_backend.modules.administracionHome.application.dto.response.DivisionHomeResponseDto;
import ec.gpf.adm.miportal_backend.modules.administracionHome.application.port.in.DivisionHomeUseCase;
import ec.gpf.adm.miportal_backend.shared.utils.InfoTransactionEntity;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataAccessException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = "*", allowedHeaders = "*")
@RestController
@RequestMapping("/api/divisionHome")
public class DivisionHomeController {

    private static final Logger logger = LoggerFactory.getLogger(DivisionHomeController.class);

    // Depende del puerto, no del service concreto
    private final DivisionHomeUseCase divisionHomeUseCase;

    public DivisionHomeController(DivisionHomeUseCase divisionHomeUseCase) {
        this.divisionHomeUseCase = divisionHomeUseCase;
    }

    @PostMapping("/porFiltrosBusquedaPaginada")
    public ResponseEntity<?> buscarConFiltros(
            @RequestBody DivisionHomeFiltroRequest filtro,
            @RequestParam(value = "pagina", defaultValue = "0") Integer pagina,
            @RequestParam(value = "cantidad", defaultValue = "10") Integer cantidad) {

        InfoTransactionEntity response = new InfoTransactionEntity();
        Pageable pageable = PageRequest.of(pagina, cantidad);
        try {
            Page<DivisionHomeResponseDto> resultado =
                    divisionHomeUseCase.buscarConFiltros(filtro, pageable);
            response.setDato(resultado);
            response.setMensaje(resultado.isEmpty() ? "La lista se encuentra vacía" : "Información cargada exitósamente");
            response.setError(null);
            return new ResponseEntity<>(response, HttpStatus.OK);
        } catch (DataAccessException e) {
            logger.error(e.getMessage());
            response.setDato(null);
            response.setMensaje("Error al realizar la consulta en la base de datos");
            response.setError(e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PostMapping("/guardar")
    public ResponseEntity<?> guardar(@Valid @RequestBody DivisionHomeRequest request) {
        InfoTransactionEntity response = new InfoTransactionEntity();
        try {
            response.setDato(divisionHomeUseCase.guardar(request, request.getUsuarioActualizacion()));
            response.setMensaje("El registro ha sido creado con éxito!");
            response.setError(null);
            return new ResponseEntity<>(response, HttpStatus.CREATED);
        } catch (DataAccessException e) {
            logger.error(e.getMessage());
            response.setDato(null);
            response.setMensaje("Error al insertar en la base de datos");
            response.setError(e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @PutMapping("/actualizar/{codigo}")
    public ResponseEntity<?> actualizar(
            @Valid @RequestBody DivisionHomeRequest request,
            @PathVariable Long codigo) {

        InfoTransactionEntity response = new InfoTransactionEntity();
        try {
            response.setDato(divisionHomeUseCase.actualizar(codigo, request, request.getUsuarioActualizacion()));
            response.setMensaje("El registro ha sido actualizado con éxito!");
            response.setError(null);
            return new ResponseEntity<>(response, HttpStatus.OK);
        } catch (DataAccessException e) {
            logger.error(e.getMessage());
            response.setDato(null);
            response.setMensaje("Error al actualizar");
            response.setError(e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @DeleteMapping("/eliminar/{codigo}")
    public ResponseEntity<?> eliminar(@PathVariable Long codigo) {
        InfoTransactionEntity response = new InfoTransactionEntity();
        try {
            // Un solo llamado — la lógica de eliminar hijos está en el service
            divisionHomeUseCase.eliminar(codigo);
            response.setDato(null);
            response.setMensaje("Registro eliminado con éxito");
            response.setError(null);
            return new ResponseEntity<>(response, HttpStatus.OK);
        } catch (DataIntegrityViolationException e) {
            logger.error(e.getMessage());
            response.setDato(null);
            response.setMensaje("El registro actual está siendo utilizado en otro proceso.");
            response.setError(e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<>(response, HttpStatus.CONFLICT);
        } catch (DataAccessException e) {
            logger.error(e.getMessage());
            response.setDato(null);
            response.setMensaje("Error al eliminar el registro.");
            response.setError(e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

}
