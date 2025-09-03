package gestion.universidad;

public class Actividad {
    private String descripcion;
    private Persona participante;

    public Actividad(String descripcion, Persona participante) {
        this.descripcion = descripcion;
        this.participante = participante;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public Persona getParticipante() {
        return participante;
    }

    @Override
    public String toString() {
        return "Actividad: " + descripcion + " | Participante: " + participante.getNombre();
    }
}
