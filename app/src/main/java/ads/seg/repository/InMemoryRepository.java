package ads.seg.repository;

import ads.seg.User;
import ads.seg.exception.UserAlreadyExistsException;

import java.util.ArrayList;
import java.util.List;

public class InMemoryRepository implements UserRepository {

    private List<User> users = new ArrayList<>();

    @Override
    public void save(User user) {
        for (User u : users) {
            if (u.getUsername().equals(user.getUsername())) {
                throw new UserAlreadyExistsException(user.getUsername());
            }
        }
        users.add(user);
    }

    @Override
    public void update(User user) {
        for (int i = 0; i < users.size(); i++) {
            if (users.get(i).getUsername().equals(user.getUsername())) {
                users.set(i, user);
                return;
            }
        }
    }

    @Override
    public User findByLogin(String login) {
        for (User u : users) {
            if (u.getUsername().equals(login)) {
                return u;
            }
        }
        return null;
    }
}
