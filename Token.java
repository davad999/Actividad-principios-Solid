

public class Token {

    private String valor;
    private boolean valido;

    public void generar() {
        valor = "TOKEN123";
        valido = true;
    }

    public boolean esValido() {
        return valido;
    }

    public String getValor() {
        return valor;
    }
}