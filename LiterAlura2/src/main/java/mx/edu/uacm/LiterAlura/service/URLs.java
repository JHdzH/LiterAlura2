package mx.edu.uacm.LiterAlura.service;

import org.springframework.stereotype.Component;

@Component  // <-- Anotación clave para que Spring lo gestione
public class URLs {
    private static final String URL_BASE = "https://gutendex.com/books/";  // Cambiado a https

    public String todosLosDatos() {
        return URL_BASE;
    }

    public String datosPorTituloLibro(String tituloLibro) {
        return URL_BASE + "?search=" + tituloLibro.replace(" ", "+");
    }
}

