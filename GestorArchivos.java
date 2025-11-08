public class GestorArchivos {
    // Depende de la ABSTRACCIÓN
    private final Almacenamiento almacenamiento;

    // La dependencia es "inyectada"
    public GestorArchivos(Almacenamiento almacenamiento) {
        this.almacenamiento = almacenamiento;
    }

    public void subirArchivo(String nombre, byte[] datos) {
        almacenamiento.guardar(nombre, datos);
    }

    public byte[] descargarArchivo(String nombre) {
        return almacenamiento.recuperar(nombre);
    }
}
