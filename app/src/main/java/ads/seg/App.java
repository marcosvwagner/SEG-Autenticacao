package ads.seg;

import ads.seg.exception.InvalidLoginException;
import ads.seg.exception.InvalidPasswordException;
import ads.seg.exception.UserAlreadyExistsException;
import ads.seg.exception.UserNotFoundException;
import ads.seg.repository.InMemoryRepository;
import ads.seg.repository.PlainTextMemory;
import ads.seg.repository.UserRepository;
import ads.seg.services.UserService;

import java.util.Scanner;

public class App {

    public static void main(String[] args) {

//          Escolha de qual tipo de repositorio

//        UserRepository repository = new InMemoryRepository();
        UserRepository repository = new PlainTextMemory("contas");

        UserService userService = new UserService(repository);
        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n======== MENU ========");
            System.out.println("1 - Register user");
            System.out.println("2 - Update password");
            System.out.println("3 - Authenticate user");
            System.out.println("4 - Exit");
            System.out.println("========================");
            System.out.print("Choose an option: ");

            String option = sc.nextLine();

            switch (option) {

                case "1":
                    System.out.print("Enter username: ");
                    String registerLogin = sc.nextLine();

                    System.out.print("Enter password: ");
                    char[] registerPassword = sc.nextLine().toCharArray();

                    try {
                        userService.register(registerLogin, registerPassword);
                        System.out.println("User successfully registered!");
                    } catch (UserAlreadyExistsException e) {
                        System.out.println("Error: user already exists.");
                    }
                    break;

                case "2":
                    System.out.print("Username: ");
                    String updateLogin = sc.nextLine();

                    System.out.print("Old password: ");
                    char[] oldPassword = sc.nextLine().toCharArray();

                    System.out.print("New password: ");
                    char[] newPassword = sc.nextLine().toCharArray();

                    try {
                        userService.updatePassword(updateLogin, newPassword, oldPassword);
                        System.out.println("Password successfully updated!");
                    } catch (UserNotFoundException e) {
                        System.out.println("Error: user not found.");
                    } catch (InvalidPasswordException e) {
                        System.out.println("Error: incorrect old password.");
                    }
                    break;

                case "3":
                    System.out.print("Username: ");
                    String authLogin = sc.nextLine();

                    System.out.print("Password: ");
                    char[] authPassword = sc.nextLine().toCharArray();

                    try {
                        if (userService.authenticate(authLogin, authPassword)) {
                            System.out.println("Authentication successful!");
                        }
                    } catch (InvalidLoginException e) {
                        System.out.println("Error: invalid username or password.");
                    }
                    break;

                case "4":
                    System.out.println("Exiting...");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid option.");
            }
        }
    }
}
