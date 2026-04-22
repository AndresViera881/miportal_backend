package ec.gpf.adm.miportal_backend.modules.bpm.infrastructure.adapters.persistence.adapter.rest;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

/**
 * Request body para POST /api/prefactura/generarPrefactura.
 * Se envía directamente al servicio externo JDE vía RestTemplate.
 */

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class PrefacturaJdeDto {
    @JsonProperty("UnidadNegocio_MCU")
    private String unidadNegocioMcu;

    @JsonProperty("Identificacion_TAX")
    private String identificacionTax;

    @JsonProperty("GridIn_1_2")
    private List<PrefacturaItemsJdeDto> gridIn12;

    @JsonProperty("P4210_Version")
    private String p4210Version;

    @JsonProperty("TipoBusqueda_AT1")
    private String tipoBusquedaAt1;
}
