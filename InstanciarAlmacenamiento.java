public class InstanciarAlmacenamiento {
    public static void main(String[] args) {
        // Si la app usa almacenamiento en la nube:
        Almacenamiento servicioNube = new AlmacenamientoNube();
        GestorArchivos gestorNube = new GestorArchivos(servicioNube);
        gestorNube.subirArchivo("documento.pdf", new byte[0]);

        // Si queremos probar localmente (testing) o cambiar de proveedor:
        Almacenamiento servicioLocal = new AlmacenamientoLocal();
        GestorArchivos gestorLocal = new GestorArchivos(servicioLocal);
        gestorLocal.subirArchivo("test.txt", new byte[0]);
    }
}
