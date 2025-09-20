package entidades;

import lombok.*;
import lombok.experimental.SuperBuilder;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder
@ToString(exclude = "localidad")

public class Domicilio {
    private Long id;
    private String calle;
    private Integer numero;
    private Integer cp;

    private Localidad localidad; // n:1 (Domicilio  a Localidad)
    private Sucursal sucursal; // 1:1 (Domicilio  a Sucursal)
}
