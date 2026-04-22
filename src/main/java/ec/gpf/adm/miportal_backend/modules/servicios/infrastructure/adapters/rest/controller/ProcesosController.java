package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.rest.controller;

import ec.gpf.adm.miportal_backend.modules.servicios.application.port.in.WfProcesosServicePortUseCase;
import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfProcesos;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.rest.dto.response.WfProcesoResponseDto;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.rest.mapper.WfProcesosDtoMapper;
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

@CrossOrigin(origins = "*", allowedHeaders = "*")
@RestController
@RequestMapping("api/procesos")
public class ProcesosController {
    private static Logger logger = LoggerFactory.getLogger(ProcesosController.class);

    @Autowired
    private WfProcesosServicePortUseCase procesosService;
    @Autowired
    private WfProcesosDtoMapper mapper;

    @GetMapping("/procesoPorCodigo")
    public ResponseEntity<?> procesosBeneficios(
            @RequestParam Long codigoProceso) {
        InfoTransactionEntity response = new InfoTransactionEntity();
        try {
            WfProcesos proceso = procesosService.obtenerProcesosPorCodigo(codigoProceso);
            if (proceso == null) {
                response.setDato(null);
                response.setMensaje("El proceso no existe");
                response.setError(null);
                return ResponseEntity.ok(response);
            }
            WfProcesoResponseDto dto = mapper.toDto(proceso);
            response.setDato(dto);
            response.setMensaje("La información se ha cargado exitosamente");
            response.setError(null);
            return ResponseEntity.ok(response);
        } catch (DataAccessException e) {
            logger.error(e.getMessage());
            response.setDato(null);
            response.setMensaje("Error al realizar la consulta en la base de datos");
            response.setError(e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    @GetMapping("/listarPorPagina")
    public ResponseEntity<?> listarPorPagina(
            @RequestParam(defaultValue = "0") Integer pagina,
            @RequestParam(defaultValue = "10") Integer cantidad) {
        InfoTransactionEntity response = new InfoTransactionEntity();
        Pageable pageable = PageRequest.of(pagina, cantidad);
        try {
            Page<WfProcesos> lista = procesosService.listarTodas(pageable);
            Page<WfProcesoResponseDto> dtoPage = lista.map(mapper::toDto);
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
}
