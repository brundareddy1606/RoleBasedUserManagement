import repository.UserRepository;
import service.AuthService;
import ui.AuthUI;

public class Main {

    public static void main(String[] args) {

        try {

            UserRepository repository = new UserRepository("data/users.csv");

            AuthService service = new AuthService(repository);

            AuthUI ui = new AuthUI(service);

            ui.start();

        } catch (Exception e) {

            System.out.println(
                    "Application Error: " + e.getMessage());
        }
    }
}