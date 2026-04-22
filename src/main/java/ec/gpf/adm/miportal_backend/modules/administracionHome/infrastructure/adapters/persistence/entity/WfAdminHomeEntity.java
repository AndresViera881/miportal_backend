package ec.gpf.adm.miportal_backend.modules.administracionHome.infrastructure.adapters.persistence.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;
import java.util.Date;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name="WF_ADMIN_HOME")
public class WfAdminHomeEntity implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @SequenceGenerator(name="WfAhSeq", sequenceName="WF_AH_SEQ",allocationSize = 1)
    @GeneratedValue(generator="WfAhSeq")
    @Column(name="CODIGO", updatable=false, unique=true, nullable=false, precision=12)
    private Long codigo;

    @Column(name="CODIGO_DIVISION")
    private Long codigoDivision;

    @Column(name="CODIGO_PADRE")
    private Long codigoPadre;

    @Column(name="TIPO_CONTENEDOR")
    private String tipoContenedor;

    @Column(name="NOMBRE")
    private String nombre;

    @Column(name="COMENTARIO")
    private String comentario;

    @Column(name="ACTIVO")
    private String activo;

    @Column(name="TIPO_IMAGEN_CONTENEDOR")
    private String tipoImagenContenedor;

    @Column(name = "ICONO_CARD")
    private String iconoCard;

    @Lob
    @Column(name = "IMAGEN_CARD")
    private byte[] imagenCard;

    @Column(name="TIPO_CONTENIDO")
    private String tipoContenido;

    @Column(name = "URL")
    private String url;

    @Column(name = "NOMBRE_PDF")
    private String nombrePdf;

    @Lob
    @Column(name = "ARCHIVO_PDF")
    private byte[] archivoPdf;

    @Column(name="USUARIO_ACTUALIZACION")
    private String usuarioActualizacion;

    @Column(name="FECHA_ACTUALIZACION")
    private Date fechaActualizacion;

    @Column(name="VISTA_CARD")
    private String vistaCard;

    @Transient
    private String base64Archivo;

    @Transient
    private String base64Imagen;

    @PrePersist
    public void prePersist() {
        this.fechaActualizacion = new Date();
    }
}
