package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Embeddable
public class WfCelularesItemPk implements Serializable {
    private static final long serialVersionUID = 1L;

    @Column(name="CODIGO_ITEM", unique=true, nullable=false, precision=12)
    private long codigoItem;

    @Column(name="CODIGO_CELULAR", unique=true, nullable=false, precision=12)
    private long codigoCelular;

    @Column(name="CODIGO_CABECERA", unique=true, nullable=false, precision=12)
    private long codigoCabecera;
}
