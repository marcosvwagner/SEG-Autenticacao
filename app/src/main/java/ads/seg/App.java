package ads.seg;

import ads.seg.exception.InvalidLoginException;
import ads.seg.exception.InvalidPasswordException;
import ads.seg.exception.UserAlreadyExistsException;
import ads.seg.exception.UserNotFoundException;
import ads.seg.repository.InMemoryRepository;
import ads.seg.repository.PlainTextMemory;
import ads.seg.repository.UserRepository;
import ads.seg.services.UserService;
import ads.seg.util.BCryptHasher;
import ads.seg.util.MessageDigestHasher;
import ads.seg.util.PBKDF2Hasher;
import ads.seg.util.PasswordHasher;

import java.security.SecureRandom;
import java.util.Random;
import java.util.Scanner;

public class App {

    public static void main(String[] args) {

//          Escolha de qual tipo de repositorio

//        UserRepository repository = new InMemoryRepository();
        UserRepository repository = new PlainTextMemory("contas");

        PasswordHasher passwordHasher;

        Scanner sc = new Scanner(System.in);

        //Salt fixo por enquanto
        String salt = "salt";

        System.out.println("=== Choose the hash algorithm ===");
        System.out.println("1 - BCrypt - Standard");
        System.out.println("2 - PBKDF2");
        System.out.println("3 - SHA-256");
        System.out.print("Hash: ");



        String option = sc.nextLine();

        switch(option){
            case "2":
                passwordHasher = new PBKDF2Hasher(salt.getBytes());
            case "3":
                passwordHasher = new MessageDigestHasher(salt.getBytes());
            default:
                passwordHasher = new BCryptHasher();
        }

        UserService userService = new UserService(repository, passwordHasher);


        while (true) {

            System.out.println("\n======== MENU ========");
            System.out.println("1 - Register user");
            System.out.println("2 - Update password");
            System.out.println("3 - Authenticate user");
            System.out.println("4 - Exit");
            System.out.println("========================");
            System.out.print("Choose an option: ");

            option = sc.nextLine();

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
