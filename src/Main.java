import entidades.*;
import repositorios.InMemoryRepository;

import java.time.LocalTime;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;

public class Main {
    public static void main(String[] args) {
        InMemoryRepository<Empresa> empresaRepository = new InMemoryRepository<>();

        // Crear un país (Argentina)
        Pais argentina = Pais.builder()
                .id(1L)
                .nombre("Argentina")
                .build();

        // Crear una provincia relacionarla con el país (Buenos Aires).
        Provincia buenosAires = Provincia.builder()
                .id(101L)
                .nombre("Buenos Aires")
                .pais(argentina)
                .build();

        // Crear 1 localidad de Buenos Aires, estableciendo su relación (Caba)
        Localidad CABA = Localidad.builder()
                .id(201L)
                .nombre("CABA")
                .provincia(buenosAires)
                .build();

        // Crear un domicilio para Caba
        Domicilio domicilioCABA = Domicilio.builder()
                .id(301L)
                .calle("Mariano Moreno")
                .numero(122)
                .cp(7824)
                .localidad(CABA)
                .build();

        // Crear otra localidad de Buenos Aires, estableciendo su relación (La Plata)
        Localidad LaPlata = Localidad.builder()
                .id(202L)
                .nombre("La Plata")
                .provincia(buenosAires)
                .build();

        // Crear un domicilio para La Plata
        Domicilio domicilioLaPlata = Domicilio.builder()
                .id(302L)
                .calle("Manuel Belgrano")
                .numero(324)
                .cp(7824)
                .localidad(CABA)
                .build();
        // Crear otra provincia relacionarla con el país (Córdoba)
        Provincia Cordoba = Provincia.builder()
                .id(102L)
                .nombre("Córdoba")
                .pais(argentina)
                .build();

        // Crear 1 localidad de Córdoba, estableciendo su relación (Córdoba Capital)
        Localidad CordobaCapital = Localidad.builder()
                .id(203L)
                .nombre("Cordoba Capital")
                .provincia(Cordoba)
                .build();

        // Crear un domicilio para Córdoba Capital.
        Domicilio domicilioCordobaCapital = Domicilio.builder()
                .id(303L)
                .calle("San Martin")
                .numero(652)
                .cp(7824)
                .localidad(CordobaCapital)
                .build();

        // Crear otra  localidad de Córdoba, estableciendo su relación (Villa Carlos Paz)
        Localidad VillaCarloPaz = Localidad.builder()
                .id(204L)
                .nombre("Villa Carlos Paz")
                .provincia(Cordoba)
                .build();

        // Crear un domicilio para Villa Carlos Paz
        Domicilio domicilioVillaCarlosPaz = Domicilio.builder()
                .id(304L)
                .calle("Paso de los Andes")
                .numero(254)
                .cp(7824)
                .localidad(VillaCarloPaz)
                .build();

        // Crear la Sucursal1 y relacionarla con el domicilio de Caba
        Sucursal sucursal1 = Sucursal.builder()
                .id(401L)
                .nombre("La casona CABA")
                .horarioApertura(LocalTime.of(8,0))
                .horarioCierre(LocalTime.of(13,30))
                .esCasaMatriz(true)
                .domicilio(domicilioCABA)
                .build();

        // Crear la Sucursal2 y relacionarla con el domicilio de La Plata
        Sucursal sucursal2 = Sucursal.builder()
                .id(402L)
                .nombre("Mucho cafe La Plata")
                .horarioApertura(LocalTime.of(13,0))
                .horarioCierre(LocalTime.of(18,30))
                .esCasaMatriz(false)
                .domicilio(domicilioLaPlata)
                .build();

        // Crear la Sucursal3 y relacionarla con el domicilio de Córdoba Capital
        Sucursal sucursal3 = Sucursal.builder()
                .id(403L)
                .nombre("La casona Córdoba Capital")
                .horarioApertura(LocalTime.of(8,0))
                .horarioCierre(LocalTime.of(13,30))
                .esCasaMatriz(true)
                .domicilio(domicilioCordobaCapital)
                .build();

        // Crear  la Sucursal4 y relacionarla con el domicilio de Villa Carlos Paz
        Sucursal sucursal4 = Sucursal.builder()
                .id(404L)
                .nombre("Paris Villa Carlo Paz")
                .horarioApertura(LocalTime.of(8,0))
                .horarioCierre(LocalTime.of(20,30))
                .esCasaMatriz(false)
                .domicilio(domicilioVillaCarlosPaz)
                .build();

        // Crear la Empresa1 y relacionarlas con la sucursal 1 y 2
        Empresa empresa1 = Empresa.builder()
                .nombre("Mostaza")
                .razonSocial("Mostaza S.A.")
                .cuit(85458565)
                .sucursales(new HashSet<>(Set.of(sucursal1,sucursal2)))
                .build();

        // Crear la Empresa2 y relacionarla con la sucursal 3 y 4
        Empresa empresa2 = Empresa.builder()
                .nombre("KFC")
                .razonSocial("KFC S.R.L")
                .cuit(85456874)
                .sucursales(new HashSet<>(Set.of(sucursal3,sucursal4)))
                .build();
        // Asignar empresa a sucursales
        sucursal1.setEmpresa(empresa1);
        sucursal2.setEmpresa(empresa1);
        sucursal3.setEmpresa(empresa2);
        sucursal4.setEmpresa(empresa2);

        // Guardar empresas en el repositorio
        empresaRepository.save(empresa1);
        empresaRepository.save(empresa2);

        // Mostrar todas las empresas
        System.out.println("EMPRESAS:");
        List<Empresa> todasLasEmpresas = empresaRepository.findAll();
        todasLasEmpresas.forEach(System.out::println);

        // Buscar empresa por ID
        Optional<Empresa> empresaEncontrada = empresaRepository.findById(1L);
        empresaEncontrada.ifPresent(e -> System.out.println("Empresa por ID 1: " + e));

        // Buscar empresa por nombre
        List<Empresa> empresasPorNombre = empresaRepository.genericFindByField("nombre", "Mostaza");
        System.out.println("Empresas con nombre 'Mostaza':");
        empresasPorNombre.forEach(System.out::println);

        // Actualizar empresa por ID
        Empresa empresaActualizada = Empresa.builder()
                .id(1L)
                .nombre("Mostaza Actualizada")
                .razonSocial("Mostaza S.R.L. Actualizada")
                .cuit(85458565)
                .sucursales(empresa1.getSucursales())
                .build();

        empresaRepository.genericUpdate(1L, empresaActualizada);
        Optional<Empresa> empresaVerificada = empresaRepository.findById(1L);
        empresaVerificada.ifPresent(e -> System.out.println("Empresa después de la actualización: " + e));

        // Eliminar empresa por ID
        empresaRepository.genericDelete(1L);
        Optional<Empresa> empresaEliminada = empresaRepository.findById(1L);
        if (empresaEliminada.isEmpty()) {
            System.out.println("La empresa con ID 1 ha sido eliminada.");
        }

        // Mostrar todas las empresas restantes
        System.out.println("Todas las empresas después de la eliminación:");
        List<Empresa> empresasRestantes = empresaRepository.findAll();
        empresasRestantes.forEach(System.out::println);
        System.out.println("Mostrar las sucursales de una empresa determinada");

        // Mostrar las sucursales de una empresa deerminada
        Optional<Empresa> empresa = empresaRepository.findById(2L);
        if (empresa.isPresent()) {
            System.out.println("Sucursales de la empresa con ID "  + ":");
            Set<Sucursal> sucursales = empresa.get().getSucursales();
            sucursales.forEach(System.out::println);
        } else {
            System.out.println("Empresa con ID " + " no encontrada.");
        }

    }
}