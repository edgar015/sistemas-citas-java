import java.util.ArrayList;
import java.util.List;

public class GestorCitas {
    // Listas para almacenar las instancias de nuestras clases
    private List<Doctor> doctores;
    private List<Paciente> pacientes;
    private List<Cita> citas;

    public GestorCitas() {
        // Inicializar las listas vacías
        this.doctores = new ArrayList<>();
        this.pacientes = new ArrayList<>();
        this.citas = new ArrayList<>();
    }

    // --- MÉTODOS DE REGISTRO ---
    public void registrarDoctor(Doctor doctor) {
        doctores.add(doctor);
        System.out.println("Doctor " + doctor.getNombre() + " registrado con éxito.");
    }

    public void registrarPaciente(Paciente paciente) {
        pacientes.add(paciente);
        System.out.println("Paciente " + paciente.getNombre() + " registrado con éxito.");
    }

    public void agendarCita(Cita cita) {
        citas.add(cita);
        System.out.println("Cita agendada para el Dr. " + cita.getDoctor().getNombre() + " y el Paciente " + cita.getPaciente().getNombre());
    }

    // --- MÉTODOS DE BÚSQUEDA POR ID (Solución al error 'cannot find symbol') ---
    public Doctor buscarDoctorPorId(int id) {
        for (Doctor doctor : doctores) {
            if (doctor.getId() == id) {
                return doctor;
            }
        }
        return null;
    }

    public Paciente buscarPacientePorId(int id) {
        for (Paciente paciente : pacientes) {
            if (paciente.getId() == id) {
                return paciente;
            }
        }
        return null;
    }

    // --- MÉTODOS DE LISTADO ---
    public void listarCitas() {
        if (citas.isEmpty()) {
            System.out.println("No hay citas registradas.");
            return;
        }
        System.out.println("\n--- LISTADO DE TODAS LAS CITAS (" + citas.size() + ") ---");
        for (Cita cita : citas) {
            cita.mostrarDetallesCita();
        }
    }

    public void listarDoctores() {
        if (doctores.isEmpty()) {
            System.out.println("No hay doctores registrados en el sistema.");
            return;
        }
        System.out.println("\n--- DOCTORES REGISTRADOS ---");
        for (Doctor doctor : doctores) {
            System.out.println("ID: " + doctor.getId() + " | Nombre: " + doctor.getNombre() + " | Especialidad: " + doctor.getEspecialidad());
        }
    }

    public void listarPacientes() {
        if (pacientes.isEmpty()) {
            System.out.println("No hay pacientes registrados en el sistema.");
            return;
        }
        System.out.println("\n--- PACIENTES REGISTRADOS ---");
        for (Paciente paciente : pacientes) {
            System.out.println("ID: " + paciente.getId() + " | Nombre: " + paciente.getNombre() + " | Nacimiento: " + paciente.getFechaNacimiento());
        }
    }

    // --- GETTERS ---
    public List<Doctor> getDoctores() {
        return doctores;
    }

    public List<Paciente> getPacientes() {
        return pacientes;
    }

    public List<Cita> getCitas() {
        return citas;
    }
}