package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.rest.controller;

import ec.gpf.adm.miportal_backend.modules.servicios.application.port.in.WfActualizacionSaldosServicePortUseCase;
import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfActualizacionSaldos;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.rest.dto.request.ActualizacionSaldosRequest;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.rest.mapper.ActualizacionSaldosDtoMapper;
import ec.gpf.adm.miportal_backend.shared.utils.InfoTransactionEntity;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "*", allowedHeaders = "*")
@RestController
@RequestMapping("/api/saldos")
public class ActualizacionSaldosController {

    private static final Logger logger = LoggerFactory.getLogger(ActualizacionSaldosController.class);

    @Autowired
    private WfActualizacionSaldosServicePortUseCase actualizacionSaldosUseCase;
    @Autowired private ActualizacionSaldosDtoMapper mapper;

    @PostMapping("/guardar")
    public ResponseEntity<?> create(@RequestBody List<ActualizacionSaldosRequest> saldosRequest) {
        InfoTransactionEntity response = new InfoTransactionEntity();
        List<WfActualizacionSaldos> saldos = mapper.toDomainList(saldosRequest);
        try {
            List<WfActualizacionSaldos> guardados = actualizacionSaldosUseCase.guardarLista(saldos);
            response.setDato(guardados);
            response.setMensaje("El motivo de préstamo ha sido creado con éxito!");
            response.setError(null);
            return ResponseEntity.status(HttpStatus.CREATED).body(response);
        } catch (DataAccessException e) {
            logger.error(e.getMessage());
            response.setDato(null);
            response.setMensaje(null);
            response.setError(e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }
}
