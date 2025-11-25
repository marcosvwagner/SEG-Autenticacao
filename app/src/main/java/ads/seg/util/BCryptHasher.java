package ads.seg.util;

public class BCryptHasher implements PasswordHasher{


    @Override
    public byte[] hash(char[] password) {
        return PasswordHashing.hashPasswordWithBCrypt(password);
    }

    @Override
    public boolean verify(char[] password, byte[] hashedPassword) {
        return PasswordHashing.verifyPasswordWithBCrypt(password, hashedPassword);
    }
}
