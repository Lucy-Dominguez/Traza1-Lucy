package entidades;

import lombok.*;
import lombok.experimental.SuperBuilder;

import java.time.LocalTime;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder
@ToString(exclude = "empresa") // Excluir empresa para evitar recursión infinita

public class Sucursal {
    private Long id;
    private String nombre;
    private LocalTime horarioApertura;
    private LocalTime horarioCierre;
    private boolean esCasaMatriz;

    private Empresa empresa; // relación 1:n (Empresa → Sucursal)
    private Domicilio domicilio; // 1:1 (dirección: Sucursal conoce a Domicilio)
}
