package ec.gpf.adm.miportal_backend.modules.administracionHome.infrastructure.adapters.rest.controller;

import ec.gpf.adm.miportal_backend.modules.administracionHome.application.port.in.SliderHomeUseCase;
import ec.gpf.adm.miportal_backend.modules.administracionHome.infrastructure.adapters.rest.dto.response.SliderHomeResponseDto;
import ec.gpf.adm.miportal_backend.shared.utils.InfoTransactionEntity;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * Adaptador de entrada REST para el Slider del Home.
 * Endpoint de solo lectura — el slider es consultado por el frontend al cargar la página.
 */
@CrossOrigin(origins = "*", allowedHeaders = "*")
@RestController
@RequestMapping("/api/sliderHome")
public class SliderHomeController {

    private static final Logger logger = LoggerFactory.getLogger(SliderHomeController.class);

    private final SliderHomeUseCase sliderHomeUseCase;

    public SliderHomeController(SliderHomeUseCase sliderHomeUseCase) {
        this.sliderHomeUseCase = sliderHomeUseCase;
    }

    /** GET /api/sliderHome/activos — retorna imágenes activas en Base64 */
    @GetMapping("/activos")
    public ResponseEntity<?> listarSliderActivos() {
        InfoTransactionEntity response = new InfoTransactionEntity();
        try {
            List<SliderHomeResponseDto> lista = sliderHomeUseCase.listarSliderActivos();
            response.setDato(lista);
            response.setMensaje(lista.isEmpty()
                    ? "No hay imágenes activas en el slider"
                    : "Información cargada exitosamente");
            response.setError(null);
            return new ResponseEntity<>(response, HttpStatus.OK);
        } catch (DataAccessException e) {
            logger.error("Error al cargar slider activo: {}", e.getMessage());
            response.setDato(null);
            response.setMensaje("Error al realizar la consulta en la base de datos");
            response.setError(e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

}
