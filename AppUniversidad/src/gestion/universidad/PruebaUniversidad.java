package gestion.universidad;

import java.util.InputMismatchException;
import java.util.Scanner;
import java.util.Collection;

public class PruebaUniversidad {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("=== SISTEMA DE GESTIÓN UNIVERSITARIA ===\n");

        System.out.print("Ingrese el nombre de la universidad: ");
        String nombreUniversidad = scanner.nextLine();
        Universidad miUniversidad = new Universidad(nombreUniversidad);
        System.out.println("Universidad '" + miUniversidad.getNombre() + "' creada con éxito.\n");

        boolean salir = false;
        while (!salir) {
            mostrarMenu();
            try {
                int opcion = scanner.nextInt();
                scanner.nextLine();

                switch (opcion) {
                    case 1 -> agregarNuevoParticipante(scanner, miUniversidad, 1);
                    case 2 -> agregarNuevoParticipante(scanner, miUniversidad, 2);
                    case 3 -> agregarNuevoParticipante(scanner, miUniversidad, 3);
                    case 4 -> registrarActividad(scanner, miUniversidad);
                    case 5 -> miUniversidad.mostrarParticipantes();
                    case 6 -> miUniversidad.mostrarActividades();
                    case 0 -> salir = true;
                    default -> System.out.println(">> Error: Opción no válida.");
                }
            } catch (InputMismatchException e) {
                System.out.println(">> Error: Debe ingresar un número.");
                scanner.nextLine();
            }
            System.out.println();
        }

        System.out.println("\n=== FIN DEL PROGRAMA ===");
        scanner.close();
    }

    private static void mostrarMenu() {
        System.out.println("--- MENÚ DE GESTIÓN ---");
        System.out.println("1. Agregar Estudiante");
        System.out.println("2. Agregar Profesor");
        System.out.println("3. Agregar Administrativo");
        System.out.println("4. Registrar Actividad");
        System.out.println("5. Mostrar Participantes");
        System.out.println("6. Mostrar Actividades");
        System.out.println("0. Salir");
        System.out.print("Seleccione una opción: ");
    }

    private static void agregarNuevoParticipante(Scanner scanner, Universidad universidad, int rol) {
        String tipo = switch (rol) {
            case 1 -> "Estudiante";
            case 2 -> "Profesor";
            case 3 -> "Administrativo";
            default -> "";
        };

        System.out.println("\n--- Agregar Nuevo " + tipo + " ---");
        System.out.print("ID único: ");
        String id = scanner.nextLine();

        System.out.print("Nombre: ");
        String nombre = scanner.nextLine();

        System.out.println("Fecha de Nacimiento:");
        System.out.print("Día: ");
        int dia = scanner.nextInt();
        System.out.print("Mes: ");
        int mes = scanner.nextInt();
        System.out.print("Año: ");
        int anio = scanner.nextInt();
        scanner.nextLine();
        FechaNacimiento fechaNacimiento = new FechaNacimiento(dia, mes, anio);

        Persona nuevaPersona = null;
        switch (rol) {
            case 1 -> {
                System.out.print("Carrera: ");
                String carrera = scanner.nextLine();
                nuevaPersona = new Estudiante(id, nombre, fechaNacimiento, carrera);
            }
            case 2 -> nuevaPersona = new Profesor(id, nombre, fechaNacimiento);
            case 3 -> {
                System.out.print("Departamento: ");
                String departamento = scanner.nextLine();
                nuevaPersona = new Administrativo(id, nombre, fechaNacimiento, departamento);
            }
        }

        if (nuevaPersona != null) {
            universidad.agregarParticipante(nuevaPersona);
            System.out.println(tipo + " agregado con éxito.");
        }
    }

    private static void registrarActividad(Scanner scanner, Universidad universidad) {
        System.out.println("\n--- Registrar Nueva Actividad ---");
        Collection<Persona> participantes = universidad.getParticipantes();

        if (participantes.isEmpty()) {
            System.out.println(">> No hay participantes registrados.");
            return;
        }

        System.out.println("Lista de participantes:");
        for (Persona p : participantes) {
            System.out.println("- ID: " + p.getIdPersona() + " | " + p.getNombre()
                    + " (" + p.getClass().getSimpleName() + ")");
        }

        System.out.print("Ingrese el ID del participante: ");
        String idBuscado = scanner.nextLine();
        Persona participante = universidad.buscarParticipante(idBuscado);

        if (participante == null) {
            System.out.println(">> Error: No se encontró un participante con ese ID.");
            return;
        }

        System.out.print("Ingrese la descripción de la actividad: ");
        String descripcion = scanner.nextLine();

        Actividad nuevaActividad = new Actividad(descripcion, participante);
        universidad.registrarActividad(nuevaActividad);
        System.out.println("Actividad registrada con éxito.");
    }
}
