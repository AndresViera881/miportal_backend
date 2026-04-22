package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.rest.controller;

import ec.gpf.adm.miportal_backend.modules.servicios.application.dto.CatalogoDto;
import ec.gpf.adm.miportal_backend.modules.servicios.application.port.in.WfCelularesServicePortUseCase;
import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfCelulares;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.rest.dto.request.CelularRequest;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.rest.dto.request.FiltrosRequest;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.rest.mapper.CelularDtoMapper;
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

import java.util.ArrayList;
import java.util.Base64;
import java.util.List;

@RestController
@RequestMapping("/api/celulares")
@CrossOrigin(origins = "*", allowedHeaders = "*")
public class CelularController {

    private static final Logger logger = LoggerFactory.getLogger(CelularController.class);

    @Autowired private WfCelularesServicePortUseCase celularesUseCase;
    @Autowired private CelularDtoMapper mapper;

    @GetMapping("/listarPorPagina")
    public ResponseEntity<?> listarPorPagina(
            @RequestParam(defaultValue = "0")  Integer pagina,
            @RequestParam(defaultValue = "10") Integer cantidad) {
        InfoTransactionEntity response = new InfoTransactionEntity();
        Pageable pageable = PageRequest.of(pagina, cantidad);
        try {
            // listarTodas retorna Page<CatalogoDto> directamente del UseCase
            Page<CatalogoDto> lista = celularesUseCase.listarTodas(pageable);
            response.setDato(lista);
            response.setMensaje(lista.isEmpty() ? "La lista se encuentra vacía" : "Información cargada exitósamente");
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

    @PostMapping("/guardar")
    public ResponseEntity<?> crear(@RequestBody CelularRequest request) {
        InfoTransactionEntity response = new InfoTransactionEntity();
        try {
            WfCelulares nuevo = celularesUseCase.guardar(mapper.toDomain(request));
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

    @PutMapping("/actualizar/{codigo}")
    public ResponseEntity<?> update(@RequestBody CelularRequest request, @PathVariable Long codigo) {
        InfoTransactionEntity response = new InfoTransactionEntity();
        WfCelulares actual = celularesUseCase.buscarPorCodigo(codigo);
        if (actual == null) {
            response.setDato(null);
            response.setMensaje("No se puede editar el codigo: " + codigo + ", no existe en la base de datos!");
            response.setError(null);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }
        try {
            actual.setDescripcion(request.getDescripcion());
            actual.setActivo(request.getActivo());
            if (request.getBase64() != null) {
                String[] parts = request.getBase64().split(",");
                actual.setImagen(Base64.getDecoder().decode(parts[1]));
            } else {
                actual.setImagen(null);
            }
            WfCelulares actualizado = celularesUseCase.guardar(actual);
            response.setDato(mapper.toDto(actualizado));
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

    @DeleteMapping("/eliminar/{codigo}")
    public ResponseEntity<?> delete(@PathVariable Long codigo) {
        InfoTransactionEntity response = new InfoTransactionEntity();
        try {
            celularesUseCase.eliminar(codigo);
            response.setDato(null);
            response.setMensaje("Registro eliminado con éxito");
            response.setError(null);
            return ResponseEntity.ok(response);
        } catch (DataIntegrityViolationException e) {
            logger.error(e.getMessage());
            response.setDato(null);
            response.setMensaje("El registro actual esta siendo utilizado en otro proceso.");
            response.setError(e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return ResponseEntity.status(HttpStatus.CONFLICT).body(response);
        } catch (DataAccessException e) {
            logger.error(e.getMessage());
            response.setDato(null);
            response.setMensaje("Error al eliminar el registro.");
            response.setError(e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    @PostMapping("/porFiltrosBusquedaPaginada")
    public ResponseEntity<?> buscarPorFiltrosBusqueda(
            @RequestBody FiltrosRequest filtrosRequest,
            @RequestParam(defaultValue = "0")  Integer pagina,
            @RequestParam(defaultValue = "10") Integer cantidad) {
        InfoTransactionEntity response = new InfoTransactionEntity();
        Pageable pageable = PageRequest.of(pagina, cantidad);
        String[] arr = filtrosRequest.estados.split(",");
        List<String> estadosFiltro = new ArrayList<>();
        for (String e : arr) estadosFiltro.add(e.trim());
        try {
            Page<CatalogoDto> lista = celularesUseCase.buscarFiltrosBusqueda(
                    filtrosRequest.getCodigo(), filtrosRequest.getDescripcion(), estadosFiltro, pageable);
            response.setDato(lista);
            response.setMensaje(lista.isEmpty() ? "La lista se encuentra vacía" : "Información cargada exitósamente");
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

    @GetMapping("/buscarPorCodigo/{codigo}")
    public ResponseEntity<?> buscarPorCodigo(@PathVariable Long codigo) {
        InfoTransactionEntity response = new InfoTransactionEntity();
        try {
            WfCelulares found = celularesUseCase.buscarPorCodigo(codigo);
            response.setDato(found != null ? mapper.toDto(found) : null);
            response.setMensaje(found == null ? "Item no encontrado" : "Información cargada exitósamente");
            response.setError(null);
            return ResponseEntity.ok(response);
        } catch (DataAccessException e) {
            logger.error(e.getMessage());
            response.setDato(null);
            response.setMensaje("Error al buscar el item.");
            response.setError(e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }
}