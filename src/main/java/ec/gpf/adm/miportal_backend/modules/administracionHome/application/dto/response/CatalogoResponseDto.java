package ec.gpf.adm.miportal_backend.modules.administracionHome.application.dto.response;

public class CatalogoResponseDto {
    private Long codigo;
    private String nombre;

    public CatalogoResponseDto() {}

    public CatalogoResponseDto(Long codigo, String nombre) {
        this.codigo = codigo;
        this.nombre = nombre;
    }

    public Long getCodigo() { return codigo; }
    public void setCodigo(Long codigo) { this.codigo = codigo; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
}
