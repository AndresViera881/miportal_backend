package ec.gpf.adm.miportal_backend.modules.bpm.infrastructure.adapters.persistence.adapter.jpa.entity;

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
@Table(name = "WF_DOCUMENTOS")
public class WfDocumentosEntity implements Serializable {
    @Id
    @Column(name = "CODIGO", nullable = false)
    @GeneratedValue(generator="WfDocSeq")
    @SequenceGenerator(name="WfDocSeq",sequenceName="WF_DOC_SEQ",allocationSize = 1)
    private long codigo;

    @Column(name = "CODIGO_PROCESO", nullable = false)
    private Long codigoProceso;

    @Lob
    @Column(name = "CONTENIDO")
    private byte[] contenido;

    @Column(name = "DESCRIPCION")
    private String descripcion;

    @Column(name = "MIME_TYPE", nullable = false)
    private String mimeType;

    @Column(name = "FILE_NAME", nullable = false)
    private String fileName;

    @Column(name = "FECHA_CREACION", nullable = false)
    private Date fechaCreacion;

    @PrePersist
    public void prePersist() {
        this.fechaCreacion = new Date();
    }

    @Column(name = "USUARIO_CREACION", nullable = false)
    private String usuarioCreacion;

    @Column(name = "TIPO_DOCUMENTO", nullable = false)
    private String tipoDocumento;

    @Column(name = "DIRIGIDO_A", nullable = false)
    private String dirigidoA;

    @Column(name = "EXTENSIONES_PERMITIDAS", nullable = true)
    private String extensionesPermitidas;

    @Column(name = "COMENTARIO")
    private String comentario;

    @Column(name = "ACTIVO")
    private String activo;

    @Column(name = "OBLIGATORIO")
    private String obligatorio;

    @Transient
    private String base64;
}
