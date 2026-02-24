
public class Autenticador {

    public boolean validarCorreo(Correo correo) {
        return correo.validarFormato();
    }

    public boolean validarPassword(Contraseña pass) {
        return pass.esSegura();
    }

    public boolean autenticar(User user, String password) {
        return user.verificarPassword(password);
    }
}