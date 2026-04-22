package ec.gpf.adm.miportal_backend.modules.servicios.domain.model;

import java.io.Serializable;


/** Value object: PK compuesta de WfTablasAmortizacion (codigoSolicitudColaborador + numeroCuota). */
public class WfTablasAmortizacionPK implements Serializable {
    private long codigoSolicitudColaborador;
    private long numeroCuota;

    public WfTablasAmortizacionPK() {}
    public WfTablasAmortizacionPK(long codigoSolicitudColaborador, long numeroCuota) {
        this.codigoSolicitudColaborador = codigoSolicitudColaborador;
        this.numeroCuota                = numeroCuota;
    }
    public long getCodigoSolicitudColaborador() { return codigoSolicitudColaborador; }
    public void setCodigoSolicitudColaborador(long v) { this.codigoSolicitudColaborador = v; }
    public long getNumeroCuota() { return numeroCuota; }
    public void setNumeroCuota(long v) { this.numeroCuota = v; }
}
