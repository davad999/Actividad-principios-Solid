
public class Contraseña {

    private String valor;

    public Contraseña(String valor) {
        this.valor = valor;
    }

    public boolean verificar(String pass) {
        return this.valor.equals(pass);
    }

    public void actualizar(String nuevaPass) {
        this.valor = nuevaPass;
    }

    public boolean esSegura() {
        return valor.length() >= 8;
    }
}