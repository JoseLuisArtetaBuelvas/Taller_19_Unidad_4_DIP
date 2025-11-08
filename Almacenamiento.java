public interface Almacenamiento {
    void guardar(String nombreArchivo, byte[] datos);
    byte[] recuperar(String nombreArchivo);
}
