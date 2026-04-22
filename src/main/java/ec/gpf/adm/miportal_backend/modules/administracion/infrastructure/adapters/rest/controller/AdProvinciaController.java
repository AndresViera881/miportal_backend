package ec.gpf.adm.miportal_backend.modules.administracion.infrastructure.adapters.rest.controller;

import ec.gpf.adm.miportal_backend.modules.administracion.application.port.in.ListarAdProvinciasUseCase;
import ec.gpf.adm.miportal_backend.modules.administracion.domain.model.AdProvincia;
import ec.gpf.adm.miportal_backend.modules.administracion.infrastructure.adapters.rest.dto.mapper.AdDtoMapper;
import ec.gpf.adm.miportal_backend.modules.administracion.infrastructure.adapters.rest.dto.response.AdProvinciaResponseDto;
import ec.gpf.adm.miportal_backend.shared.utils.InfoTransactionEntity;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * Adaptador de entrada REST para provincias.
 * Catálogo completo, no requiere parámetros de entrada.
 */
@CrossOrigin(origins = "*", allowedHeaders = "*")
@RestController
@RequestMapping("/api/administracion/provincias")
public class AdProvinciaController {
    private static final Logger logger = LoggerFactory.getLogger(AdProvinciaController.class);

    private final ListarAdProvinciasUseCase listarProvinciasUseCase;
    private final AdDtoMapper dtoMapper;

    public AdProvinciaController(ListarAdProvinciasUseCase listarProvinciasUseCase,
                                 AdDtoMapper dtoMapper) {
        this.listarProvinciasUseCase = listarProvinciasUseCase;
        this.dtoMapper = dtoMapper;
    }

    @GetMapping
    public ResponseEntity<?> listarProvincias() {
        InfoTransactionEntity response = new InfoTransactionEntity();
        try {
            List<AdProvincia> dominios = listarProvinciasUseCase.ejecutar();
            List<AdProvinciaResponseDto> dtos = dtoMapper.toProvinciaDtoList(dominios);

            response.setDato(dtos);
            response.setMensaje(dtos.isEmpty()
                    ? "La lista se encuentra vacía"
                    : "Información cargada exitosamente");
            response.setError(null);
            return new ResponseEntity<>(response, HttpStatus.OK);

        } catch (DataAccessException e) {
            logger.error("Error al listar provincias: {}", e.getMessage());
            response.setDato(null);
            response.setMensaje("Error al realizar la consulta en la base de datos");
            response.setError(e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
