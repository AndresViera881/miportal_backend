package ec.gpf.adm.miportal_backend.modules.redesHospitalarias.infrastructure.adapters.persistence.adapter.jpa.projection;

import java.util.Date;

public interface RedesHospitalariasFiltroResponse {
    Long getCodigo();
    String getNombre();
    String getComentario();
    String getActivo();
    String getUsuarioActualizacion();
    Date getFechaActualizacion();
}
