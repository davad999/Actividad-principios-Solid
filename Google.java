public class Google implements Login {

    public boolean autenticar() {
        System.out.println("Autenticando con Google...");
        return true;
    }

    public void cerrarSesion() {
        System.out.println("Sesión cerrada en Google");
    }

    public String obtenerProveedor() {
        return "Google";
    }
}