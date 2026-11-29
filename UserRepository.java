package repository;

import model.Role;
import model.User;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Base64;
import java.util.List;

public class UserRepository {

    private final String filePath;

    public UserRepository(String filePath) {
        this.filePath = filePath;
    }

    private String encode(String value) {
        return Base64.getEncoder().encodeToString(
                value.getBytes(StandardCharsets.UTF_8));
    }

    private String decode(String value) {
        return new String(
                Base64.getDecoder().decode(value),
                StandardCharsets.UTF_8);
    }

    public List<User> loadUsers() throws IOException {

        List<User> users = new ArrayList<>();

        File file = new File(filePath);

        if (!file.exists()) {
            return users;
        }

        try (BufferedReader reader = new BufferedReader(
                new FileReader(file, StandardCharsets.UTF_8))) {

            String line;
            boolean firstLine = true;

            while ((line = reader.readLine()) != null) {

                if (firstLine) {
                    firstLine = false;
                    continue;
                }

                if (line.trim().isEmpty()) {
                    continue;
                }

                String[] data = line.split(",", -1);

                if (data.length != 4) {
                    throw new IOException("Invalid user record.");
                }

                try {
                    String username = decode(data[0]);
                    String salt = decode(data[1]);
                    String hash = decode(data[2]);
                    Role role = Role.valueOf(data[3]);

                    users.add(new User(
                            username, salt, hash, role));

                } catch (IllegalArgumentException e) {
                    throw new IOException(
                            "Invalid user data in CSV.", e);
                }
            }
        }

        return users;
    }

    public void saveUsers(List<User> users) throws IOException {

        File file = new File(filePath);

        File parent = file.getParentFile();

        if (parent != null && !parent.exists()) {
            parent.mkdirs();
        }

        try (BufferedWriter writer = new BufferedWriter(
                new FileWriter(file, StandardCharsets.UTF_8))) {

            writer.write("username,salt,passwordHash,role");
            writer.newLine();

            for (User user : users) {

                writer.write(
                        encode(user.getUsername()) + "," +
                                encode(user.getSalt()) + "," +
                                encode(user.getPasswordHash()) + "," +
                                user.getRole().name());

                writer.newLine();
            }
        }
    }
}