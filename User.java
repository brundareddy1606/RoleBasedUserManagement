package model;

public class User {

    private String username;
    private String salt;
    private String passwordHash;
    private Role role;

    public User(String username, String salt,
            String passwordHash, Role role) {

        this.username = username;
        this.salt = salt;
        this.passwordHash = passwordHash;
        this.role = role;
    }

    public String getUsername() {
        return username;
    }

    public String getSalt() {
        return salt;
    }

    public String getPasswordHash() {
        return passwordHash;
    }

    public Role getRole() {
        return role;
    }
}