package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.rest.controller;


import ec.gpf.adm.miportal_backend.modules.servicios.application.dto.CatalogoDto;
import ec.gpf.adm.miportal_backend.modules.servicios.application.port.in.WfLugaresEntregaSolicitudServicePortUseCase;
import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfLugaresEntregaSolicitud;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.rest.dto.request.FiltrosRequest;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.rest.dto.request.LugaresEntregaRequest;
import org.springframework.dao.DataIntegrityViolationException;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.rest.dto.response.LugaresEntregaResponseDto;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.rest.mapper.LugaresEntregaRestMapper;
import ec.gpf.adm.miportal_backend.shared.utils.InfoTransactionEntity;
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

import java.util.ArrayList;
import java.util.List;

@CrossOrigin(origins = "*", allowedHeaders = "*")
@RestController
@RequestMapping("/api/lugaresEntrega")
public class LugaresEntregaSolicitudController {

    private static final Logger logger = LoggerFactory.getLogger(LugaresEntregaSolicitudController.class);

    @Autowired private WfLugaresEntregaSolicitudServicePortUseCase lugaresUseCase;
    @Autowired private LugaresEntregaRestMapper mapper;

    @GetMapping("/listarPorProceso")
    public ResponseEntity<?> listarPorProceso(
            @RequestParam Long codigoProceso,
            @RequestParam(defaultValue = "0")  Integer pagina,
            @RequestParam(defaultValue = "10") Integer cantidad) {
        InfoTransactionEntity response = new InfoTransactionEntity();
        Pageable pageable = PageRequest.of(pagina, cantidad);
        try {
            Page<WfLugaresEntregaSolicitud> lista = lugaresUseCase.buscarPorProceso(codigoProceso, pageable);
            Page<LugaresEntregaResponseDto> dtoPage = lista.map(mapper::toDto);
            response.setDato(dtoPage);
            response.setMensaje(dtoPage.isEmpty() ? "La lista se encuentra vacía" : "Información cargada exitósamente");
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
            Page<CatalogoDto> lista = lugaresUseCase.buscarFiltrosBusqueda(
                    filtrosRequest.getCodigoProceso(), filtrosRequest.getCodigo(),
                    filtrosRequest.getCodigoSucursal(), filtrosRequest.getDescripcion(),
                    estadosFiltro, pageable);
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

    @PostMapping("/crear")
    public ResponseEntity<?> crear(@RequestBody LugaresEntregaRequest request) {
        InfoTransactionEntity response = new InfoTransactionEntity();
        try {
            WfLugaresEntregaSolicitud nuevo = lugaresUseCase.guardar(mapper.toDomain(request));
            response.setDato(mapper.toDto(nuevo));
            response.setMensaje("El registro ha sido creado con éxito!");
            response.setError(null);
            return ResponseEntity.status(HttpStatus.CREATED).body(response);
        } catch (DataAccessException e) {
            logger.error(e.getMessage());
            response.setDato(null);
            response.setMensaje("Error al realizar la consulta en la base de datos");
            response.setError(e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    @PutMapping("/actualizar/{codigo}")
    public ResponseEntity<?> actualizar(@RequestBody LugaresEntregaRequest request, @PathVariable Long codigo) {
        InfoTransactionEntity response = new InfoTransactionEntity();
        WfLugaresEntregaSolicitud actual = lugaresUseCase.buscarPorCodigo(codigo);
        if (actual == null) {
            response.setDato(null);
            response.setMensaje("No se puede editar el codigo: " + codigo + ", no existe en la base de datos!");
            response.setError(null);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }
        try {
            actual.setDescripcion(request.getDescripcion());
            actual.setCodigoSucursal(request.getCodigoSucursal());
            actual.setDireccion(request.getDireccion());
            actual.setReferencia(request.getReferencia());
            actual.setTelefono(request.getTelefono());
            actual.setActivo(request.getActivo());
            WfLugaresEntregaSolicitud actualizado = lugaresUseCase.guardar(actual);
            response.setDato(mapper.toDto(actualizado));
            response.setMensaje("El registro ha sido actualizado con éxito!");
            response.setError(null);
            return ResponseEntity.status(HttpStatus.CREATED).body(response);
        } catch (DataAccessException e) {
            logger.error(e.getMessage());
            response.setDato(null);
            response.setMensaje("Error al realizar el query en la base de datos");
            response.setError(e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    @DeleteMapping("/eliminar/{codigo}")
    public ResponseEntity<?> delete(@PathVariable Long codigo) {
        InfoTransactionEntity response = new InfoTransactionEntity();
        try {
            lugaresUseCase.eliminar(codigo);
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
}
