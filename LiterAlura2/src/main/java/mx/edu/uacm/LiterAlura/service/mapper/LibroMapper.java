package mx.edu.uacm.LiterAlura.service.mapper;

import mx.edu.uacm.LiterAlura.dto.LibroDTO;
import mx.edu.uacm.LiterAlura.model.Libro;
import org.springframework.stereotype.Component;

@Component
public class LibroMapper {

    private final AutorMapper autorMapper;

    // Inyectamos AutorMapper para manejar la relación
    public LibroMapper(AutorMapper autorMapper) {
        this.autorMapper = autorMapper;
    }

    // Convierte LibroDTO -> Libro (para guardar en BD)
    public Libro toEntity(LibroDTO dto) {
        Libro libro = new Libro();
        libro.setId(dto.getId());
        libro.setTitulo(dto.getTitulo());
        libro.setIdioma(dto.getIdioma());
        libro.setNumeroDescargas(dto.getNumeroDescargas());

        // Convertir AutorDTO a Autor
        if (dto.getAutor() != null) {
            libro.setAutor(autorMapper.toEntity(dto.getAutor()));
        }
        return libro;
    }

    // Convierte Libro -> LibroDTO (para enviar a la API/UI)
    public LibroDTO toDto(Libro entity) {
        return new LibroDTO(
                entity.getId(),
                entity.getTitulo(),
                entity.getIdioma(),
                entity.getNumeroDescargas(),
                entity.getAutor() != null ? autorMapper.toDto(entity.getAutor()) : null
        );
    }
}
