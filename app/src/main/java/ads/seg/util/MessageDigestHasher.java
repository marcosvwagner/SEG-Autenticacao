package ads.seg.util;

public class MessageDigestHasher  implements PasswordHasher{

    private final byte[] salt;
    private final String algorithm = "SHA-256";

    public MessageDigestHasher(byte[] salt) {

        this.salt = salt;
    }

    @Override
    public byte[] hash(char[] password) {
        try {
            return PasswordHashing.hashPasswordWithMessageDigest(password, salt, algorithm);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public boolean verify(char[] password, byte[] hashedPassword) {
        try {
            return PasswordHashing.verifyPasswordWithMessageDigest(password, salt, algorithm, hashedPassword);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
