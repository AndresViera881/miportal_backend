package ec.gpf.adm.miportal_backend.modules.bpm.infrastructure.adapters.persistence.adapter.rest;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Item del grid de prefactura JDE.
 */
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor

public class PrefacturaItemsJdeDto {
    @JsonProperty("Cantifad_UORG")
    private int cantidadUorg;

    @JsonProperty("Item_LITM")
    private String itemLitm;

    @JsonProperty("Precio_UPRC")
    private double precioUprc;

    @JsonProperty("TaxableYN")
    private String taxableYN;
}
