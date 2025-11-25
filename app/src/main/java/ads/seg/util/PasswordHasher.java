package ads.seg.util;

public interface PasswordHasher {

    byte[] hash(char[] password);

    boolean verify(char[] password, byte[] hashedPassword);

}
