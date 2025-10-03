public interface IAutenticable {
    // Definición del contrato: cualquier clase que use esta interfaz debe tener este método.
    boolean login(String usuario, String password);
}