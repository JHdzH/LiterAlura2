package mx.edu.uacm.LiterAlura.controller;

import mx.edu.uacm.LiterAlura.dto.LibroDTO;
import mx.edu.uacm.LiterAlura.service.LibroService;
import org.springframework.stereotype.Controller;

import java.util.List;

import org.springframework.ui.Model;

@Controller
public class LibroController {

    private final LibroService libroService;

    public LibroController(LibroService libroService) {
        this.libroService = libroService;
    }

    // Método para mostrar formulario de búsqueda
    public String mostrarFormularioBusqueda(Model model) {
        model.addAttribute("libroDTO", new LibroDTO());
        return "buscarLibro"; // Nombre de la vista Thymeleaf/HTML
    }

    // Procesar búsqueda desde API
    public String buscarYGuardarDesdeAPI(String titulo, Model model) {
        List<LibroDTO> libros = libroService.buscarYGuardarDesdeAPI(titulo);
        model.addAttribute("libros", libros);
        return "resultadosBusqueda";
    }

    // Búsqueda en base de datos
    public String buscarPorTitulo(String titulo, Model model) {
        List<LibroDTO> libros = libroService.buscarPorTitulo(titulo);
        model.addAttribute("libros", libros);
        return "listaLibros";
    }

    // Listar por idioma
    public String listarPorIdioma(String idioma, Model model) {
        List<LibroDTO> libros = libroService.listarPorIdioma(idioma);
        model.addAttribute("libros", libros);
        model.addAttribute("idiomaSeleccionado", idioma);
        return "librosPorIdioma";
    }

    // Listado completo
    public String listarTodos(Model model) {
        List<LibroDTO> libros = libroService.listarTodos();
        model.addAttribute("libros", libros);
        return "listadoLibros";
    }
}