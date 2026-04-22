package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.rest.controller;

import ec.gpf.adm.miportal_backend.modules.servicios.application.port.in.WfEstadosCelularServicePortUseCase;
import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfEstadosCelular;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.rest.dto.request.EstadoCelularRequest;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.rest.dto.response.WfEstadoCelularResponseDto;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.rest.mapper.WfEstadosCelularDtoMapper;
import ec.gpf.adm.miportal_backend.shared.utils.InfoTransactionEntity;
import jakarta.validation.Valid;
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
@RequestMapping("/api/estadosCelular")
public class EstadosCelularController {
    private static Logger logger = LoggerFactory.getLogger(EstadosCelularController.class);

    @Autowired
    private WfEstadosCelularServicePortUseCase estadosCelularService;
    @Autowired
    private WfEstadosCelularDtoMapper mapper;

    @GetMapping("/listarPorPagina")
    public ResponseEntity<?> listarPorPagina(
            @RequestParam(defaultValue = "0") Integer pagina,
            @RequestParam(defaultValue = "10") Integer cantidad) {
        InfoTransactionEntity response = new InfoTransactionEntity();
        Pageable pageable = PageRequest.of(pagina, cantidad);

        try {
            Page<WfEstadosCelular> lista = estadosCelularService.listarTodas(pageable);
            Page<WfEstadoCelularResponseDto> dtoPage = lista.map(mapper::toDto);
            response.setDato(dtoPage);
            response.setMensaje(dtoPage.isEmpty()
                    ? "La lista se encuentra vacía"
                    : "Información cargada exitosamente");
            return ResponseEntity.ok(response);

        } catch (DataAccessException e) {
            logger.error(e.getMessage());

            response.setMensaje("Error en base de datos");
            response.setError(e.getMessage());

            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    @PostMapping("/guardar")
    public ResponseEntity<?> create(@Valid @RequestBody EstadoCelularRequest request) {

        InfoTransactionEntity response = new InfoTransactionEntity();

        try {
            WfEstadosCelular estado = new WfEstadosCelular();
            estado.setCodigo(request.getCodigo());
            estado.setDescripcion(request.getDescripcion());
            estado.setEstado(request.getEstado());
            WfEstadosCelular nuevo = estadosCelularService.guardar(estado);
            WfEstadoCelularResponseDto dto = mapper.toDto(nuevo);
            response.setDato(dto);
            response.setMensaje("Creado correctamente");
            return ResponseEntity.status(HttpStatus.CREATED).body(response);

        } catch (DataAccessException e) {
            logger.error(e.getMessage());
            response.setMensaje("Error al insertar");
            response.setError(e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    @PutMapping("/actualizar/{codigo}")
    public ResponseEntity<?> update(
            @Valid @RequestBody EstadoCelularRequest request,
            @PathVariable Long codigo) {
        InfoTransactionEntity response = new InfoTransactionEntity();
        try {
            WfEstadosCelular actual = estadosCelularService.buscarPorCodigo(codigo);
            if (actual == null) {
                response.setMensaje("No existe el ID: " + codigo);
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
            }
            actual.setCodigo(request.getCodigo());
            actual.setDescripcion(request.getDescripcion());
            actual.setEstado(request.getEstado());
            WfEstadosCelular actualizado = estadosCelularService.guardar(actual);
            WfEstadoCelularResponseDto dto = mapper.toDto(actualizado);
            response.setDato(dto);
            response.setMensaje("Actualizado correctamente");
            return ResponseEntity.ok(response);

        } catch (DataAccessException e) {
            logger.error(e.getMessage());
            response.setMensaje("Error al actualizar");
            response.setError(e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }
}
