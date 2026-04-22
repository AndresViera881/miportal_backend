package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.rest.controller;

import ec.gpf.adm.miportal_backend.modules.servicios.application.port.in.WfItemsServicePortUseCase;
import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfItems;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.rest.dto.request.WfItemsRequest;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.rest.dto.response.WfItemsResponseDto;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.rest.mapper.WfItemsDtoMapper;
import ec.gpf.adm.miportal_backend.shared.utils.InfoTransactionEntity;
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

import java.util.Base64;

@RestController
@RequestMapping("/api/items")
@CrossOrigin(origins = "*", allowedHeaders = "*")
public class ItemController {

    private static final Logger logger = LoggerFactory.getLogger(ItemController.class);

    @Autowired
    private WfItemsServicePortUseCase itemsService;

    @Autowired
    private WfItemsDtoMapper mapper;

    @GetMapping("/porProceso")
    public ResponseEntity<?> itemsPorProceso(
            @RequestParam Long codigoProceso,
            @RequestParam(defaultValue = "0") Integer pagina,
            @RequestParam(defaultValue = "10") Integer cantidad) {

        InfoTransactionEntity response = new InfoTransactionEntity();
        Pageable pageable = PageRequest.of(pagina, cantidad);

        try {
            Page<WfItems> lista = itemsService.buscarPorProceso(codigoProceso, pageable);
            Page<WfItemsResponseDto> dtoPage = lista.map(mapper::toDto);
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

    @PostMapping("/crear")
    public ResponseEntity<?> crear(@RequestBody WfItemsRequest request) {
        InfoTransactionEntity response = new InfoTransactionEntity();
        try {
            WfItems nuevo = mapper.toDomain(request);
            WfItems guardado = itemsService.guardar(nuevo);
            response.setDato(mapper.toDto(guardado));
            response.setMensaje("Item creado con éxito");
            return ResponseEntity.status(HttpStatus.CREATED).body(response);
        } catch (DataAccessException e) {
            logger.error(e.getMessage());
            response.setMensaje("Error en base de datos");
            response.setError(e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    @PutMapping("/actualizar/{codigo}")
    public ResponseEntity<?> actualizar(
            @RequestBody WfItemsRequest request,
            @PathVariable Long codigo) {
        InfoTransactionEntity response = new InfoTransactionEntity();
        try {
            WfItems actual = itemsService.buscarPorCodigo(codigo);
            if (actual == null) {
                response.setMensaje("No existe el item");
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
            }

            // actualizar campos
            actual.setDescripcion(request.getDescripcion());
            actual.setGenero(request.getGenero());
            actual.setCodigoProceso(request.getCodigoProceso());
            actual.setCodigoProveedor(request.getCodigoProveedor());
            actual.setPrecio(request.getPrecio());
            actual.setNoDisponible(request.getNoDisponible());
            actual.setTipo(request.getTipo());
            actual.setActivo(request.getActivo());

            if (request.getBase64() != null) {
                String[] imageString = request.getBase64().split(",");
                actual.setImagen(Base64.getDecoder().decode(imageString[1]));
            }

            WfItems actualizado = itemsService.guardar(actual);
            response.setDato(mapper.toDto(actualizado));
            response.setMensaje("Actualizado correctamente");
            return ResponseEntity.ok(response);

        } catch (DataAccessException e) {
            logger.error(e.getMessage());
            response.setMensaje("Error al actualizar");
            response.setError(e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    @GetMapping("/buscarPorCodigo/{codigo}")
    public ResponseEntity<?> buscarPorCodigo(@PathVariable Long codigo) {
        InfoTransactionEntity response = new InfoTransactionEntity();
        try {
            WfItems item = itemsService.buscarPorCodigo(codigo);
            if (item == null) {
                response.setMensaje("Item no encontrado");
                return ResponseEntity.ok(response);
            }
            response.setDato(mapper.toDto(item));
            response.setMensaje("Información cargada correctamente");
            return ResponseEntity.ok(response);
        } catch (DataAccessException e) {
            logger.error(e.getMessage());
            response.setMensaje("Error al buscar");
            response.setError(e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    @DeleteMapping("/eliminar/{codigo}")
    public ResponseEntity<?> eliminar(@PathVariable Long codigo) {

        InfoTransactionEntity response = new InfoTransactionEntity();

        try {
            itemsService.eliminar(codigo);
            response.setMensaje("Eliminado correctamente");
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
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }
}