public class Github implements Login {

    public boolean autenticar(User user) {
        System.out.println("Login con Github: " + user.getNombre());
        return true;
    }
}