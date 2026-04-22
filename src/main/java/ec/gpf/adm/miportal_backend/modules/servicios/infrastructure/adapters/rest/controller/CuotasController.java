package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.rest.controller;

import ec.gpf.adm.miportal_backend.modules.servicios.application.port.in.WfCuotasServicePortUseCase;
import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfCuotas;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.rest.dto.request.WfCuotasRequest;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.rest.dto.response.WfCuotasResponseDto;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.rest.mapper.WfCuotasDtoMapper;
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
@RequestMapping("/api/cuotas")
public class CuotasController {

    private static final Logger logger = LoggerFactory.getLogger(CuotasController.class);

    @Autowired
    private WfCuotasServicePortUseCase cuotasService;

    @Autowired
    private WfCuotasDtoMapper mapper;

    @GetMapping("/porProceso")
    public ResponseEntity<?> cuotasPorProceso(
            @RequestParam Long codigoProceso,
            @RequestParam(defaultValue = "0") Integer pagina,
            @RequestParam(defaultValue = "10") Integer cantidad) {
        InfoTransactionEntity response = new InfoTransactionEntity();
        Pageable pageable = PageRequest.of(pagina, cantidad);
        try {
            Page<WfCuotas> lista = cuotasService.buscarPorProceso(codigoProceso, pageable);
            Page<WfCuotasResponseDto> dtoPage = lista.map(mapper::toDto);
            response.setDato(dtoPage);
            response.setMensaje(dtoPage.isEmpty()
                    ? "La lista se encuentra vacía"
                    : "Información cargada exitosamente");
            return ResponseEntity.ok(response);
        } catch (DataAccessException e) {
            logger.error(e.getMessage());
            response.setMensaje("Error al consultar");
            response.setError(e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    @PostMapping("/crear")
    public ResponseEntity<?> create(@Valid @RequestBody WfCuotasRequest request) {
        InfoTransactionEntity response = new InfoTransactionEntity();
        try {
            WfCuotas domain = mapper.toDomain(request);
            WfCuotas guardado = cuotasService.guardar(domain);
            WfCuotasResponseDto dto = mapper.toDto(guardado);
            response.setDato(dto);
            response.setMensaje("Registro creado con éxito");
            return ResponseEntity.status(HttpStatus.CREATED).body(response);
        } catch (DataAccessException e) {
            logger.error(e.getMessage());
            response.setMensaje("Error al insertar");
            response.setError(e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    @PutMapping("/actualizar")
    public ResponseEntity<?> update(@Valid @RequestBody WfCuotasRequest request) {
        InfoTransactionEntity response = new InfoTransactionEntity();
        try {
            WfCuotas actual = cuotasService.buscarPorCodigo(
                    request.getCodigo(),
                    request.getCodigoProceso()
            );

            if (actual == null) {
                response.setMensaje("No se encontró el registro");
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
            }

            actual.setNumeroCuotas(request.getNumeroCuotas());
            actual.setValorDesde(request.getValorDesde());
            actual.setValorHasta(request.getValorHasta());
            WfCuotas actualizado = cuotasService.guardar(actual);
            WfCuotasResponseDto dto = mapper.toDto(actualizado);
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

    @DeleteMapping("/eliminar/{codigo}/{codigoProceso}")
    public ResponseEntity<?> delete(
            @PathVariable Long codigo,
            @PathVariable Long codigoProceso) {
        InfoTransactionEntity response = new InfoTransactionEntity();
        try {
            cuotasService.eliminar(codigo, codigoProceso);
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
}