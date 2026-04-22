package ec.gpf.adm.miportal_backend.modules.administracionHome.infrastructure.adapters.rest.controller;

import ec.gpf.adm.miportal_backend.modules.administracionHome.application.dto.request.AdminHomeFiltroRequest;
import ec.gpf.adm.miportal_backend.modules.administracionHome.application.dto.request.AdminHomeRequest;
import ec.gpf.adm.miportal_backend.modules.administracionHome.application.dto.response.AdminHomeResponseDto;
import ec.gpf.adm.miportal_backend.modules.administracionHome.application.port.in.AdminHomeUseCase;
import ec.gpf.adm.miportal_backend.shared.utils.InfoTransactionEntity;
import jakarta.validation.Valid;
import org.springframework.dao.DataAccessException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

@CrossOrigin(origins = "*", allowedHeaders = "*")
@RestController
@RequestMapping("/api/adminHome")
public class AdminHomeController {
    private static final Logger logger = LoggerFactory.getLogger(AdminHomeController.class);

    // Depende del puerto (interfaz), nunca del Service concreto
    private final AdminHomeUseCase adminHomeUseCase;

    public AdminHomeController(AdminHomeUseCase adminHomeUseCase) {
        this.adminHomeUseCase = adminHomeUseCase;
    }

    // -------------------------------------------------------
    // Búsqueda paginada con filtros
    // -------------------------------------------------------

    @PostMapping("/porFiltrosBusquedaPaginada")
    public ResponseEntity<?> buscarPorFiltrosBusqueda(
            @RequestBody AdminHomeFiltroRequest filtrosRequest,
            @RequestParam(value = "pagina", required = false, defaultValue = "0") Integer pagina,
            @RequestParam(value = "cantidad", required = false, defaultValue = "10") Integer cantidad) {

        InfoTransactionEntity response = new InfoTransactionEntity();
        Pageable pageable = PageRequest.of(pagina, cantidad);

        // La conversión de String "S,N" → List ya no está inline — viene en el DTO
        try {
            Page<AdminHomeResponseDto> resultado =
                    adminHomeUseCase.buscarFiltrosBusqueda(filtrosRequest, pageable);

            response.setDato(resultado);
            response.setMensaje(resultado.isEmpty()
                    ? "La lista se encuentra vacía"
                    : "Información cargada exitósamente");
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

    // -------------------------------------------------------
    // Guardar
    // -------------------------------------------------------

    @PostMapping("/guardar")
    public ResponseEntity<?> guardar(@Valid @RequestBody AdminHomeRequest request) {
        InfoTransactionEntity response = new InfoTransactionEntity();

        // base64 → byte[] lo maneja el mapper dentro del useCase
        // usuarioActualizacion viene en el request
        try {
            AdminHomeResponseDto guardado =
                    adminHomeUseCase.guardar(request, request.getUsuarioActualizacion());

            response.setDato(guardado);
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

    // -------------------------------------------------------
    // Buscar por código
    // -------------------------------------------------------

    @GetMapping("/porCodigo/{codigo}")
    public ResponseEntity<?> buscarPorCodigo(@PathVariable Long codigo) {
        InfoTransactionEntity response = new InfoTransactionEntity();

        try {
            AdminHomeResponseDto encontrado = adminHomeUseCase.buscarPorCodigo(codigo);

            response.setDato(encontrado);
            response.setMensaje("Información cargada exitósamente");
            response.setError(null);
            return new ResponseEntity<>(response, HttpStatus.OK);

        } catch (DataAccessException e) {
            logger.error(e.getMessage());
            response.setDato(null);
            response.setMensaje("Error al buscar el registro.");
            response.setError(e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    // -------------------------------------------------------
    // Actualizar
    // -------------------------------------------------------

    @PutMapping("/actualizar/{codigo}")
    public ResponseEntity<?> actualizar(
            @Valid @RequestBody AdminHomeRequest request,
            @PathVariable Long codigo) {

        InfoTransactionEntity response = new InfoTransactionEntity();

        // Ya no buscamos aquí para verificar existencia —
        // el service lanza AdminHomeNotFoundException si no existe
        try {
            AdminHomeResponseDto actualizado =
                    adminHomeUseCase.actualizar(codigo, request, request.getUsuarioActualizacion());

            response.setDato(actualizado);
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

    // -------------------------------------------------------
    // Buscar por división
    // -------------------------------------------------------

    @GetMapping("/buscarPorTipoContenedorCodigoDivision/{codigoDivision}")
    public ResponseEntity<?> buscarPorCodigoDivision(@PathVariable Long codigoDivision) {
        InfoTransactionEntity response = new InfoTransactionEntity();

        try {
            List<AdminHomeResponseDto> lista =
                    adminHomeUseCase.buscarPorTipoContenedorCodigoDivision(codigoDivision);

            response.setDato(lista);
            response.setMensaje(lista.isEmpty()
                    ? "La lista se encuentra vacía"
                    : "Información cargada exitósamente");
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

    // -------------------------------------------------------
    // Buscar hijos
    // -------------------------------------------------------

    @GetMapping("/buscarContenedoresHijos/{codigoPadre}")
    public ResponseEntity<?> buscarContenedoresHijos(@PathVariable Long codigoPadre) {
        InfoTransactionEntity response = new InfoTransactionEntity();

        try {
            List<AdminHomeResponseDto> lista =
                    adminHomeUseCase.buscarContenedoresHijos(codigoPadre);

            response.setDato(lista);
            response.setMensaje(lista.isEmpty()
                    ? "La lista se encuentra vacía"
                    : "Información cargada exitósamente");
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

    // -------------------------------------------------------
    // Eliminar
    // -------------------------------------------------------

    @DeleteMapping("/eliminar/{codigo}")
    public ResponseEntity<?> eliminar(@PathVariable Long codigo) {
        InfoTransactionEntity response = new InfoTransactionEntity();

        try {
            adminHomeUseCase.delete(codigo);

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
