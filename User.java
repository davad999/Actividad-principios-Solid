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

    public boolean verificarPassword(String pass) {
        return contraseña.verificar(pass);
    }

    public void cambiarPassword(String nuevaPass) {
        contraseña.actualizar(nuevaPass);
    }
}