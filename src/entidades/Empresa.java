package entidades;

import lombok.*;
import lombok.experimental.SuperBuilder;

import java.util.HashSet;
import java.util.Set;

@Setter
@Getter
@ToString(exclude = "sucursales")  // Excluir sucursales para evitar recursión infinita
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder

public class Empresa {
    private Long id;
    private String nombre;
    private String razonSocial;
    private Integer cuit;
    private String logo;

    @Builder.Default
    private Set<Sucursal> sucursales = new HashSet<>(); // relación 1:n (Empresa → Sucursal)
}
