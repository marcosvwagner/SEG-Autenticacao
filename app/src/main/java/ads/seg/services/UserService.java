package ads.seg.services;

import ads.seg.User;
import ads.seg.exception.InvalidLoginException;
import ads.seg.exception.InvalidPasswordException;
import ads.seg.exception.UserAlreadyExistsException;
import ads.seg.exception.UserNotFoundException;
import ads.seg.repository.PlainTextMemory;
import ads.seg.repository.UserRepository;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class UserService {
    //TODO usar PasswordHashing
    private UserRepository userRepository;

    private List<User> users;

    public UserService(UserRepository userRepository) {
        this.users = new ArrayList<>();
        this.userRepository = userRepository;
    }

    public boolean register(String login, char[] password){
        for (User u : users){
            if (u.getUsername().equals(login)){
                Arrays.fill(password, '0');
                throw new UserAlreadyExistsException(login);
            }
        }
        User newUser = new User(login,password);
        users.add(newUser);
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

        if (Arrays.equals(u.getPassword(), oldPassword)) {
            u.setPassword(newPassword);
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
        if (Arrays.equals(u.getPassword(), password)) {
            Arrays.fill(password, '0');
            return true;
        } else {
            Arrays.fill(password, '0');
            throw new InvalidLoginException();
        }
    }
}
