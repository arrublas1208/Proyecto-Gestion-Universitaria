package gestion.universidad;

public class Administrativo extends Persona {
    private String departamento;

    public Administrativo(String idPersona, String nombre, FechaNacimiento fechaNacimiento, String departamento) {
        super(idPersona, nombre, fechaNacimiento);
        this.departamento = departamento;
    }

    public String getDepartamento() {
        return departamento;
    }

    @Override
    public String toString() {
        return super.toString() + ", Departamento: " + departamento;
    }
}
