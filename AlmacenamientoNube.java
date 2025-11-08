public class AlmacenamientoNube implements Almacenamiento {
    @Override
    public void guardar(String nombreArchivo, byte[] datos) {
        // Lógica para subir a S3, Azure Blob, etc.
        System.out.println("Guardando " + nombreArchivo + " en la nube.");
    }

    @Override
    public byte[] recuperar(String nombreArchivo) {
        // Lógica para descargar de la nube
        System.out.println("Recuperando " + nombreArchivo + " de la nube.");
        return null; // Simulación
    }
}
