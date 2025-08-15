package mx.edu.uacm.LiterAlura.service.mapper;

import mx.edu.uacm.LiterAlura.dto.AutorDTO;
import mx.edu.uacm.LiterAlura.model.Autor;
import org.springframework.stereotype.Component;

@Component
public class AutorMapper {

    // Convierte AutorDTO -> Autor (para guardar en BD)
    public Autor toEntity(AutorDTO dto) {
        Autor autor = new Autor();
        autor.setId(dto.getId());
        autor.setNombre(dto.getNombre());
        autor.setNacionalidad(dto.getNacionalidad());
        autor.setFechaNacimiento(dto.getFechaNacimiento());
        autor.setFechaFallecimiento(dto.getFechaFallecimiento());
        return autor;
    }

    // Convierte Autor -> AutorDTO (para enviar a la API/UI)
    public AutorDTO toDto(Autor entity) {
        return new AutorDTO(
                entity.getId(),
                entity.getNombre(),
                entity.getNacionalidad(),
                entity.getFechaNacimiento(),
                entity.getFechaFallecimiento()
        );
    }
}
