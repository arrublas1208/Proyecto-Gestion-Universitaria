package gestion.universidad;

public abstract class Persona {
    private String idPersona; // Identificador único
    private String nombre;
    private FechaNacimiento fechaNacimiento;

    public Persona(String idPersona, String nombre, FechaNacimiento fechaNacimiento) {
        this.idPersona = idPersona;
        this.nombre = nombre;
        this.fechaNacimiento = fechaNacimiento;
    }

    public String getIdPersona() {
        return idPersona;
    }

    public String getNombre() {
        return nombre;
    }

    public FechaNacimiento getFechaNacimiento() {
        return fechaNacimiento;
    }

    @Override
    public String toString() {
        return "ID: " + idPersona + ", Nombre: " + nombre + ", Fecha Nac: " + fechaNacimiento;
    }
}
