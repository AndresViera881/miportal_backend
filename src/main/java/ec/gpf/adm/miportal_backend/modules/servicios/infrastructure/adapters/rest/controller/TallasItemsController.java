package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.rest.controller;

import ec.gpf.adm.miportal_backend.modules.servicios.application.port.in.WfTallasItemServicePortUseCase;
import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfTallasItem;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.rest.dto.request.WfTallasItemRequest;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.rest.dto.response.WfTallasItemResponseDto;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.rest.mapper.WfTallasItemDtoMapper;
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

import java.util.Arrays;
import java.util.List;

@CrossOrigin(origins = "*", allowedHeaders = "*")
@RestController
@RequestMapping("/api/tallasItems")
public class TallasItemsController {

    private static Logger logger = LoggerFactory.getLogger(TallasItemsController.class);

    @Autowired
    private WfTallasItemServicePortUseCase tallasItemService;

    @Autowired
    private WfTallasItemDtoMapper mapper;

    @GetMapping("/porItem")
    public ResponseEntity<?> tallasPorItem(
            @RequestParam Long codigoItem,
            @RequestParam(defaultValue = "0") Integer pagina,
            @RequestParam(defaultValue = "10") Integer cantidad) {

        InfoTransactionEntity response = new InfoTransactionEntity();
        Pageable pageable = PageRequest.of(pagina, cantidad);

        try {
            Page<WfTallasItem> lista = tallasItemService.buscarPorItem(codigoItem, pageable);
            Page<WfTallasItemResponseDto> dtoPage = lista.map(mapper::toDto);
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
    public ResponseEntity<?> create(@Valid @RequestBody WfTallasItemRequest request) {
        InfoTransactionEntity response = new InfoTransactionEntity();
        try {
            WfTallasItem domain = mapper.toDomain(request);
            WfTallasItem guardado = tallasItemService.guardar(domain);
            response.setDato(mapper.toDto(guardado));
            response.setMensaje("Registro creado correctamente");
            return ResponseEntity.status(HttpStatus.CREATED).body(response);
        } catch (DataAccessException e) {
            logger.error(e.getMessage());
            response.setMensaje("Error al insertar en la base de datos");
            response.setError(e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    @PutMapping("/actualizar")
    public ResponseEntity<?> update(@Valid @RequestBody WfTallasItemRequest request) {
        InfoTransactionEntity response = new InfoTransactionEntity();
        try {
            WfTallasItem actual = tallasItemService.buscarPorCodigo(
                    request.getCodigoItem(),
                    request.getCodigoTalla()
            );

            if (actual == null) {
                response.setMensaje("No existe el registro");
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
            }

            actual.setPrecio(request.getPrecio());
            actual.setNoDisponible(request.getNoDisponible());
            actual.setCodigoJde(request.getCodigoJde());
            WfTallasItem actualizado = tallasItemService.guardar(actual);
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

    @DeleteMapping("/eliminar/{codigoItem}/{codigoTalla}")
    public ResponseEntity<?> delete(
            @PathVariable Long codigoItem,
            @PathVariable Long codigoTalla) {
        InfoTransactionEntity response = new InfoTransactionEntity();
        try {
            tallasItemService.eliminar(codigoItem, codigoTalla);
            response.setMensaje("Registro eliminado con éxito");
            return ResponseEntity.ok(response);
        } catch (DataIntegrityViolationException e) {
            logger.error(e.getMessage());
            response.setMensaje("El registro está siendo utilizado en otro proceso");
            response.setError(e.getMessage());
            return ResponseEntity.status(HttpStatus.CONFLICT).body(response);

        } catch (DataAccessException e) {
            logger.error(e.getMessage());
            response.setMensaje("Error al eliminar el registro");
            response.setError(e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    @GetMapping("/porListaCodigosItems")
    public ResponseEntity<?> tallasItemsPorListaCodigos(
            @RequestParam String codigosItems) {
        InfoTransactionEntity response = new InfoTransactionEntity();
        try {
            List<Long> codigos = Arrays.stream(codigosItems.split(","))
                    .map(Long::parseLong)
                    .toList();
            List<WfTallasItem> lista = tallasItemService.buscarPorCodigosItem(codigos);
            List<WfTallasItemResponseDto> dtoList = lista.stream()
                    .map(mapper::toDto)
                    .toList();
            response.setDato(dtoList);
            response.setMensaje(dtoList.isEmpty()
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
}