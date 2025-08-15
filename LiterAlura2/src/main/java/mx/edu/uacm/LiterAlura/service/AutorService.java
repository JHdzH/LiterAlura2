package mx.edu.uacm.LiterAlura.service;

import mx.edu.uacm.LiterAlura.dto.AutorDTO;
import mx.edu.uacm.LiterAlura.model.Autor;
import mx.edu.uacm.LiterAlura.repository.AutorRepository;
import mx.edu.uacm.LiterAlura.service.mapper.AutorMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class AutorService {

    private final AutorRepository autorRepository;
    private AutorMapper autorMapper; // Inyectamos el mapper

    public AutorService(AutorRepository autorRepository, AutorMapper autorMapper) {
        this.autorRepository = autorRepository;
        this.autorMapper = autorMapper; // Inyección de dependencia
    }

    // ====== Listar todos los autores ======
    public List<AutorDTO> listarTodos() {
        return autorRepository.findAll()
                .stream()
                .map(autorMapper::toDto) // Usamos el mapper
                .collect(Collectors.toList());
    }

    // ====== Listar autores vivos en un año ======
    public List<AutorDTO> listarAutoresVivosEn(int anio) {
        return autorRepository.findAutoresVivosEn(anio)
                .stream()
                .map(autorMapper::toDto)
                .collect(Collectors.toList());
    }

    // ====== Guardar autor ======
    public AutorDTO guardar(AutorDTO dto) {
        Autor autor = autorMapper.toEntity(dto); // Conversión con mapper
        Autor guardado = autorRepository.save(autor);
        return autorMapper.toDto(guardado);
    }

    // ====== Buscar autor por nombre ======
    public AutorDTO buscarPorNombre(String nombre) {
        return autorRepository.findByNombreIgnoreCase(nombre)
                .map(autorMapper::toDto)
                .orElse(null);
    }
}

