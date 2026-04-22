package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.rest.controller.gestionMatrizPrestamos;

import ec.gpf.adm.miportal_backend.modules.servicios.application.dto.TiposPrestamosDto;
import ec.gpf.adm.miportal_backend.modules.servicios.application.port.in.WfTipoPrestamosServicePortUseCase;
import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.gestionMatrizPrestamos.WfTipoPrestamos;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.rest.dto.request.FiltrosRequest;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.rest.dto.request.gestionMatrizPrestamos.TiposPrestamosRequest;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.rest.mapper.gestionMatrizPrestamos.TiposPrestamosRestMapper;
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
@RequestMapping("/api/tiposPrestamos")
public class TiposPrestamosController {
    private static final Logger logger = LoggerFactory.getLogger(TiposPrestamosController.class);

    @Autowired
    private WfTipoPrestamosServicePortUseCase tipoPrestamosUseCase;
    @Autowired private TiposPrestamosRestMapper mapper;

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
            Page<TiposPrestamosDto> lista = tipoPrestamosUseCase.buscarFiltrosBusqueda(
                    filtrosRequest.getCodigo(), filtrosRequest.getNombre(), estadosFiltro, pageable);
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
    public ResponseEntity<?> create(@RequestBody TiposPrestamosRequest request) {
        InfoTransactionEntity response = new InfoTransactionEntity();
        try {
            WfTipoPrestamos nuevo = tipoPrestamosUseCase.guardar(mapper.toDomain(request));
            response.setDato(nuevo);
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
    public ResponseEntity<?> update(@RequestBody TiposPrestamosRequest request, @PathVariable Long codigo) {
        InfoTransactionEntity response = new InfoTransactionEntity();
        WfTipoPrestamos actual = tipoPrestamosUseCase.buscarPorCodigo(codigo);
        if (actual == null) {
            response.setDato(null);
            response.setMensaje("No se pudo editar, el ID: " + codigo + " no existe en la base de datos!");
            response.setError(null);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }
        try {
            actual.setEncaje(request.getEncaje());
            actual.setMontoMax(request.getMontoMax());
            actual.setMontoMin(request.getMontoMin());
            actual.setPlazoMax(request.getPlazoMax());
            actual.setPlazoMin(request.getPlazoMin());
            actual.setTasaNominal(request.getTasaNominal());
            actual.setCodigosNivelAprobacion(request.getCodigosNivelAprobacion());
            actual.setActivo(request.getActivo());
            actual.setUsuarioActualizacion(request.getUsuarioActualizacion());
            WfTipoPrestamos actualizado = tipoPrestamosUseCase.guardar(actual);
            response.setDato(actualizado);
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

    @GetMapping("/tiposPrestamos")
    public ResponseEntity<?> listarTiposPrestamos() {
        InfoTransactionEntity response = new InfoTransactionEntity();
        try {
            List<TiposPrestamosDto> lista = tipoPrestamosUseCase.buscarTiposPrestamos();
            response.setDato(lista);
            response.setMensaje(lista.isEmpty() ? "La lista se encuentra vacía" : "La información se ha cargado exitósamente");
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
}
