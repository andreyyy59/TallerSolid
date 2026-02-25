import java.util.Date;

/**
 * SRP:
 * Registra el historial de exportaciones.
 */
public class HistorialReporte {

    private Date fecha;
    private Usuario usuario;
    private String tipo;

    public HistorialReporte(Usuario usuario, String tipo) {
        this.fecha = new Date();
        this.usuario = usuario;
        this.tipo = tipo;
    }

    public void registrar() {
        System.out.println("Reporte exportado por " + usuario.getNombre()
                + " en formato " + tipo
                + " el " + fecha);
    }
}