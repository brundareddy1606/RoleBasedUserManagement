
package ui;

import model.Role;
import model.User;
import service.AuthService;

import java.io.IOException;
import java.util.List;
import java.util.Scanner;

public class AuthUI {

    private AuthService service;
    private Scanner scanner;

    public AuthUI(AuthService service) {
        this.service = service;
        this.scanner = new Scanner(System.in);
    }

    public void start() {

        boolean running = true;

        while (running) {

            System.out.println("\n================================");
            System.out.println(" ROLE-BASED USER MANAGEMENT");
            System.out.println("================================");
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");

            String choice = scanner.nextLine();

            try {

                switch (choice) {

                    case "1":
                        register();
                        break;

                    case "2":
                        login();
                        break;

                    case "3":
                        running = false;
                        System.out.println("Application closed.");
                        break;

                    default:
                        System.out.println("Invalid choice.");
                }

            } catch (IOException | IllegalArgumentException | SecurityException e) {

                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private void register() throws IOException {

        System.out.println("\n---------- REGISTRATION ----------");

        System.out.print("Enter username: ");
        String username = scanner.nextLine();

        System.out.print("Enter password: ");
        String password = scanner.nextLine();

        User user = service.registerUser(username, password);

        System.out.println("Registration successful!");

        System.out.println("Assigned Role: " + user.getRole());

        if (user.getRole() == Role.ADMIN) {
            System.out.println(
                    "First account created as Administrator.");
        } else {
            System.out.println(
                    "Your account has standard User access.");
        }
    }

    private void login() throws IOException {

        System.out.println("\n---------- LOGIN ----------");

        System.out.print("Enter username: ");
        String username = scanner.nextLine();

        System.out.print("Enter password: ");
        String password = scanner.nextLine();

        User currentUser = service.login(username, password);

        if (currentUser == null) {
            System.out.println(
                    "Invalid username or password.");
            return;
        }

        System.out.println("\nLogin successful!");

        System.out.println("Welcome, "
                + currentUser.getUsername());

        System.out.println("Role: "
                + currentUser.getRole());

        if (currentUser.getRole() == Role.ADMIN) {
            adminDashboard(currentUser);
        } else {
            userDashboard(currentUser);
        }
    }

    private void adminDashboard(User currentUser)
            throws IOException {

        boolean loggedIn = true;

        while (loggedIn) {

            System.out.println("\n======= ADMIN DASHBOARD =======");
            System.out.println("1. View All Users");
            System.out.println("2. Create User Account");
            System.out.println("3. Logout");

            System.out.print("Enter your choice: ");

            String choice = scanner.nextLine();

            switch (choice) {

                case "1":

                    service.requireAdmin(currentUser);

                    List<User> users = service.getAllUsers(currentUser);

                    System.out.println("\nRegistered Users:");

                    for (User user : users) {

                        System.out.println(
                                "Username: " + user.getUsername() +
                                        " | Role: " + user.getRole());
                    }

                    break;

                case "2":

                    System.out.print("New username: ");
                    String username = scanner.nextLine();

                    System.out.print("New password: ");
                    String password = scanner.nextLine();

                    System.out.print("Role (ADMIN/USER): ");
                    String roleInput = scanner.nextLine();

                    Role role = Role.valueOf(
                            roleInput.trim().toUpperCase());

                    service.createUserByAdmin(
                            username, password, role, currentUser);

                    System.out.println("User account created successfully!");

                    break;

                case "3":
                    loggedIn = false;
                    System.out.println("Admin logged out.");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    private void userDashboard(User currentUser) {

        boolean loggedIn = true;

        while (loggedIn) {

            System.out.println("\n======= USER DASHBOARD =======");
            System.out.println("1. View My Profile");
            System.out.println("2. Logout");

            System.out.print("Enter your choice: ");

            String choice = scanner.nextLine();

            switch (choice) {

                case "1":
                    System.out.println("\nUsername: "
                            + currentUser.getUsername());

                    System.out.println("Role: "
                            + currentUser.getRole());

                    break;

                case "2":
                    loggedIn = false;
                    System.out.println("User logged out.");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}