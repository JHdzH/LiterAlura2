package mx.edu.uacm.LiterAlura.dto;

public class LibroDTO {
    private Long id;
    private String titulo;
    private String idioma;
    private Integer numeroDescargas;
    private AutorDTO autor;

    public LibroDTO() {}

    public LibroDTO(Long id, String titulo, String idioma, Integer numeroDescargas, AutorDTO autor) {
        this.id = id;
        this.titulo = titulo;
        this.idioma = idioma;
        this.numeroDescargas = numeroDescargas;
        this.autor = autor;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public String getIdioma() { return idioma; }
    public void setIdioma(String idioma) { this.idioma = idioma; }

    public Integer getNumeroDescargas() { return numeroDescargas; }
    public void setNumeroDescargas(Integer numeroDescargas) { this.numeroDescargas = numeroDescargas; }

    public AutorDTO getAutor() { return autor; }
    public void setAutor(AutorDTO autor) { this.autor = autor; }

    @Override
    public String toString() {
        return "LibroDTO{" +
                "id=" + id +
                ", titulo='" + titulo + '\'' +
                ", idioma='" + idioma + '\'' +
                ", numeroDescargas=" + numeroDescargas +
                ", autor=" + (autor != null ? autor.getNombre() : "-") +
                '}';
    }
}

