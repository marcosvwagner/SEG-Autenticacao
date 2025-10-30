package ads.seg.exception;

public class UserNotFoundException extends RuntimeException {
    public UserNotFoundException(String message) {
        super("User: " + message + "not found");
    }
}
