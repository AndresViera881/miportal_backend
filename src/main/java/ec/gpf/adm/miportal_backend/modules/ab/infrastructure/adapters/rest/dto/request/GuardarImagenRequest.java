package ec.gpf.adm.miportal_backend.modules.ab.infrastructure.adapters.rest.dto.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Request DTO para guardar fotografía de un colaborador.
 * Reemplaza el uso directo de AbImagen (domain model) como @RequestBody
 * en WfUsuariosController.guardarFotografia().
 *
 * El campo base64 lleva el prefijo data:image/...;base64, — se separa en el mapper.
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class GuardarImagenRequest {
    private long   persona;     // FK → AB_PERSONAS.CODIGO
    private long   codigo;      // parte del PK compuesto
    private String base64;      // data:image/jpeg;base64,/9j/4AA...
    private Long   tipoImagen;  // FK → AB_TIPOS_IMAGEN.CODIGO (1 = foto de perfil)
    private String usuarioCreacion;
}
