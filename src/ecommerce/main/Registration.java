package p1;

interface UserRegistration {
    boolean register(String name, String email, String password);
}

public class Registration implements UserRegistration {

    @Override
    public boolean register(String name, String email, String password) {

        if (isEmpty(name) || isEmpty(email) || isEmpty(password)) {
            return false;
        }

        return isValidEmail(email);
    }
    private boolean isEmpty(String value) {
        return value == null || value.isEmpty();
    }

    private boolean isValidEmail(String email) {
        return email.contains("@");
    }
}
