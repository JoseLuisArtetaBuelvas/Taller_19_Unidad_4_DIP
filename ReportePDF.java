public class ReportePDF implements GeneradorReporte{
    @Override
    public byte[] generar(Object datos) {
        // Lógica para crear un archivo PDF
        System.out.println("Generando reporte en PDF...");
        return new byte[10]; // Simulación de bytes de PDF
    }
}
