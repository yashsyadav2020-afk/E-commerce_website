package p1;
 
interface Authenticatable {
    boolean Login(String username, String password);
}
public class login implements Authenticatable {
    private final String validUsername = "admin";
    private final String validPassword = "12345";
    @Override
    public boolean Login(String username, String password) {
        return isValidCredentials(username, password);
    }

    private boolean isValidCredentials(String username, String password) {
        return validUsername.equals(username)
                && validPassword.equals(password);
    }
}
