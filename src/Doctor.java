public class Doctor extends Usuario {
    // Atributos específicos del Doctor
    private String especialidad;
    // Otros atributos de horario o disponibilidad (opcionalmente)

    // Constructor que llama al constructor de la clase padre (Usuario)
    public Doctor(String nombre, String email, String especialidad) {
        super(nombre, email);
        this.especialidad = especialidad;
    }

    // Implementación del método abstracto de la clase Usuario
    @Override
    public void mostrarDatosUsuario() {
        System.out.println("--- DATOS DEL DOCTOR ---");
        System.out.println("ID: " + getId());
        System.out.println("Nombre: " + getNombre());
        System.out.println("Especialidad: " + especialidad);
        // Podrías añadir más datos aquí
    }

    // Getters y Setters específicos
    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }
}