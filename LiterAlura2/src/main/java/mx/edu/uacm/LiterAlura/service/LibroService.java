package mx.edu.uacm.LiterAlura.service;

import mx.edu.uacm.LiterAlura.dto.LibroDTO;
import mx.edu.uacm.LiterAlura.model.Libro;
import mx.edu.uacm.LiterAlura.repository.LibroRepository;
import mx.edu.uacm.LiterAlura.service.mapper.AutorMapper;
import mx.edu.uacm.LiterAlura.service.mapper.LibroMapper;
import org.springframework.stereotype.Service;

import java.util.List;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import mx.edu.uacm.LiterAlura.model.Autor;
import mx.edu.uacm.LiterAlura.repository.AutorRepository;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

@Service
public class LibroService {

    private final LibroRepository libroRepository;
    private final AutorRepository autorRepository;
    private final ConsultarAPI consultarAPI;
    private final URLs urls;
    private final ObjectMapper mapper = new ObjectMapper();
    private final LibroMapper libroMapper;
    private final AutorMapper autorMapper;

    public LibroService(LibroRepository libroRepository,
                        AutorRepository autorRepository,
                        LibroMapper libroMapper,
                        AutorMapper autorMapper,
                        ConsultarAPI consultarAPI,
                        URLs urls) {
        this.libroRepository = libroRepository;
        this.autorRepository = autorRepository;
        this.libroMapper = libroMapper;
        this.autorMapper = autorMapper;
        this.consultarAPI = consultarAPI;
        this.urls = urls;
    }

    // ===== Métodos principales =====
    public List<LibroDTO> listarTodos() {
        return libroRepository.findAll()
                .stream()
                .map(libroMapper::toDto)
                .toList();
    }

    public List<LibroDTO> buscarPorTitulo(String titulo) {
        return libroRepository.findByTituloContainingIgnoreCase(titulo)
                .stream()
                .map(libroMapper::toDto)
                .collect(Collectors.toList());
    }

    public List<LibroDTO> listarPorIdioma(String idioma) {
        return libroRepository.findByIdiomaIgnoreCase(idioma)
                .stream()
                .map(libroMapper::toDto)
                .toList();
    }

    // ===== Método de API mejorado =====
    public List<LibroDTO> buscarYGuardarDesdeAPI(String titulo) {
        try {
            String json = consultarAPI.obtenerDatos(urls.datosPorTituloLibro(titulo));
            JsonNode results = mapper.readTree(json).get("results");

            if (results == null || results.isEmpty()) {
                return Collections.emptyList();
            }

            return StreamSupport.stream(results.spliterator(), false)
                    .map(this::procesarLibroDesdeAPI)
                    .filter(Objects::nonNull)
                    .toList();

        } catch (Exception e) {
            throw new RuntimeException("Error al consultar API: " + e.getMessage(), e);
        }
    }

    // ===== Métodos auxiliares =====
    private LibroDTO procesarLibroDesdeAPI(JsonNode book) {
        try {
            String titulo = obtenerValorTexto(book, "title");
            String idioma = obtenerIdioma(book);
            Integer descargas = obtenerDescargas(book);
            Autor autor = procesarAutorDesdeAPI(book);

            if (existeLibroDuplicado(titulo, idioma, autor)) {
                return null;
            }

            Libro libro = new Libro();
            libro.setTitulo(titulo);
            libro.setIdioma(idioma);
            libro.setNumeroDescargas(descargas);
            libro.setAutor(autor);

            return libroMapper.toDto(libroRepository.save(libro));

        } catch (Exception e) {
            System.err.println("Error procesando libro: " + e.getMessage());
            return null;
        }
    }

    private Autor procesarAutorDesdeAPI(JsonNode book) {
        if (!book.has("authors") || book.get("authors").isEmpty()) {
            return null;
        }

        JsonNode authorNode = book.get("authors").get(0);
        String nombre = obtenerValorTexto(authorNode, "name");

        return autorRepository.findByNombreIgnoreCase(nombre)
                .orElseGet(() -> crearNuevoAutor(authorNode));
    }

    private Autor crearNuevoAutor(JsonNode authorNode) {
        Autor autor = new Autor();
        autor.setNombre(obtenerValorTexto(authorNode, "name"));
        autor.setFechaNacimiento(obtenerValorEntero(authorNode, "birth_year"));
        autor.setFechaFallecimiento(obtenerValorEntero(authorNode, "death_year"));
        return autorRepository.save(autor);
    }

    // ===== Métodos de utilidad =====
    private String obtenerValorTexto(JsonNode node, String field) {
        return node.hasNonNull(field) ? node.get(field).asText() : null;
    }

    private Integer obtenerValorEntero(JsonNode node, String field) {
        return node.hasNonNull(field) ? node.get(field).asInt() : null;
    }

    private String obtenerIdioma(JsonNode book) {
        return book.has("languages") && !book.get("languages").isEmpty()
                ? book.get("languages").get(0).asText()
                : null;
    }

    private Integer obtenerDescargas(JsonNode book) {
        return book.hasNonNull("download_count") ? book.get("download_count").asInt() : 0;
    }

    private boolean existeLibroDuplicado(String titulo, String idioma, Autor autor) {
        return libroRepository.findByTituloContainingIgnoreCase(titulo)
                .stream()
                .anyMatch(l -> Objects.equals(l.getIdioma(), idioma) &&
                        (autor == null && l.getAutor() == null) ||
                        (autor != null && l.getAutor() != null &&
                                Objects.equals(l.getAutor().getId(), autor.getId())));
    }
}