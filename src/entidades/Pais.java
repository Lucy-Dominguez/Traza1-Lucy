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

public class Pais {
    private Long id;
    private String nombre;

    private Set<Provincia> provincias = new HashSet<>();
}
