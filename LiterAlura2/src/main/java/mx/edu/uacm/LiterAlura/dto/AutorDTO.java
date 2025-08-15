package mx.edu.uacm.LiterAlura.dto;

public class AutorDTO {
    private Long id;
    private String nombre;
    private String nacionalidad;
    private Integer fechaNacimiento;     // puede ser null
    private Integer fechaFallecimiento;  // puede ser null

    public AutorDTO() {}

    public AutorDTO(Long id, String nombre, String nacionalidad,
                    Integer fechaNacimiento, Integer fechaFallecimiento) {
        this.id = id;
        this.nombre = nombre;
        this.nacionalidad = nacionalidad;
        this.fechaNacimiento = fechaNacimiento;
        this.fechaFallecimiento = fechaFallecimiento;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getNacionalidad() { return nacionalidad; }
    public void setNacionalidad(String nacionalidad) { this.nacionalidad = nacionalidad; }

    public Integer getFechaNacimiento() { return fechaNacimiento; }
    public void setFechaNacimiento(Integer fechaNacimiento) { this.fechaNacimiento = fechaNacimiento; }

    public Integer getFechaFallecimiento() { return fechaFallecimiento; }
    public void setFechaFallecimiento(Integer fechaFallecimiento) { this.fechaFallecimiento = fechaFallecimiento; }

    @Override
    public String toString() {
        return String.format("%s (%s) - Nacido: %s, Fallecido: %s",
                nombre,
                nacionalidad != null ? nacionalidad : "-",
                fechaNacimiento != null ? fechaNacimiento : "-",
                (fechaFallecimiento != null ? fechaFallecimiento : "Vivo"));
    }
}


