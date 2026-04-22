package ec.gpf.adm.miportal_backend.modules.rrhh.infrastructure.adapters.rest.controller;

import ec.gpf.adm.miportal_backend.modules.rrhh.application.port.in.RhMapeoGestoresServicePortUseCase;
import ec.gpf.adm.miportal_backend.modules.rrhh.domain.model.RhMapeoGestores;
import ec.gpf.adm.miportal_backend.modules.rrhh.infrastructure.adapters.rest.dto.mapper.RrhhDtoMapper;
import ec.gpf.adm.miportal_backend.modules.rrhh.infrastructure.adapters.rest.dto.response.RhMapeoGestoresResponseDto;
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

@CrossOrigin(origins = "*", allowedHeaders = "*")
@RestController
@RequestMapping("/api/rh_mapeo_gestores")
public class RhMapeoGestoresController {
    private static final Logger logger = LoggerFactory.getLogger(RhMapeoGestoresController.class);

    private final RhMapeoGestoresServicePortUseCase rhMapeoGestoresServicePortUseCase;
    private final RrhhDtoMapper dtoMapper;

    public RhMapeoGestoresController(RhMapeoGestoresServicePortUseCase rhMapeoGestoresServicePortUseCase,
                                     RrhhDtoMapper dtoMapper) {
        this.rhMapeoGestoresServicePortUseCase = rhMapeoGestoresServicePortUseCase;
        this.dtoMapper = dtoMapper;
    }

    @GetMapping
    public ResponseEntity<?> listarTodo() {
        InfoTransactionEntity response = new InfoTransactionEntity();
        try {
            List<RhMapeoGestores> dominios = rhMapeoGestoresServicePortUseCase.listarTodo();
            List<RhMapeoGestoresResponseDto> resultado = dtoMapper.toGestoresDtoList(dominios);

            response.setDato(resultado);
            response.setMensaje(resultado.isEmpty()
                    ? "La lista se encuentra vacía"
                    : "Información cargada exitosamente");
            response.setError(null);
            return new ResponseEntity<>(response, HttpStatus.OK);
        } catch (DataAccessException e) {
            logger.error("Error al listar gestores: {}", e.getMessage());
            response.setDato(null);
            response.setMensaje("Error al realizar la consulta en la base de datos");
            response.setError(e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
