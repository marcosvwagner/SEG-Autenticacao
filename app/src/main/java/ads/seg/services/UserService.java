package ads.seg.services;

import ads.seg.User;
import ads.seg.exception.InvalidLoginException;
import ads.seg.exception.InvalidPasswordException;
import ads.seg.exception.UserAlreadyExistsException;
import ads.seg.exception.UserNotFoundException;
import ads.seg.repository.PlainTextMemory;
import ads.seg.repository.UserRepository;
import ads.seg.util.PasswordHasher;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class UserService {
    //TODO usar PasswordHashing
    private UserRepository userRepository;
    private PasswordHasher passwordHasher;


    public UserService(UserRepository userRepository, PasswordHasher passwordHasher) {
        this.userRepository = userRepository;
        this.passwordHasher = passwordHasher;
    }

    public boolean register(String login, char[] password){
        if (userRepository.findByLogin(login) != null){
            Arrays.fill(password, '0');
            throw new UserAlreadyExistsException(login);
        }


        User newUser = new User(login,passwordHasher.hash(password));
        userRepository.save(newUser);
        Arrays.fill(password, '0');
        return true;
    }

    public boolean updatePassword(String login, char[] newPassword, char[] oldPassword){
        User u = userRepository.findByLogin(login);

        if (u == null) {
            Arrays.fill(newPassword, '0');
            Arrays.fill(oldPassword, '0');
            throw new UserNotFoundException(login);
        }

        if (passwordHasher.verify(oldPassword,u.getPassword())) {
            u.setPassword(passwordHasher.hash(newPassword));
            userRepository.update(u);
            Arrays.fill(newPassword, '0');
            Arrays.fill(oldPassword, '0');
            return true;
        }
        Arrays.fill(newPassword, '0');
        Arrays.fill(oldPassword, '0');
        throw new InvalidPasswordException();
    }

    public boolean authenticate(String login, char[] password){
        User u = userRepository.findByLogin(login);

        if (u == null){
            Arrays.fill(password, '0');
            throw new InvalidLoginException();
        }
        if (passwordHasher.verify(password,u.getPassword())) {
            Arrays.fill(password, '0');
            return true;
        } else {
            Arrays.fill(password, '0');
            throw new InvalidLoginException();
        }
    }
}
