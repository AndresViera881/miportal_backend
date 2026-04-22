package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.rest.controller;

import ec.gpf.adm.miportal_backend.modules.servicios.application.port.in.WfLineasCelularesServicePortUseCase;
import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfLineasCelulares;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.rest.dto.request.LineasCelularesRequest;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.rest.dto.response.WfLineaCelularResponseDto;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.rest.mapper.WfLineasCelularesDtoMapper;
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

@CrossOrigin(origins = "*", allowedHeaders = "*")
@RestController
@RequestMapping("/api/lineasCelulares")
public class LineasCelularesController {

    private static Logger logger = LoggerFactory.getLogger(LineasCelularesController.class);

    @Autowired
    private WfLineasCelularesServicePortUseCase lineasCelularesService;
    @Autowired
    private WfLineasCelularesDtoMapper mapper;

    @GetMapping("/listarPorPagina")
    public ResponseEntity<?> listarPorPagina(
            @RequestParam(defaultValue = "0") Integer pagina,
            @RequestParam(defaultValue = "10") Integer cantidad) {

        InfoTransactionEntity response = new InfoTransactionEntity();
        Pageable pageable = PageRequest.of(pagina, cantidad);
        try {
            Page<WfLineasCelulares> lista = lineasCelularesService.listarTodo(pageable);
            Page<WfLineaCelularResponseDto> dtoPage = lista.map(mapper::toDto);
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
    public ResponseEntity<?> create(@Valid @RequestBody LineasCelularesRequest request) {
        InfoTransactionEntity response = new InfoTransactionEntity();
        try {
            WfLineasCelulares nuevo = new WfLineasCelulares();
            nuevo.setCodigo(request.getCodigo());
            nuevo.setNumeroLineas(request.getNumeroLineas());
            nuevo.setValorDesde(request.getValorDesde());
            nuevo.setValorHasta(request.getValorHasta());
            WfLineasCelulares guardado = lineasCelularesService.guardar(nuevo);
            WfLineaCelularResponseDto dto = mapper.toDto(guardado);
            response.setDato(dto);
            response.setMensaje("El registro ha sido creado con éxito!");
            return ResponseEntity.status(HttpStatus.CREATED).body(response);

        } catch (DataAccessException e) {
            logger.error(e.getMessage());
            response.setMensaje("Error al insertar en la base de datos");
            response.setError(e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    @PutMapping("/actualizar/{codigo}")
    public ResponseEntity<?> update(
            @Valid @RequestBody LineasCelularesRequest request,
            @PathVariable Long codigo) {
        InfoTransactionEntity response = new InfoTransactionEntity();
        try {
            WfLineasCelulares actual = lineasCelularesService.buscarPorCodigo(codigo);
            if (actual == null) {
                response.setMensaje("No existe el ID: " + codigo);
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
            }
            actual.setNumeroLineas(request.getNumeroLineas());
            actual.setValorDesde(request.getValorDesde());
            actual.setValorHasta(request.getValorHasta());
            WfLineasCelulares actualizado = lineasCelularesService.guardar(actual);
            WfLineaCelularResponseDto dto = mapper.toDto(actualizado);
            response.setDato(dto);
            response.setMensaje("El registro ha sido actualizado con éxito!");
            return ResponseEntity.ok(response);

        } catch (DataAccessException e) {
            logger.error(e.getMessage());
            response.setMensaje("Error al actualizar");
            response.setError(e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }


    @DeleteMapping("/eliminar/{codigo}")
    public ResponseEntity<?> delete(@PathVariable Long codigo) {
        InfoTransactionEntity response = new InfoTransactionEntity();
        try {
            lineasCelularesService.eliminar(codigo);
            response.setMensaje("Registro eliminado con éxito");
            return ResponseEntity.ok(response);

        } catch (DataIntegrityViolationException e) {
            logger.error(e.getMessage());
            response.setMensaje("El registro está siendo utilizado en otro proceso");
            response.setError(e.getMessage());
            return ResponseEntity.status(HttpStatus.CONFLICT).body(response);
        } catch (DataAccessException e) {
            logger.error(e.getMessage());
            response.setMensaje("Error al eliminar");
            response.setError(e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    @GetMapping("/buscarPorCodigo/{codigo}")
    public ResponseEntity<?> buscarPorCodigoCelular(@PathVariable Long codigo) {
        InfoTransactionEntity response = new InfoTransactionEntity();
        try {
            WfLineasCelulares encontrado = lineasCelularesService.buscarPorCodigo(codigo);
            if (encontrado == null) {
                response.setMensaje("Item no encontrado");
                return ResponseEntity.ok(response);
            }
            WfLineaCelularResponseDto dto = mapper.toDto(encontrado);
            response.setDato(dto);
            response.setMensaje("Información cargada exitosamente");
            return ResponseEntity.ok(response);

        } catch (DataAccessException e) {
            logger.error(e.getMessage());
            response.setMensaje("Error al buscar el item");
            response.setError(e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }
}
