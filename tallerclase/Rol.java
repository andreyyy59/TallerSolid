import java.util.ArrayList;
import java.util.List;

public class Rol {

    private int id;
    private String nombre;
    private List<Permiso> permisos;

    public Rol(int id, String nombre) {
        this.id = id;
        this.nombre = nombre;
        this.permisos = new ArrayList<>();
    }

    public void agregarPermiso(Permiso permiso) {
        permisos.add(permiso);
    }

    public List<Permiso> getPermisos() {
        return permisos;
    }

    public String getNombre() {
        return nombre;
    }

    @Override
    public String toString() {
        return "Rol{" +
                "id=" + id +
                ", nombre='" + nombre + '\'' +
                ", permisos=" + permisos +
                '}';
    }
}