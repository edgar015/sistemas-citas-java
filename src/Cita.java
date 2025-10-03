import java.time.LocalDateTime;

public class Cita {
    // Atributos
    private int idCita;
    private Doctor doctor; // Objeto de la clase Doctor
    private Paciente paciente; // Objeto de la clase Paciente
    private LocalDateTime fecha;
    private String motivo;

    // Constructor
    public Cita(int idCita, Doctor doctor, Paciente paciente, LocalDateTime fecha, String motivo) {
        this.idCita = idCita;
        this.doctor = doctor;
        this.paciente = paciente;
        this.fecha = fecha;
        this.motivo = motivo;
    }

    // Método para mostrar los detalles de la cita
    public void mostrarDetallesCita() {
        System.out.println("\n--- DETALLES DE LA CITA ---");
        System.out.println("ID Cita: " + idCita);
        System.out.println("Fecha y Hora: " + fecha);
        System.out.println("Motivo: " + motivo);
        System.out.println("Doctor: " + doctor.getNombre() + " (" + doctor.getEspecialidad() + ")");
        System.out.println("Paciente: " + paciente.getNombre());
    }

    // Getters y Setters
    public int getIdCita() {
        return idCita;
    }

    public void setIdCita(int idCita) {
        this.idCita = idCita;
    }

    public Doctor getDoctor() {
        return doctor;
    }

    public void setDoctor(Doctor doctor) {
        this.doctor = doctor;
    }

    public Paciente getPaciente() {
        return paciente;
    }

    public void setPaciente(Paciente paciente) {
        this.paciente = paciente;
    }

    public LocalDateTime getFecha() {
        return fecha;
    }

    public void setFecha(LocalDateTime fecha) {
        this.fecha = fecha;
    }

    public String getMotivo() {
        return motivo;
    }

    public void setMotivo(String motivo) {
        this.motivo = motivo;
    }
}