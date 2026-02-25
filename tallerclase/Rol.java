import java.util.*;

/**
 * SRP:
 * Administra permisos.
 * 
 * OCP:
 * Se pueden agregar nuevos permisos sin modificar la clase.
 */
public class Rol {

    private int id;
    private String nombre;
    private Set<Permiso> permisos;

    public Rol(int id, String nombre) {
        this.id = id;
        this.nombre = nombre;
        this.permisos = new HashSet<>();
    }

    public void agregarPermiso(Permiso permiso) {
        permisos.add(permiso);
    }

    public void eliminarPermiso(Permiso permiso) {
        permisos.remove(permiso);
    }

    public boolean tienePermiso(String nombrePermiso) {
        for (Permiso p : permisos) {
            if (p.getNombre().equals(nombrePermiso)) {
                return true;
            }
        }
        return false;
    }
}