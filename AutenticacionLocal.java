public class AutenticacionLocal implements ServicioAutenticacion{
    @Override
    public boolean autenticar(String usuario, String contrasena) {
        System.out.println("Autenticando (Local): " + usuario);
        return true;
    }
}
