package ads.seg.util;

public class PBKDF2Hasher implements PasswordHasher{

    private final String algorithm = "PBKDF2WithHmacSHA256";
    private final int iterations = 65536;
    private final int keyLength = 256;
    private final byte[] salt;

    public PBKDF2Hasher(byte[] salt){
        this.salt = salt;

    }
    @Override
    public byte[] hash(char[] password) {
        try {
            return PasswordHashing.hashPasswordWithPBKDF2(password, salt, algorithm, iterations, keyLength);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }    }

    @Override
    public boolean verify(char[] password, byte[] hashedPassword) {
        try {
            return PasswordHashing.verifyPasswordWithPBKDF2(password, salt, algorithm, iterations, keyLength, hashedPassword);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
