public class Correo {

    private String direccion;

    public Correo(String direccion) {
        this.direccion = direccion;
    }

    public String getDireccion() {
        return direccion;
    }

    public boolean validarFormato() {
        return direccion.contains("@");
    }

    public void actualizarCorreo(String nuevo) {
        this.direccion = nuevo;
    }
}