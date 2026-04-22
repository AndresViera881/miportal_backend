package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.rest.controller;

import ec.gpf.adm.miportal_backend.modules.servicios.application.dto.CelularesItemsDto;
import ec.gpf.adm.miportal_backend.modules.servicios.application.port.in.WfCabeceraCelularesServicePortUseCase;
import ec.gpf.adm.miportal_backend.modules.servicios.application.port.in.WfCelularesItemServicePortUseCase;
import ec.gpf.adm.miportal_backend.modules.servicios.application.port.in.WfCelularesServicePortUseCase;
import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfCabeceraCelulares;
import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfCelulares;
import ec.gpf.adm.miportal_backend.modules.servicios.domain.model.WfCelularesItem;
import ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.rest.dto.request.CelularesItemRequest;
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

import java.util.*;

@CrossOrigin(origins = "*", allowedHeaders = "*")
@RestController
@RequestMapping("/api/celularesItems")
public class CelularesItemController {

    private static final Logger logger = LoggerFactory.getLogger(CelularesItemController.class);

    @Autowired
    private WfCelularesServicePortUseCase celularesUseCase;
    @Autowired private WfCabeceraCelularesServicePortUseCase cabeceraCelularesUseCase;
    @Autowired private WfCelularesItemServicePortUseCase celularesItemUseCase;

    @PostMapping("/porListaItemsCelulares")
    public ResponseEntity<?> listaCelularesItems(
            @RequestParam String codigosItems,
            @RequestBody List<Long> codigosCelulares) {
        InfoTransactionEntity response = new InfoTransactionEntity();
        String[] arr = codigosItems.split(",");
        List<Long> codigosDeItems = new ArrayList<>();
        for (String c : arr) {
            codigosDeItems.add(Long.parseLong(c.trim()));
        }

        try {
            List<CelularesItemsDto> listaTotal = new ArrayList<>();
            for (Long codigoItem : codigosDeItems) {
                listaTotal.addAll(celularesItemUseCase.listarCelularesPorPlan(codigoItem));
            }
            Map<String, Object> resultado = new HashMap<>();
            resultado.put("celularesItems", listaTotal);
            if (!codigosCelulares.isEmpty()) {
                List<WfCelulares> celulares = celularesUseCase.listarCelularesPorlistaCodigos(codigosCelulares);
                resultado.put("celulares", celulares);
            }
            response.setDato(resultado);
            response.setMensaje("Información cargada exitósamente");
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

    @PostMapping("/guardar/{nombreUsuario}/{codigoProveedor}")
    public ResponseEntity<?> guardarCabeceraItems(
            @PathVariable String nombreUsuario,
            @PathVariable Long codigoProveedor,
            @RequestBody List<WfCelularesItem> listaCelularesItems) {
        InfoTransactionEntity response = new InfoTransactionEntity();
        Calendar cal = Calendar.getInstance();
        WfCabeceraCelulares nuevaCabecera = new WfCabeceraCelulares();
        nuevaCabecera.setNombreUsuario(nombreUsuario);
        nuevaCabecera.setAnio(cal.get(Calendar.YEAR));
        nuevaCabecera.setMes(cal.get(Calendar.MONTH) + 1);
        nuevaCabecera.setFechaIngreso(new Date());
        nuevaCabecera.setNoDisponible("S");
        nuevaCabecera.setCodigoProveedor(codigoProveedor);
        nuevaCabecera = cabeceraCelularesUseCase.guardar(nuevaCabecera);
        final long codigoCabecera = nuevaCabecera.getCodigo();
        for (WfCelularesItem item : listaCelularesItems) {
            item.getId().setCodigoCabecera(codigoCabecera);
        }
        try {
            celularesItemUseCase.guardarListaCelularesItem(listaCelularesItems);
            response.setDato(null);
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

    @GetMapping("/listarCelularesPorItemPlan")
    public ResponseEntity<?> listarPorPagina(
            @RequestParam Long codigoItem,
            @RequestParam(defaultValue = "0")  Integer pagina,
            @RequestParam(defaultValue = "10") Integer cantidad) {
        InfoTransactionEntity response = new InfoTransactionEntity();
        Pageable pageable = PageRequest.of(pagina, cantidad);
        try {
            Page<CelularesItemsDto> lista = celularesItemUseCase.listarCelularesPorPlan(codigoItem, pageable);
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

    @PutMapping("/actualizarDisponibilidad")
    public ResponseEntity<?> actualizarDisponibilidad(@RequestBody CelularesItemRequest request) {
        InfoTransactionEntity response = new InfoTransactionEntity();
        try {
            celularesItemUseCase.actualizarDisponibilidad(
                    request.getCodigoCabecera(), request.getCodigoItem(),
                    request.getCodigoCelular(), request.getNoDisponible());
            response.setDato(null);
            response.setMensaje("El registro ha sido actualizado con éxito!");
            response.setError(null);
            return ResponseEntity.status(HttpStatus.CREATED).body(response);
        } catch (DataAccessException e) {
            logger.error(e.getMessage());
            response.setDato(null);
            response.setMensaje("Error al actualizar en la base de datos");
            response.setError(e.getMessage().concat(": ").concat(e.getMostSpecificCause().getMessage()));
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }
}
