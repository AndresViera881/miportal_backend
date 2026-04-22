package ec.gpf.adm.miportal_backend.modules.servicios.domain.model;

import java.io.Serializable;

/** Value object: PK compuesta de WfPlantillasDetalle (codigoPlantilla + linea). */
public class WfPlantillasDetallePK implements Serializable {
    private long codigoPlantilla;
    private long linea;

    public WfPlantillasDetallePK() {}
    public WfPlantillasDetallePK(long codigoPlantilla, long linea) {
        this.codigoPlantilla = codigoPlantilla;
        this.linea = linea;
    }
    public long getCodigoPlantilla() { return codigoPlantilla; }
    public void setCodigoPlantilla(long v) { this.codigoPlantilla = v; }
    public long getLinea() { return linea; }
    public void setLinea(long v) { this.linea = v; }
}
