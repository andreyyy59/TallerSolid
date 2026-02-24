import java.util.Date;
import java.util.List;

public class Reporte {

    private int id;
    private String nombre;
    private Date fechaCreacion;
    private GeneradorReporte generador;
 
    public Reporte(int id, String nombre) {
        this.id = id;
        this.nombre = nombre;
        this.fechaCreacion = new Date();
        this.generador = new GeneradorReporte();
    }

    public void generarYExportar(Usuario usuario,
                                 FuenteDatos fuente,
                                 List<Filtro> filtros,
                                 Exportador exportador,
                                 String tipo) {

        if (!usuario.getRol().tienePermiso("EXPORTAR_REPORTE")) {
            System.out.println("No tiene permiso.");
            return;
        }

        List<String> datos = generador.generarReporte(fuente, filtros);
        exportador.exportar(datos);

        HistorialReporte historial = new HistorialReporte(usuario, tipo);
        historial.registrar();
    }
}