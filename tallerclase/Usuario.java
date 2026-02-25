/**
 * SRP:
 * Representa un usuario.
 * 
 * DIP:
 * Depende de Rol y no gestiona permisos directamente.
 */
public class Usuario {

    private int id;
    private String nombre;
    private String email;
    private Rol rol;

    public Usuario(int id, String nombre, String email, Rol rol) {
        this.id = id;
        this.nombre = nombre;
        this.email = email;
        this.rol = rol;
    }

    public boolean puede(String permiso) {
        return rol.tienePermiso(permiso);
    }

    public String getNombre() {
        return nombre;
    }
}