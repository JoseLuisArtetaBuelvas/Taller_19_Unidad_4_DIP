public class GestorAutenticacion {
    private final ServicioAutenticacion servicio;

    public GestorAutenticacion(ServicioAutenticacion servicio) {
        this.servicio = servicio;
    }

    public void iniciarSesion(String user, String pass) {
        if (servicio.autenticar(user, pass)) {
            System.out.println("¡Inicio de sesión exitoso!");
        } else {
            System.out.println("Error de credenciales.");
        }
    }
}
