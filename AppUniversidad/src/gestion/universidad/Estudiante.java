package gestion.universidad;

public class Estudiante extends Persona {
    private String carrera;

    public Estudiante(String idPersona, String nombre, FechaNacimiento fechaNacimiento, String carrera) {
        super(idPersona, nombre, fechaNacimiento);
        this.carrera = carrera;
    }

    public String getCarrera() {
        return carrera;
    }

    @Override
    public String toString() {
        return super.toString() + ", Carrera: " + carrera;
    }
}
