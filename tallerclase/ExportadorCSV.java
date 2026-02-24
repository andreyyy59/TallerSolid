import java.util.List;

public class ExportadorCSV extends Exportador {

    @Override
    public void exportar(List<String> datos) {
        System.out.println("Exportando a CSV...");
        System.out.println(datos);
    }
}