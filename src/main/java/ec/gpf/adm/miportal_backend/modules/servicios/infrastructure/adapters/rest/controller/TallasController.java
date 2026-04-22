package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.rest.controller;


import ec.gpf.adm.miportal_backend.modules.servicios.application.dto.CatalogoDto;
import ec.gpf.adm.miportal_backend.modules.servicios.application.port.in.WfTallasServicePortUseCase;
import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfTallas;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.rest.dto.request.FiltrosRequest;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.rest.dto.request.WfTallasRequest;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.rest.dto.response.WfTallasResponseDto;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.rest.mapper.WfTallasDtoMapper;
import ec.gpf.adm.miportal_backend.shared.utils.InfoTransactionEntity;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "*", allowedHeaders = "*")
@RestController
@RequestMapping("/api/tallas")
public class TallasController {

    private static final Logger logger = LoggerFactory.getLogger(TallasController.class);

    @Autowired
    private WfTallasServicePortUseCase tallasService;

    @Autowired
    private WfTallasDtoMapper mapper;

    @GetMapping("/listarPorPagina")
    public ResponseEntity<?> listarPorPagina(
            @RequestParam(defaultValue = "0") Integer pagina,
            @RequestParam(defaultValue = "10") Integer cantidad) {
        InfoTransactionEntity response = new InfoTransactionEntity();
        Pageable pageable = PageRequest.of(pagina, cantidad);
        try {
            Page<WfTallas> lista = tallasService.listarTodas(pageable);
            Page<WfTallasResponseDto> dtoPage = lista.map(mapper::toDto);
            response.setDato(dtoPage);
            response.setMensaje(dtoPage.isEmpty()
                    ? "La lista se encuentra vacía"
                    : "Información cargada exitosamente");
            return ResponseEntity.ok(response);
        } catch (DataAccessException e) {
            logger.error(e.getMessage());
            response.setMensaje("Error en base de datos");
            response.setError(e.getMessage());
            return ResponseEntity.internalServerError().body(response);
        }
    }

    @PostMapping("/guardar")
    public ResponseEntity<?> create(@Valid @RequestBody WfTallasRequest request) {
        InfoTransactionEntity response = new InfoTransactionEntity();
        try {
            WfTallas domain = mapper.toDomain(request);
            WfTallas guardado = tallasService.guardar(domain);
            WfTallasResponseDto dto = mapper.toDto(guardado);
            response.setDato(dto);
            response.setMensaje("Registro creado con éxito");
            return ResponseEntity.status(HttpStatus.CREATED).body(response);
        } catch (DataAccessException e) {
            logger.error(e.getMessage());
            response.setMensaje("Error al insertar");
            response.setError(e.getMessage());
            return ResponseEntity.internalServerError().body(response);
        }
    }

    @PutMapping("/actualizar/{codigo}")
    public ResponseEntity<?> update(
            @Valid @RequestBody WfTallasRequest request,
            @PathVariable Long codigo) {
        InfoTransactionEntity response = new InfoTransactionEntity();
        try {
            WfTallas actual = tallasService.buscarPorCodigo(codigo);
            if (actual == null) {
                response.setMensaje("No existe el ID: " + codigo);
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
            }
            actual.setDescripcion(request.getDescripcion());
            actual.setActivo(request.getActivo());
            WfTallas actualizado = tallasService.guardar(actual);
            WfTallasResponseDto dto = mapper.toDto(actualizado);
            response.setDato(dto);
            response.setMensaje("Actualizado correctamente");
            return ResponseEntity.ok(response);

        } catch (DataAccessException e) {
            logger.error(e.getMessage());
            response.setMensaje("Error al actualizar");
            response.setError(e.getMessage());
            return ResponseEntity.internalServerError().body(response);
        }
    }

    @PostMapping("/porFiltrosBusquedaPaginada")
    public ResponseEntity<?> buscarPorFiltrosBusqueda(
            @RequestBody FiltrosRequest filtrosRequest,
            @RequestParam(defaultValue = "0") Integer pagina,
            @RequestParam(defaultValue = "10") Integer cantidad) {

        InfoTransactionEntity response = new InfoTransactionEntity();
        Pageable pageable = PageRequest.of(pagina, cantidad);
        List<String> estadosFiltro = List.of(filtrosRequest.getEstados().split(","));
        try {
            Page<CatalogoDto> lista = tallasService.buscarFiltrosBusqueda(
                    filtrosRequest.getCodigo(),
                    filtrosRequest.getDescripcion(),
                    estadosFiltro,
                    pageable
            );
            response.setDato(lista);
            response.setMensaje(lista.isEmpty()
                    ? "La lista se encuentra vacía"
                    : "Información cargada exitosamente");
            return ResponseEntity.ok(response);
        } catch (DataAccessException e) {
            logger.error(e.getMessage());
            response.setMensaje("Error en base de datos");
            response.setError(e.getMessage());
            return ResponseEntity.internalServerError().body(response);
        }
    }

    @DeleteMapping("/eliminar/{codigo}")
    public ResponseEntity<?> delete(@PathVariable Long codigo) {
        InfoTransactionEntity response = new InfoTransactionEntity();
        try {
            tallasService.eliminar(codigo);
            response.setMensaje("Registro eliminado con éxito");
            return ResponseEntity.ok(response);
        } catch (DataIntegrityViolationException e) {
            logger.error(e.getMessage());
            response.setMensaje("Registro en uso");
            response.setError(e.getMessage());
            return ResponseEntity.status(HttpStatus.CONFLICT).body(response);
        } catch (DataAccessException e) {
            logger.error(e.getMessage());
            response.setMensaje("Error al eliminar");
            response.setError(e.getMessage());
            return ResponseEntity.internalServerError().body(response);
        }
    }
}
