package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.Getter;
import lombok.Setter;

@Embeddable
@Getter
@Setter
public class WfTablasAmortizacionPk {
    private static final long serialVersionUID = 1L;

    @Column(name="CODIGO_SOLICITUD_COLABORADOR")
    private long codigoSolicitudColaborador;

    @Column(name="NUMERO_CUOTA")
    private long numeroCuota;

    public WfTablasAmortizacionPk() {
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof WfTablasAmortizacionPk that)) return false;
        WfTablasAmortizacionPk  castOther=(WfTablasAmortizacionPk)o;
        return codigoSolicitudColaborador == castOther.codigoSolicitudColaborador && numeroCuota == castOther.numeroCuota;
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int hash = 17;
        hash = hash * prime + ((int) (this.codigoSolicitudColaborador ^ (this.codigoSolicitudColaborador >>> 32)));
        hash = hash * prime + ((int) (this.numeroCuota ^ (this.numeroCuota >>> 32)));

        return hash;
    }
}
