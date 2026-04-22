package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.rest.controller;

import ec.gpf.adm.miportal_backend.modules.servicios.application.port.in.WfTablaPrestamosServicePortUseCase;
import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfTablaPrestamos;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.rest.dto.response.WfTablaPrestamoResponseDto;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.rest.mapper.WfTablaPrestamosDtoMapper;
import ec.gpf.adm.miportal_backend.shared.utils.InfoTransactionEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@CrossOrigin(origins = "*", allowedHeaders = "*")
@RestController
@RequestMapping("/api/catalogo")
public class TablaPrestamosController {
    @Autowired
    private WfTablaPrestamosServicePortUseCase tablaPrestamosService;

    @Autowired
    private WfTablaPrestamosDtoMapper mapper;

    @GetMapping("/tablaPrestamos")
    public ResponseEntity<?> tablaPrestamos() {
        InfoTransactionEntity response = new InfoTransactionEntity();

        try {
            List<WfTablaPrestamos> lista = tablaPrestamosService.buscarTodo();
            List<WfTablaPrestamoResponseDto> dtoList = mapper.toDtoList(lista);
            response.setDato(dtoList);
            response.setMensaje(dtoList.isEmpty()
                    ? "La lista está vacía"
                    : "Información cargada exitosamente");
            return ResponseEntity.ok(response);

        } catch (DataAccessException e) {
            response.setMensaje("Error al consultar");
            response.setError(e.getMessage());
            return ResponseEntity.internalServerError().body(response);
        }
    }
}
