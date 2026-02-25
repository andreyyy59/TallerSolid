import java.util.List;

/**
 * PATRÓN STRATEGY
 * 
 * OCP:
 * Se pueden agregar nuevos formatos sin modificar Reporte.
 */
public abstract class Exportador {

    public abstract void exportar(List<String> datos);
}