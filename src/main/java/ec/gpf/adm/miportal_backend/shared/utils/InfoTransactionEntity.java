package ec.gpf.adm.miportal_backend.shared.utils;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class InfoTransactionEntity {
    private String mensaje;
    private String error;
    private Object dato;
}
