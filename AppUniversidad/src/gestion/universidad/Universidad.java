package gestion.universidad;

import java.util.*;

public class Universidad {
    private String nombre;
    private Map<String, Persona> participantes;
    private List<Actividad> actividades;

    public Universidad(String nombre) {
        this.nombre = nombre;
        this.participantes = new HashMap<>();
        this.actividades = new ArrayList<>();
    }

    public String getNombre() {
        return nombre;
    }

    public void agregarParticipante(Persona p) {
        participantes.put(p.getIdPersona(), p);
    }

    public Persona buscarParticipante(String idPersona) {
        return participantes.get(idPersona);
    }

    public Collection<Persona> getParticipantes() {
        return participantes.values();
    }

    public void registrarActividad(Actividad actividad) {
        actividades.add(actividad);
    }

    public void mostrarParticipantes() {
        if (participantes.isEmpty()) {
            System.out.println(">> No hay participantes registrados.");
            return;
        }
        System.out.println("\n--- Participantes en la universidad ---");
        for (Persona p : participantes.values()) {
            System.out.println(p);
        }
    }

    public void mostrarActividades() {
        if (actividades.isEmpty()) {
            System.out.println(">> No hay actividades registradas.");
            return;
        }
        System.out.println("\n--- Actividades Registradas ---");
        for (Actividad a : actividades) {
            System.out.println(a);
        }
    }
}
