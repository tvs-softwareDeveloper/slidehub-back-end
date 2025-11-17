package persistence.dao;

import domain.Raspberry;
import jakarta.persistence.TypedQuery;
import persistence.interfaces.IRaspberryDAO;
import java.util.List;

public class RaspberryDAO extends GenericDAO<Raspberry, Integer> implements IRaspberryDAO {

    @Override
    public Raspberry findBySerialID(String id) {
        String select = "SELECT u FROM Raspberry u WHERE u.serialId=:id";
        TypedQuery<Raspberry> query = this.getSession().createQuery(select);
        query.setParameter("id", id);
        List<Raspberry> u = query.getResultList();
        return u.isEmpty() ? null : u.getFirst();
    }

    @Override
    public Raspberry findByConnectionCode(String connectionCode) {
        String select = "SELECT u FROM Raspberry u WHERE u.connectionCode = :connectionCode";
        TypedQuery<Raspberry> query = this.getSession().createQuery(select, Raspberry.class);
        query.setParameter("connectionCode", connectionCode);
        List<Raspberry> u = query.getResultList();
        return u.isEmpty() ? null : u.getFirst();
    }
}
