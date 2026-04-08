package paciente.paciente.models;

public class Paciente {

    private Integer id;
    private String nombre;
    private Integer edad;
    private String diagnostico;
    private Boolean atendido;


    // IMPORTANTE: Boolean (no boolean)

    // Constructor vacío (Spring lo necesita)
    public Paciente() {}

    // Constructor completo
    public Paciente(Integer id, String nombre, Integer edad, String diagnostico, Boolean atendido) {
        this.id = id;
        this.nombre = nombre;
        this.edad = edad;
        this.diagnostico = diagnostico;
        this.atendido = atendido;
    }

    // Getters y Setters

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Integer getEdad() {
        return edad;
    }

    public void setEdad(Integer edad) {
        this.edad = edad;
    }

    public String getDiagnostico() {
        return diagnostico;
    }

    public void setDiagnostico(String diagnostico) {
        this.diagnostico = diagnostico;
    }

    public Boolean getAtendido() {
        return atendido;
    }

    public void setAtendido(Boolean atendido) {
        this.atendido = atendido;
    }

    public Boolean isAtendido() {
        return atendido;
    }
}