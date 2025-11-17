package persistence.dao.dummy;

import domain.User;
import persistence.interfaces.IUserDAO;

public class DummyUserDAO extends DummyGenericDAO<User, Integer> implements IUserDAO {
    public DummyUserDAO() {
        super(User::getId);
    }

    @Override
    public User findByUsername(String username) {
        for (var user : entities.values()) {
            if (user.getUsername().equals(username)) {
                return user;
            }
        }

        return null;
    }
}
