package mx.edu.uacm.LiterAlura.principal;

import mx.edu.uacm.LiterAlura.dto.AutorDTO;
import mx.edu.uacm.LiterAlura.dto.LibroDTO;
import mx.edu.uacm.LiterAlura.service.AutorService;
import mx.edu.uacm.LiterAlura.service.LibroService;

import java.util.Optional;
import java.util.List;
import java.util.Scanner;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Principal {
    private final Scanner teclado = new Scanner(System.in);
    private LibroService libroService;
    private AutorService autorService;

    @Autowired  // Anotación explícita para claridad
    public Principal(LibroService libroService, AutorService autorService) {
        this.libroService = libroService;
        this.autorService = autorService;
        System.out.println("Servicios inyectados correctamente: " +
                (libroService != null && autorService != null));
    }

    public Principal() {

    }

    public void muestraElMenu() {
        int opcion = -1;

        while (opcion != 0) {
            var menu = """
                    -----------------------------------------------
                    1 - Buscar libro por título 
                    2 - Buscar libros registrados
                    3 - Listar autores registrados
                    4 - Listar autores vivos en un determinado año
                    5 - Listar libros por idioma
                    0 - Salir
                    Elija una opción:\t
                    """;
            System.out.println(menu);

            try {
                opcion = Integer.parseInt(teclado.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Por favor, ingrese un número válido.");
                continue;
            }

            switch (opcion) {
                case 1 -> buscarPorNombreDelLibro();
                case 2 -> buscarLibrosRegistrados();
                case 3 -> listarAutoresRegistrados();
                case 4 -> listarAutoresVivosEnUnDeterminadoAño();
                case 5 -> listarLibrosPorIdioma();
                case 0 -> System.out.println("Cerrando la aplicación...");
                default -> System.out.println("Opción inválida");
            }
        }
    }

    private void buscarPorNombreDelLibro() {
        System.out.print("\nIngrese el título del libro: ");
        String titulo = teclado.nextLine().trim();

        // Encabezado estilizado
        System.out.println("\n══════════════════════════════════════");
        System.out.println("        RESULTADOS DE BÚSQUEDA        ");
        System.out.println("══════════════════════════════════════");

        List<LibroDTO> libros = libroService.buscarPorTitulo(titulo);

        if (!libros.isEmpty()) {
            System.out.println("\n🔍 Libros encontrados en la base de datos:");
            libros.forEach(this::mostrarLibroDetallado);
        } else {
            System.out.println("\n⚠️ No se encontró en la base de datos. Buscando en API...");
            List<LibroDTO> librosAPI = libroService.buscarYGuardarDesdeAPI(titulo);

            if (!librosAPI.isEmpty()) {
                System.out.println("\n✨ Nuevos libros encontrados en API:");
                librosAPI.forEach(this::mostrarLibroDetallado);
            } else {
                System.out.println("\n❌ No se encontraron resultados para: '" + titulo + "'");
            }
        }
        System.out.println("══════════════════════════════════════\n");
    }

    //Metodo auxiliar para mostrar libros (usado en todas las opciones)
    private void mostrarLibroDetallado(LibroDTO libro) {
        System.out.println("\n▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬");
        System.out.println(String.format("%-15s: %s", "Título",
                Optional.ofNullable(libro.getTitulo()).orElse("Desconocido")));
        System.out.println(String.format("%-15s: %s", "Idioma",
                Optional.ofNullable(libro.getIdioma()).orElse("No especificado")));
        System.out.println(String.format("%-15s: %,d", "Descargas",
                Optional.ofNullable(libro.getNumeroDescargas()).orElse(0)));

        Optional.ofNullable(libro.getAutor()).ifPresentOrElse(
                autor -> {
                    System.out.println(String.format("%-15s: %s", "Autor", autor.getNombre()));
                    System.out.println(String.format("%-15s: %s", "Nacionalidad",
                            Optional.ofNullable(autor.getNacionalidad()).orElse("Desconocida")));
                    System.out.println(String.format("%-15s: %s", "Nacimiento",
                            Optional.ofNullable(autor.getFechaNacimiento())
                                    .map(y -> y + " d.C.").orElse("Desconocido")));
                    System.out.println(String.format("%-15s: %s", "Fallecimiento",
                            Optional.ofNullable(autor.getFechaFallecimiento())
                                    .map(y -> y + " d.C.")
                                    .orElse(autor.getFechaNacimiento() != null ? "¿Vivo?" : "Desconocido")));
                },
                () -> System.out.println(String.format("%-15s: %s", "Autor", "No registrado"))
        );
        System.out.println("▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬");
    }

    private void buscarLibrosRegistrados() {
        System.out.println("\n══════════════════════════════════════");
        System.out.println("       TODOS LOS LIBROS REGISTRADOS    ");
        System.out.println("══════════════════════════════════════");

        List<LibroDTO> libros = libroService.listarTodos();

        if (libros.isEmpty()) {
            System.out.println("\n📭 No hay libros registrados en la base de datos");
        } else {
            System.out.println("\n📚 Total de libros: " + libros.size());
            libros.forEach(this::mostrarLibroDetallado);
        }
        System.out.println("══════════════════════════════════════\n");
    }

    private void listarAutoresRegistrados() {
        System.out.println("\n══════════════════════════════════════");
        System.out.println("         AUTORES REGISTRADOS          ");
        System.out.println("══════════════════════════════════════");

        List<AutorDTO> autores = autorService.listarTodos();

        if (autores.isEmpty()) {
            System.out.println("\n📭 No hay autores registrados");
        } else {
            System.out.println("\n👥 Total de autores: " + autores.size());
            autores.forEach(autor -> {
                System.out.println("\n▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬");
                System.out.println(String.format("%-15s: %s", "Nombre", autor.getNombre()));
                System.out.println(String.format("%-15s: %s", "Nacionalidad",
                        Optional.ofNullable(autor.getNacionalidad()).orElse("Desconocida")));
                System.out.println(String.format("%-15s: %s", "Nacimiento",
                        Optional.ofNullable(autor.getFechaNacimiento())
                                .map(y -> y + " d.C.").orElse("Desconocido")));
                System.out.println(String.format("%-15s: %s", "Fallecimiento",
                        Optional.ofNullable(autor.getFechaFallecimiento())
                                .map(y -> y + " d.C.")
                                .orElse(autor.getFechaNacimiento() != null ? "¿Vivo?" : "Desconocido")));
                System.out.println("▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬");
            });
        }
        System.out.println("══════════════════════════════════════\n");
    }

    private void listarAutoresVivosEnUnDeterminadoAño() {
        System.out.print("\nIngrese el año a consultar: ");
        try {
            int anio = Integer.parseInt(teclado.nextLine());

            System.out.println("\n══════════════════════════════════════");
            System.out.println("   AUTORES VIVOS EN EL AÑO " + anio + "   ");
            System.out.println("══════════════════════════════════════");

            List<AutorDTO> autores = autorService.listarAutoresVivosEn(anio);

            if (autores.isEmpty()) {
                System.out.println("\n🕰️ No se encontraron autores vivos en " + anio);
            } else {
                System.out.println("\n👥 Autores encontrados: " + autores.size());
                autores.forEach(autor -> {
                    System.out.println("\n▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬");
                    System.out.println(String.format("%-15s: %s", "Nombre", autor.getNombre()));
                    System.out.println(String.format("%-15s: %s", "Edad en " + anio,
                            (autor.getFechaNacimiento() != null ?
                                    (anio - autor.getFechaNacimiento()) + " años" : "Desconocida")));
                    System.out.println("▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬▬");
                });
            }
        } catch (NumberFormatException e) {
            System.out.println("\n❌ Error: Ingrese un año válido");
        }
        System.out.println("══════════════════════════════════════\n");
    }

    private void listarLibrosPorIdioma() {
        System.out.println("\nIdiomas disponibles: es, en, fr, pt, etc.");
        System.out.print("Ingrese el código de idioma (2 letras): ");
        String idioma = teclado.nextLine().toLowerCase().trim();

        System.out.println("\n══════════════════════════════════════");
        System.out.println("    LIBROS EN IDIOMA: " + idioma.toUpperCase());
        System.out.println("══════════════════════════════════════");

        List<LibroDTO> libros = libroService.listarPorIdioma(idioma);

        if (libros.isEmpty()) {
            System.out.println("\n🌐 No hay libros en " + idioma.toUpperCase());
        } else {
            System.out.println("\n📚 Total encontrados: " + libros.size());
            libros.forEach(this::mostrarLibroDetallado);
        }
        System.out.println("══════════════════════════════════════\n");
    }
}

