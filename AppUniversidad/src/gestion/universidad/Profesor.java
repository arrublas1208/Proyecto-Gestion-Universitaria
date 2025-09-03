package gestion.universidad;

import java.util.HashSet;
import java.util.Set;

public class Profesor extends Persona {
    private Set<String> asignaturas;

    public Profesor(String idPersona, String nombre, FechaNacimiento fechaNacimiento) {
        super(idPersona, nombre, fechaNacimiento);
        this.asignaturas = new HashSet<>();
    }

    public void agregarAsignatura(String asignatura) {
        asignaturas.add(asignatura); // HashSet evita duplicados
    }

    public Set<String> getAsignaturas() {
        return asignaturas;
    }

    @Override
    public String toString() {
        return super.toString() + ", Asignaturas: " + asignaturas;
    }
}
