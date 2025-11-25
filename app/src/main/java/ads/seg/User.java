package ads.seg;

public class User {
    private String username;
    private byte[] password;
    private byte[] salt;

    public User(String username, byte[] password) {
        this.username = username;
        this.password = password;
    }

    public User(String username, byte[] password, byte[] salt) {
        this.username = username;
        this.password = password;
        this.salt = salt;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public byte[] getPassword() {
        return password;
    }

    public void setPassword(byte[] password) {
        this.password = password;
    }
}
