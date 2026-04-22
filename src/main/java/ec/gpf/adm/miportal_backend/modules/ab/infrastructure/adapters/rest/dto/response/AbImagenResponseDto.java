package ec.gpf.adm.miportal_backend.modules.ab.infrastructure.adapters.rest.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

/**
 * Response DTO para AbImagen.
 * El campo imagen (byte[]) se omite — se serializa como base64 en el frontend
 * o se expone por separado si es necesario descargarlo.
 * El PK compuesto se aplana en dos campos.
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class AbImagenResponseDto {
    private long   persona;
    private long   codigo;
    private byte[] imagen;          // se serializa como array de bytes en JSON
    private Long   tipoImagen;
    private Date fechaCreacion;
    private String usuarioCreacion;
    private Date   fechaActualizacion;
    private String usuarioActualizacion;
    private Long   personaAdicional;
}
