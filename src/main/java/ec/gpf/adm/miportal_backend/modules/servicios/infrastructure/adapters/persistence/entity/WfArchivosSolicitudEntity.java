package ec.gpf.adm.miportal_backend.modules.servicios.infrastructure.adapters.persistence.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;
import java.util.Date;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "WF_ARCHIVOS_SOLICITUD")
public class WfArchivosSolicitudEntity implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @Column(name = "CODIGO", nullable = false)
    @GeneratedValue(generator="WfArcSeq")
    @SequenceGenerator(name="WfArcSeq",sequenceName="WF_ARC_SEQ",allocationSize = 1)
    private long codigo;

    @Column(name = "MIME_TYPE", nullable = false)
    private String mimeType;

    @Column(name = "FILENAME", nullable = false)
    private String fileName;

    @Column(name = "FULL_FILENAME", nullable = false)
    private String fullFileName;

    @Column(name = "TITULO")
    private String titulo;

    @Column(name = "DESCRIPCION")
    private String descripcion;

    @Column(name = "FECHA_CREACION", nullable = false)
    private Date fechaCreacion;
    @PrePersist
    public void prePersist() {
        this.fechaCreacion = new Date();
    }

    @Column(name = "NOMBRE_USUARIO", nullable = false)
    private String nombreUsuario;

    @Lob
    @Column(name = "CONTENIDO")
    private byte[] contenido;

    @Column(name = "TAMANO")
    private Long tamano;

    @Transient
    private String tamanoConFormato;

    @Column(name = "CODIGO_SOLICITUD_COLABORADOR")
    private Long codigoSolicitudColaborador;

    @Column(name = "ARCHIVO_EMERGENTE", nullable = true)
    private String archivoEmergente;

    @Column(name = "CODIGO_DOCUMENTO", nullable = true)
    private Long codigoDocumento;

    @Column(name = "VALIDACION_SOLICITUD", nullable = true)
    private String validacionSolicitud;

    @Column(name = "USUARIO_VALIDACION", nullable = true)
    private String usuarioValidacion;

    @Transient
    private String descripcionDocumento;

    @Transient
    private String base64;
}
