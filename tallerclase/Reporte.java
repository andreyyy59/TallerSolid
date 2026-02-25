import java.util.*;

/**
 * SRP:
 * Orquesta generación y exportación.
 * 
 * DIP:
 * Depende de Exportador (abstracción).
 * 
 * STRATEGY:
 * Permite cambiar el tipo de exportación dinámicamente.
 */
public class Reporte {

    private GenerarReporte generador;
    private Exportador exportador;

    public Reporte() {
        this.generador = new GenerarReporte();
    }

    public void setExportador(Exportador exportador) {
        this.exportador = exportador;
    }

    public void generarYExportar(Usuario usuario,
                                 FuenteDatos fuente,
                                 List<Filtro> filtros) {

        if (!usuario.puede("EXPORTAR_REPORTE")) {
            System.out.println("No tiene permisos.");
            return;
        }

        List<String> datos = generador.generar(fuente, filtros);

        exportador.exportar(datos);

        HistorialReporte historial =
                new HistorialReporte(usuario,
                        exportador.getClass().getSimpleName());

        historial.registrar();
    }
}