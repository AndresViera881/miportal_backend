package ec.gpf.adm.miportal_backend.modules.servicios.domain.model;

import java.io.Serializable;

/** Value object: PK compuesta de WfSolicitudesColaboradorDet (codigoSolicitudColaborador + linea). */
public class WfSolicitudesColaboradoresDetPK implements Serializable {
    private long codigoSolicitudColaborador;
    private long linea;

    public WfSolicitudesColaboradoresDetPK() {}
    public WfSolicitudesColaboradoresDetPK(long codigoSolicitudColaborador, long linea) {
        this.codigoSolicitudColaborador = codigoSolicitudColaborador;
        this.linea = linea;
    }
    public long getCodigoSolicitudColaborador() { return codigoSolicitudColaborador; }
    public void setCodigoSolicitudColaborador(long v) { this.codigoSolicitudColaborador = v; }
    public long getLinea() { return linea; }
    public void setLinea(long v) { this.linea = v; }
}
