public class AlmacenamientoLocal implements Almacenamiento {
    @Override
    public void guardar(String nombreArchivo, byte[] datos) {
        // Lógica para guardar en el disco duro local
        System.out.println("Guardando " + nombreArchivo + " en local.");
    }

    @Override
    public byte[] recuperar(String nombreArchivo) {
        // Lógica para leer del disco duro local
        System.out.println("Recuperando " + nombreArchivo + " de local.");
        return null; // Simulación
    }
}


