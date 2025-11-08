public class AutenticacionOAuth implements ServicioAutenticacion{
    @Override
    public boolean autenticar(String usuario, String contrasena) {
        System.out.println("Autenticando (OAuth): " + usuario);
        return true;
    }
}
