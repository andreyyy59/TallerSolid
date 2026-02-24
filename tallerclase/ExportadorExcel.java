import java.util.List;

public class ExportadorExcel extends Exportador {

    @Override
    public void exportar(List<String> datos) {
        System.out.println("Exportando a Excel...");
        System.out.println(datos);
    }
}