class Usuario {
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

    public Rol getRol() {
        return rol;
    }

    public String getNombre() {
        return nombre;
    }
}