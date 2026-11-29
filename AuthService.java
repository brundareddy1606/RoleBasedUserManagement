package service;

import model.Role;
import model.User;
import repository.UserRepository;
import security.PasswordUtil;

import java.io.IOException;
import java.util.List;

public class AuthService {

    private UserRepository repository;

    public AuthService(UserRepository repository) {
        this.repository = repository;
    }

    public User registerUser(
            String username, String password) throws IOException {

        List<User> users = repository.loadUsers();

        validateUsername(username);
        validateNewPassword(password);
        checkDuplicate(username, users);

        // The first registered account becomes ADMIN.
        // All subsequent public registrations become USER.
        Role role = users.isEmpty() ? Role.ADMIN : Role.USER;

        User user = createUser(username, password, role, users);

        repository.saveUsers(users);

        return user;
    }

    public User createUserByAdmin(
            String username, String password,
            Role role, User currentUser) throws IOException {

        requireAdmin(currentUser);

        List<User> users = repository.loadUsers();

        validateUsername(username);
        validateNewPassword(password);
        checkDuplicate(username, users);

        User user = createUser(username, password, role, users);

        repository.saveUsers(users);

        return user;
    }

    private User createUser(
            String username, String password,
            Role role, List<User> users) {

        String salt = PasswordUtil.generateSalt();

        String hash = PasswordUtil.hashPassword(password, salt);

        User user = new User(username, salt, hash, role);

        users.add(user);

        return user;
    }

    public User login(
            String username, String password) throws IOException {

        List<User> users = repository.loadUsers();

        for (User user : users) {

            if (user.getUsername().equalsIgnoreCase(username)
                    && PasswordUtil.verifyPassword(
                            password,
                            user.getSalt(),
                            user.getPasswordHash())) {

                return user;
            }
        }

        return null;
    }

    public List<User> getAllUsers(User currentUser)
            throws IOException {

        requireAdmin(currentUser);

        return repository.loadUsers();
    }

    public void requireAdmin(User currentUser) {

        if (currentUser == null ||
                currentUser.getRole() != Role.ADMIN) {

            throw new SecurityException(
                    "Access denied! Administrator permission required.");
        }
    }

    private void validateUsername(String username) {

        if (username == null ||
                !username.matches("[A-Za-z0-9_]{3,20}")) {

            throw new IllegalArgumentException(
                    "Username must contain 3-20 letters, numbers or underscores.");
        }
    }

    private void validateNewPassword(String password) {

        if (!PasswordUtil.validatePassword(password)) {

            throw new IllegalArgumentException(
                    "Password must have at least 8 characters, " +
                            "one number and one special character.");
        }
    }

    private void checkDuplicate(
            String username, List<User> users) {

        for (User user : users) {

            if (user.getUsername().equalsIgnoreCase(username)) {

                throw new IllegalArgumentException(
                        "Username already exists.");
            }
        }
    }
}