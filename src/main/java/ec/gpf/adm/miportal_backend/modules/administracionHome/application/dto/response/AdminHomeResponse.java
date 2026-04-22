package ec.gpf.adm.miportal_backend.modules.administracionHome.application.dto.response;

import java.util.Date;

public interface AdminHomeResponse {
    Long getCodigo();
    Long getCodigoDivision();
    Long getCodigoPadre();
    String getTipoContenedor();
    String getDescripcion();
    Long getCodigoProveedor();
    String getActivo();
    String getNombre();
    String getComentario();
    String getIconoCard();
    String getUrl();
    String getTipoContenido();
    String getTipoImagenContenedor();
    String getUsuarioActualizacion();
    Date getFechaActualizacion();
    String getVistaCard();
    String getNombrePdf();
}
