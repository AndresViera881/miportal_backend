package ec.gpf.adm.miportal_backend.modules.seguridad.infrastructure.adapters.persistence.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class TokenResponse {
    public String id;
    public String username;
    public String userId;
    public String ipAddress;
    public String start;
    public String lastAccess;
    public String rememberMe;
    public Object clients;
}
