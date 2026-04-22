package ec.gpf.adm.miportal_backend.modules.servicios.domain.model;

import java.io.Serializable;

/** Value object: PK compuesta de WfCambiosEstadosSolicitud (codigoSolicitudColaborador + codigo). */
public class WfCambiosEstadoSolicitudPK implements Serializable {
    private long codigoSolicitudColaborador;
    private long codigo;

    public WfCambiosEstadoSolicitudPK() {}
    public WfCambiosEstadoSolicitudPK(long codigoSolicitudColaborador, long codigo) {
        this.codigoSolicitudColaborador = codigoSolicitudColaborador;
        this.codigo = codigo;
    }
    public long getCodigoSolicitudColaborador() { return codigoSolicitudColaborador; }
    public void setCodigoSolicitudColaborador(long v) { this.codigoSolicitudColaborador = v; }
    public long getCodigo() { return codigo; }
    public void setCodigo(long v) { this.codigo = v; }

}
