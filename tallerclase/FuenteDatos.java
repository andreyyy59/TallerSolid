import java.util.List;
import java.util.Arrays;

class FuenteDatos {
    private String tipo;
    private String conexion;

    public FuenteDatos(String tipo, String conexion) {
        this.tipo = tipo;
        this.conexion = conexion;
    }

    public List<String> obtenerDatos() {
        System.out.println("Obteniendo datos desde " + tipo);
        return Arrays.asList("Dato1", "Dato2", "Dato3");
    }
}