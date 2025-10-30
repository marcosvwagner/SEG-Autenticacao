package ads.seg.exception;

public class UserAlreadyExistsException extends RuntimeException {
    public UserAlreadyExistsException(String message) {
        super("User: " + message + " Already exist");
    }
}
