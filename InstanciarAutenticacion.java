//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class InstanciarAutenticacion {
    public static void main(String[] args) {
        // Para usar autenticación local:
        ServicioAutenticacion authLocal = new AutenticacionLocal();
        GestorAutenticacion gestorLocal = new GestorAutenticacion(authLocal);
        gestorLocal.iniciarSesion("user_local", "pass");

        // Para cambiar a OAuth, solo cambias esta línea:
        ServicioAutenticacion authOAuth = new AutenticacionOAuth();
        GestorAutenticacion gestorOAuth = new GestorAutenticacion(authOAuth);
        gestorOAuth.iniciarSesion("user_oauth", "token");
    }
}