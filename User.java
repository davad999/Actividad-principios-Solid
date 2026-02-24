public class User {

    private String nombre;
    private Correo correo;
    private Contraseña contraseña;

    public User(String nombre, Correo correo, Contraseña contraseña) {
        this.nombre = nombre;
        this.correo = correo;
        this.contraseña = contraseña;
    }

    public String getNombre() {
        return nombre;
    }

    public Correo getCorreo() {
        return correo;
    }

    public Contraseña getContraseña() {
        return contraseña;
    }
}