import java.util.*;

/**
 * SRP:
 * Solo genera el reporte.
 * 
 * DIP:
 * Depende de FuenteDatos (abstracción).
 */
public class GenerarReporte {

    public List<String> generar(FuenteDatos fuente, List<Filtro> filtros) {

        fuente.conectar();

        for (Filtro f : filtros) {
            if (f.validar()) {
                System.out.println("Aplicando filtro: " + f.describir());
            }
        }

        List<String> datos = fuente.obtenerDatos();

        fuente.desconectar();

        return datos;
    }
}