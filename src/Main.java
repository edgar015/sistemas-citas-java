import java.time.LocalDateTime;
import java.util.Scanner;

public class Main {

    // Atributos estáticos para toda la aplicación
    private static GestorCitas gestor = new GestorCitas();
    private static Scanner scanner = new Scanner(System.in);
    private static Administrador admin = new Administrador("sysadmin", "password123");

    public static void main(String[] args) {

        // Cargar datos iniciales
        inicializarDatos();

        System.out.println("--- BIENVENIDO AL SISTEMA DE CITAS MÉDICAS ---");

        int opcion;

        do {
            mostrarMenuPrincipal();
            try {
                opcion = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                opcion = 0;
            }

            switch (opcion) {
                case 1:
                    // Listar todas las citas
                    gestor.listarCitas();
                    break;
                case 2:
                    // Agendar nueva cita
                    agendarNuevaCita();
                    break;
                case 3:
                    // Listar Doctores y Pacientes (Submenú)
                    mostrarSubMenuLista();
                    break;
                case 4:
                    System.out.println("Saliendo del sistema. ¡Hasta pronto!");
                    break;
                default:
                    System.out.println("Opción no válida. Por favor, intente de nuevo.");
            }
        } while (opcion != 4);

        scanner.close();
    }

    private static void mostrarMenuPrincipal() {
        System.out.println("\n-------------------------------------");
        System.out.println("Seleccione una opción:");
        System.out.println("1. Listar todas las citas agendadas");
        System.out.println("2. Agendar nueva cita");
        System.out.println("3. Listar Doctores y Pacientes");
        System.out.println("4. Salir");
        System.out.print("Opción: ");
    }

    private static void mostrarSubMenuLista() {
        System.out.println("\n--- LISTAR ---");
        System.out.println("1. Listar Doctores");
        System.out.println("2. Listar Pacientes");
        System.out.print("Opción de listado: ");

        try {
            int subOpcion = Integer.parseInt(scanner.nextLine());
            if (subOpcion == 1) {
                gestor.listarDoctores();
            } else if (subOpcion == 2) {
                gestor.listarPacientes();
            } else {
                System.out.println("Opción de listado no válida.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Entrada inválida.");
        }
    }

    private static void agendarNuevaCita() {

        // PASO 1: Selección de Doctor
        gestor.listarDoctores();
        if (gestor.getDoctores().isEmpty()) {
            System.out.println("No se puede agendar sin doctores registrados.");
            return;
        }

        System.out.print("\nIngrese el ID del Doctor para la cita: ");
        int doctorId;
        try {
            doctorId = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Error: El ID del Doctor debe ser un número.");
            return;
        }

        Doctor doctorSeleccionado = gestor.buscarDoctorPorId(doctorId);
        if (doctorSeleccionado == null) {
            System.out.println("Error: Doctor con ID " + doctorId + " no encontrado.");
            return;
        }

        // PASO 2: Selección de Paciente
        gestor.listarPacientes();
        if (gestor.getPacientes().isEmpty()) {
            System.out.println("No se puede agendar sin pacientes registrados.");
            return;
        }

        System.out.print("Ingrese el ID del Paciente para la cita: ");
        int pacienteId;
        try {
            pacienteId = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Error: El ID del Paciente debe ser un número.");
            return;
        }

        Paciente pacienteSeleccionado = gestor.buscarPacientePorId(pacienteId);
        if (pacienteSeleccionado == null) {
            System.out.println("Error: Paciente con ID " + pacienteId + " no encontrado.");
            return;
        }

        // PASO 3: Solicitar detalles y crear Cita
        System.out.print("Ingrese el motivo de la cita: ");
        String motivo = scanner.nextLine();

        // Usamos una fecha a futuro simple para la demostración
        LocalDateTime fechaCita = LocalDateTime.now().plusDays(7);

        // Generar un ID simple para la nueva cita
        int nuevaCitaId = gestor.getCitas().size() + 1;

        Cita nuevaCita = new Cita(nuevaCitaId, doctorSeleccionado, pacienteSeleccionado, fechaCita, motivo);
        gestor.agendarCita(nuevaCita);
    }

    // Método de soporte para precargar algunos datos
    private static void inicializarDatos() {
        // Doctores
        Doctor drGomez = new Doctor("Dr. Alejandro Gomez", "alejandro.gomez@clinic.com", "Cardiología");
        drGomez.setId(101);
        gestor.registrarDoctor(drGomez);

        Doctor drLopez = new Doctor("Dra. Sofia Lopez", "sofia.lopez@clinic.com", "Pediatría");
        drLopez.setId(102);
        gestor.registrarDoctor(drLopez);

        // Pacientes
        Paciente pLaura = new Paciente("Laura Martínez", "laura.martinez@mail.com", "1995-05-20");
        pLaura.setId(201);
        gestor.registrarPaciente(pLaura);

        Paciente pCarlos = new Paciente("Carlos Díaz", "carlos.diaz@mail.com", "1988-01-10");
        pCarlos.setId(202);
        gestor.registrarPaciente(pCarlos);

        // Cita inicial de prueba
        LocalDateTime fechaCita = LocalDateTime.of(2025, 11, 15, 10, 30);
        Cita cita1 = new Cita(1, drGomez, pLaura, fechaCita, "Chequeo de rutina");
        gestor.agendarCita(cita1);
    }
}