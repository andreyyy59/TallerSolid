import java.util.List;

/**
 * OCP + LSP:
 * Se pueden crear nuevas fuentes sin modificar el sistema.
 */
public abstract class FuenteDatos {

    public void conectar() {
        System.out.println("Conectando...");
    }

    public void desconectar() {
        System.out.println("Desconectando...");
    }

    public abstract List<String> obtenerDatos();
}