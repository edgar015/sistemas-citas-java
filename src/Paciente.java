public class Paciente extends Usuario {
    // Atributos específicos del Paciente
    private String fechaNacimiento;
    private double peso;
    private String tipoSangre;

    // Constructor que llama al constructor de la clase padre (Usuario)
    public Paciente(String nombre, String email, String fechaNacimiento) {
        super(nombre, email);
        this.fechaNacimiento = fechaNacimiento;
    }

    // Implementación del método abstracto de la clase Usuario
    @Override
    public void mostrarDatosUsuario() {
        System.out.println("--- DATOS DEL PACIENTE ---");
        System.out.println("ID: " + getId());
        System.out.println("Nombre: " + getNombre());
        System.out.println("Fecha Nacimiento: " + fechaNacimiento);
        // Podrías añadir más datos aquí
    }

    // Getters y Setters específicos
    public String getFechaNacimiento() {
        return fechaNacimiento;
    }

    public void setFechaNacimiento(String fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }

    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
        this.peso = peso;
    }

    public String getTipoSangre() {
        return tipoSangre;
    }

    public void setTipoSangre(String tipoSangre) {
        this.tipoSangre = tipoSangre;
    }
}