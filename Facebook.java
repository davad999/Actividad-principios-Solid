public class Facebook implements Login {

    public boolean autenticar(User user) {
        System.out.println("Login con Facebook: " + user.getNombre());
        return true;
    }
}