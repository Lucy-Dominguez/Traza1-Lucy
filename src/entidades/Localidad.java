package entidades;

import lombok.*;
import lombok.experimental.SuperBuilder;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder

public class Localidad {
    private Long id;
    private String nombre;

    private Provincia provincia; // n:1 (Localidad a Provincia)
}
