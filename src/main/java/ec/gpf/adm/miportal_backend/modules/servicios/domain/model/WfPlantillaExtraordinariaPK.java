package ec.gpf.adm.miportal_backend.modules.servicios.domain.model;

import java.io.Serializable;
/** Value object: PK compuesta de WfPlantillaExtraordinaria (codigoPlantilla + codigoPersona). */
public class WfPlantillaExtraordinariaPK implements Serializable {
    private long codigoPlantilla;
    private long codigoPersona;

    public WfPlantillaExtraordinariaPK() {}
    public WfPlantillaExtraordinariaPK(long codigoPlantilla, long codigoPersona) {
        this.codigoPlantilla = codigoPlantilla;
        this.codigoPersona   = codigoPersona;
    }
    public long getCodigoPlantilla() { return codigoPlantilla; }
    public void setCodigoPlantilla(long v) { this.codigoPlantilla = v; }
    public long getCodigoPersona() { return codigoPersona; }
    public void setCodigoPersona(long v) { this.codigoPersona = v; }
}
