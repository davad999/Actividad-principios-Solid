public class Facebook implements Login {

    public boolean autenticar() {
        System.out.println("Autenticando con Facebook...");
        return true;
    }

    public void cerrarSesion() {
        System.out.println("Sesión cerrada en Facebook");
    }

    public String obtenerProveedor() {
        return "Facebook";
    }
}