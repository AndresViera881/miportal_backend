package ec.gpf.adm.miportal_backend.modules.seguridad.infrastructure.rest.controller;


import ec.gpf.adm.miportal_backend.modules.seguridad.application.dto.ParametroCatalogoDto;
import ec.gpf.adm.miportal_backend.modules.seguridad.application.ports.in.ParametroPortalPortUseCase;
import ec.gpf.adm.miportal_backend.modules.seguridad.domain.model.ParametroPortal;
import ec.gpf.adm.miportal_backend.modules.seguridad.infrastructure.rest.dto.mapper.ParametroPortalDtoMapper;
import ec.gpf.adm.miportal_backend.modules.seguridad.infrastructure.rest.dto.request.ParametroFiltrosRequest;
import ec.gpf.adm.miportal_backend.modules.seguridad.infrastructure.rest.dto.request.ParametroPortalRequest;
import ec.gpf.adm.miportal_backend.modules.seguridad.infrastructure.rest.dto.response.ParametroPortalResponseDto;
import ec.gpf.adm.miportal_backend.shared.utils.InfoTransactionEntity;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataAccessException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * Original mapping: /api/parametrosNuestroPortal
 */
@CrossOrigin(origins = "*", allowedHeaders = "*")
@RestController
@RequestMapping("/api/parametrosNuestroPortal")
public class ParametrosNuestroPortalController {

    private static final Logger logger = LoggerFactory.getLogger(ParametrosNuestroPortalController.class);

    private final ParametroPortalPortUseCase parametroPortalPortUseCase;
    private final ParametroPortalDtoMapper mapper;

    public ParametrosNuestroPortalController(ParametroPortalPortUseCase parametroPortalPortUseCase,
                                             ParametroPortalDtoMapper mapper) {
        this.parametroPortalPortUseCase = parametroPortalPortUseCase;
        this.mapper = mapper;
    }

    /** GET /api/parametrosNuestroPortal/porCodigo/{codigo} — en whitelist, sin token */
    @GetMapping("/porCodigo/{codigo}")
    public ResponseEntity<?> parametroPorCodigo(@PathVariable Long codigo) {
        InfoTransactionEntity response = new InfoTransactionEntity();
        try {
            ParametroPortal found = parametroPortalPortUseCase.buscarPorCodigo(codigo);
            response.setDato(found != null ? mapper.toDto(found) : null);
            response.setMensaje("Se ha cargado la información satisfactoriamente");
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

    /** POST /api/parametrosNuestroPortal/crear */
    @PostMapping("/crear")
    public ResponseEntity<?> create(@RequestBody ParametroPortalRequest request) {
        InfoTransactionEntity response = new InfoTransactionEntity();
        try {
            ParametroPortal nuevo = parametroPortalPortUseCase.guardar(mapper.toDomain(request));
            response.setDato(mapper.toDto(nuevo));
            response.setMensaje("El registro ha sido creado con éxito!");
            response.setError(null);
            return ResponseEntity.status(HttpStatus.CREATED).body(response);
        } catch (DataAccessException e) {
            logger.error(e.getMessage());
            response.setDato(null);
            response.setMensaje("Error al insertar en la base de datos");
            response.setError(e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    /** PUT /api/parametrosNuestroPortal/actualizar/{codigo} */
    @PutMapping("/actualizar/{codigo}")
    public ResponseEntity<?> update(@RequestBody ParametroPortalRequest request,
                                    @PathVariable Long codigo) {
        InfoTransactionEntity response = new InfoTransactionEntity();
        ParametroPortal actual = parametroPortalPortUseCase.buscarPorCodigo(codigo);
        if (actual == null) {
            response.setDato(null);
            response.setMensaje("No se pudo editar, el ID: " + codigo + " no existe en la base de datos!");
            response.setError(null);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }
        try {
            actual.setCodigoProceso(request.getCodigoProceso());
            actual.setNombre(request.getNombre());
            actual.setDescripcion(request.getDescripcion());
            actual.setValor(request.getValor());
            actual.setTipo(request.getTipo());
            actual.setTexto(request.getTexto());
            ParametroPortalResponseDto dto = mapper.toDto(parametroPortalPortUseCase.guardar(actual));
            response.setDato(dto);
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

    /** POST /api/parametrosNuestroPortal/porFiltrosBusquedaPaginada */
    @PostMapping("/porFiltrosBusquedaPaginada")
    public ResponseEntity<?> buscarPorFiltrosBusqueda(
            @RequestBody ParametroFiltrosRequest filtrosRequest,   // ← DTO específico
            @RequestParam(defaultValue = "0")  Integer pagina,
            @RequestParam(defaultValue = "10") Integer cantidad) {
        InfoTransactionEntity response = new InfoTransactionEntity();
        Pageable pageable = PageRequest.of(pagina, cantidad);
        try {
            Page<ParametroCatalogoDto> lista =
                    parametroPortalPortUseCase.buscarFiltrosBusqueda(
                            filtrosRequest.getCodigoProceso(), pageable);
            response.setDato(lista);
            response.setMensaje(lista.isEmpty()
                    ? "La lista se encuentra vacía"
                    : "Información cargada exitosamente");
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
