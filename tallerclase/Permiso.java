/**
 * SRP:
 * Solo representa un permiso del sistema.
 */
public class Permiso {

    private int id;
    private String nombre;
    private String descripcion;

    public Permiso(int id, String nombre, String descripcion) {
        this.id = id;
        this.nombre = nombre;
        this.descripcion = descripcion;
    }

    public String getNombre() {
        return nombre;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Permiso)) return false;
        Permiso other = (Permiso) obj;
        return this.nombre.equals(other.nombre);
    }

    @Override
    public int hashCode() {
        return nombre.hashCode();
    }
}