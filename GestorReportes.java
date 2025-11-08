public class GestorReportes {
    // Depende de la ABSTRACCIÓN
    private final GeneradorReporte generador;

    // La dependencia es "inyectada"
    public GestorReportes(GeneradorReporte generador) {
        this.generador = generador;
    }

    public void crearReporteDeVentas(Object datosVentas) {
        System.out.println("1. Recopilando datos de ventas...");
        System.out.println("2. Solicitando generación de reporte...");
        byte[] reporte = generador.generar(datosVentas);
        System.out.println("3. Reporte generado (" + reporte.length + " bytes). Enviando por email...");
    }
}
