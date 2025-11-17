package persistence.dao;

import domain.User;
import persistence.interfaces.IUserDAO;

public class UserDAO extends GenericDAO<User, Integer> implements IUserDAO {
    public User findByUsername(String username) {
        return getSession().createQuery("FROM User u WHERE u.username = :username", User.class)
                .setParameter("username", username)
                .uniqueResult();
    }
}
