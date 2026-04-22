package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.rest.controller;

import ec.gpf.adm.miportal_backend.modules.servicios.application.port.in.WfRegistrosPlanDentalServicePortUseCase;
import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfRegistrosPlanDental;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.rest.dto.request.RegistrosPlanDentalRequest;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.rest.mapper.RegistrosPlanDentalDtoMapper;
import ec.gpf.adm.miportal_backend.shared.utils.InfoTransactionEntity;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = "*", allowedHeaders = "*")
@RestController
@RequestMapping("api/registrosPlanDental")
public class RegistrosPlanDentalController {

    private static final Logger logger = LoggerFactory.getLogger(RegistrosPlanDentalController.class);

    @Autowired
    private WfRegistrosPlanDentalServicePortUseCase planDentalUseCase;
    @Autowired private RegistrosPlanDentalDtoMapper mapper;

    @GetMapping("/porCodigoPersona/{codigoPersona}")
    public ResponseEntity<?> buscarPorCodigoPersona(@PathVariable Long codigoPersona) {
        InfoTransactionEntity response = new InfoTransactionEntity();
        try {
            WfRegistrosPlanDental entity = planDentalUseCase.buscarPorCodigoPersona(codigoPersona);
            response.setDato(entity != null ? mapper.toDto(entity) : null);
            response.setMensaje(entity == null ? "La lista se encuentra vacía" : "Información cargada exitósamente");
            response.setError(null);
            return ResponseEntity.ok(response);
        } catch (DataAccessException e) {
            logger.error(e.getMessage());
            response.setDato(null);
            response.setMensaje("Error al realizar el insert en la base de datos");
            response.setError(e.getMessage().concat(" : ").concat(e.getMostSpecificCause().getMessage()));
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    @PostMapping("/crear")
    public ResponseEntity<?> crear(@RequestBody RegistrosPlanDentalRequest request) {
        InfoTransactionEntity response = new InfoTransactionEntity();
        try {
            WfRegistrosPlanDental nuevo = planDentalUseCase.guardar(mapper.toDomain(null, request));
            response.setDato(mapper.toDto(nuevo));
            response.setMensaje("El registro ha sido creado con éxito!");
            response.setError(null);
            return ResponseEntity.status(HttpStatus.CREATED).body(response);
        } catch (DataAccessException e) {
            logger.error(e.getMessage());
            response.setDato(null);
            response.setMensaje("Error al realizar al insertar el registro en la base de datos");
            response.setError(e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    @PutMapping("/actualizar/{codigoPersona}")
    public ResponseEntity<?> actualizar(@RequestBody RegistrosPlanDentalRequest request,
                                        @PathVariable Long codigoPersona) {
        InfoTransactionEntity response = new InfoTransactionEntity();
        WfRegistrosPlanDental actual = planDentalUseCase.buscarPorCodigo(codigoPersona);
        if (actual == null) {
            response.setDato(null);
            response.setMensaje("No se pudo editar, el ID: " + codigoPersona + " no existe en la base de datos!");
            response.setError(null);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }
        try {
            actual.setCodigoTipoPlan(request.getCodigoTipoPlan());
            actual.setEstado(request.getEstado());
            actual.setValorActual(request.getValorActual());
            actual.setFechaActualizacion(request.getFechaActualizacion());
            WfRegistrosPlanDental actualizado = planDentalUseCase.guardar(actual);
            response.setDato(mapper.toDto(actualizado));
            response.setMensaje("El registro ha sido actualizado con éxito!");
            response.setError(null);
            return ResponseEntity.status(HttpStatus.CREATED).body(response);
        } catch (DataAccessException e) {
            logger.error(e.getMessage());
            response.setDato(null);
            response.setMensaje("Error al realizar al insertar el registro en la base de datos");
            response.setError(e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }
}
