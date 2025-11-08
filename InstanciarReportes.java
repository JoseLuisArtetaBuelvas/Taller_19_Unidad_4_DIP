public class InstanciarReportes {
    public static void main(String[] args) {
        Object datos = new Object(); // Simulación de datos

        // Si el usuario pide un PDF:
        GeneradorReporte generadorPdf = new ReportePDF();
        GestorReportes gestorPDF = new GestorReportes(generadorPdf);
        gestorPDF.crearReporteDeVentas(datos);

        // Si el usuario pide un Excel:
        GeneradorReporte generadorExcel = new ReporteExcel();
        GestorReportes gestorExcel = new GestorReportes(generadorExcel);
        gestorExcel.crearReporteDeVentas(datos);
    }
}
