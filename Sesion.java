public class Sesion {

    private User usuario;
    private boolean activa;

    public Sesion(User usuario) {
        this.usuario = usuario;
        this.activa = false;
    }

    public void iniciarSesion() {
        activa = true;
    }

    public void cerrarSesion() {
        activa = false;
    }

    public boolean estaActiva() {
        return activa;
    }
}