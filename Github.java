public class Github implements Login {

    public boolean autenticar() {
        System.out.println("Autenticando con Github...");
        return true;
    }

    public void cerrarSesion() {
        System.out.println("Sesión cerrada en Github");
    }

    public String obtenerProveedor() {
        return "Github";
    }
}