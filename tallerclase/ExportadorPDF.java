import java.util.List;

/**
 * Implementación concreta del Strategy.
 */
public class ExportadorPDF extends Exportador {

    @Override
    public void exportar(List<String> datos) {
        System.out.println("Exportando a PDF...");
        System.out.println(datos);
    }
}