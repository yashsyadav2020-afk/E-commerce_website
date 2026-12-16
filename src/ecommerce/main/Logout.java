package p1;

interface SessionManager {
    boolean logout(boolean loggedIn);
}

public class Logout implements SessionManager {
    @Override
    public boolean logout(boolean loggedIn) {
        return isSessionActive(loggedIn);
    }
    private boolean isSessionActive(boolean loggedIn) {
        return loggedIn;
    }
}
