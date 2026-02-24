public class Google implements Login {

    public boolean autenticar(User user) {
        System.out.println("Login con Google: " + user.getNombre());
        return true;
    }
}