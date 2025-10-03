public class Administrador implements IAutenticable {

    // Atributos
    private String nombreUsuario;
    private String password; // En un sistema real, no se guarda el password en texto plano.

    public Administrador(String nombreUsuario, String password) {
        this.nombreUsuario = nombreUsuario;
        this.password = password;
    }

    // Implementación del método de la interfaz IAutenticable
    @Override
    public boolean login(String usuario, String password) {
        if (this.nombreUsuario.equals(usuario) && this.password.equals(password)) {
            System.out.println("Login de Administrador exitoso.");
            return true;
        } else {
            System.out.println("Credenciales de Administrador incorrectas.");
            return false;
        }
    }

    // Getters y Setters
    public String getNombreUsuario() {
        return nombreUsuario;
    }

    public void setNombreUsuario(String nombreUsuario) {
        this.nombreUsuario = nombreUsuario;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}