public class ReporteExcel implements GeneradorReporte{
    @Override
    public byte[] generar(Object datos) {
        // Lógica para crear un archivo .xlsx
        System.out.println("Generando reporte en Excel...");
        return new byte[20]; // Simulación de bytes de Excel
    }
}
