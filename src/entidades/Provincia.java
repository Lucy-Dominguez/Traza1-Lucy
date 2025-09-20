package entidades;

import lombok.*;
import lombok.experimental.SuperBuilder;

import java.util.HashSet;
import java.util.Set;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder

public class Provincia {
    private Long id;
    private String nombre;

    private Pais pais; // relación n:1 (Provincia → Pais)
    private Set<Localidad> localidades = new HashSet<>(); // relación 1:n (Pais → Provincia)
}
