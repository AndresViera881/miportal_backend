package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.rest.controller;

import ec.gpf.adm.miportal_backend.modules.servicios.application.dto.CatalogoDto;
import ec.gpf.adm.miportal_backend.modules.servicios.application.port.in.WfColoresServicePortUseCase;
import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfColores;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.rest.dto.request.ActualizarColorRequest;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.rest.dto.request.CrearColorRequest;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.rest.dto.request.FiltrosRequest;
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
@RequestMapping("/api/colores")
public class ColoresController {
    private static final Logger logger = LoggerFactory.getLogger(ColoresController.class);

    @Autowired
    private WfColoresServicePortUseCase coloresService;

    @PostMapping("/porFiltrosBusquedaPaginada")
    public ResponseEntity<?> buscarPorFiltrosBusqueda(
            @RequestBody FiltrosRequest filtrosRequest,
            @RequestParam(defaultValue = "0") Integer pagina,
            @RequestParam(defaultValue = "10") Integer cantidad) {

        InfoTransactionEntity response = new InfoTransactionEntity();
        Pageable pageable = PageRequest.of(pagina, cantidad);
        try {
            List<String> estadosFiltro = List.of(filtrosRequest.getEstados().split(","));
            Page<CatalogoDto> resultado = coloresService.buscarFiltrosBusqueda(
                    filtrosRequest.getCodigo(),
                    filtrosRequest.getDescripcion(),
                    estadosFiltro,
                    pageable
            );

            response.setDato(resultado);
            response.setMensaje(resultado.isEmpty()
                    ? "La lista se encuentra vacía"
                    : "Información cargada exitosamente");
            response.setError(null);

            return ResponseEntity.ok(response);

        } catch (DataAccessException e) {
            logger.error(e.getMessage());

            response.setDato(null);
            response.setMensaje("Error al consultar la base de datos");
            response.setError(e.getMessage());

            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    @PostMapping("/guardar")
    public ResponseEntity<?> create(@Valid @RequestBody CrearColorRequest request) {
        InfoTransactionEntity response = new InfoTransactionEntity();
        try {
            WfColores color = new WfColores();
            color.setDescripcion(request.getDescripcion());
            color.setActivo(request.getActivo());
            WfColores nuevo = coloresService.guardar(color);
            response.setDato(nuevo);
            response.setMensaje("Registro creado con éxito");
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
            @Valid @RequestBody ActualizarColorRequest request,
            @PathVariable Long codigo) {
        InfoTransactionEntity response = new InfoTransactionEntity();
        try {
            WfColores actual = coloresService.buscarPorCodigo(codigo);
            if (actual == null) {
                response.setMensaje("No existe el ID: " + codigo);
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
            }

            actual.setDescripcion(request.getDescripcion());
            actual.setActivo(request.getActivo());
            WfColores actualizado = coloresService.guardar(actual);
            response.setDato(actualizado);
            response.setMensaje("Actualizado correctamente");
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
            coloresService.eliminar(codigo);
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
