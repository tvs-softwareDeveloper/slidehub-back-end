package persistence.dao;

import java.io.Serializable;
import java.lang.reflect.ParameterizedType;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import jakarta.persistence.PersistenceException;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;
import org.hibernate.Session;
import org.hibernate.exception.ConstraintViolationException;
import persistence.interfaces.IGenericDAO;


public abstract class GenericDAO<T, ID extends Serializable> implements IGenericDAO<T, ID> {

    private Class<T> persistentClass;
    private Session session;

    @SuppressWarnings("unchecked")
    public GenericDAO() {
        this.persistentClass = (Class<T>) ((ParameterizedType) getClass().getGenericSuperclass())
                .getActualTypeArguments()[0];
    }

    public void setSession(Session s) {
        this.session = s;
    }

    protected Session getSession() {
        if (session == null) {
            throw new IllegalStateException("Session has not been set on DAO before usage");
        }
        return session;
    }

    public Class<T> getPersistentClass() {
        return persistentClass;
    }

    @Override
    public T persist(T entity) {
        try {
            getSession().persist(entity);
            // TODO Do not catch at high level. Catch specific exception
        } catch (PersistenceException e) {
            entity = null;

            if (getSession().getTransaction() != null) {
                getSession().getTransaction().rollback();

            }
            if (e.getCause() instanceof ConstraintViolationException) {
                ConstraintViolationException cve = (ConstraintViolationException) e.getCause();
                System.out.println(cve.getSQLException().getSQLState());
                throw (ConstraintViolationException) e.getCause();

            }

        }
        getSession().persist(entity);
        return entity;
    }



    @Override
    public void remove(T entity) {
        session.remove(entity);
    }

    @Override
    public void merge(T entity) {
        getSession().merge(entity);
    }

    @Override
    public T findById(ID id) {
        return getSession().find(getPersistentClass(), id);
    }

    @Override
    public Set<T> findAll() {
        CriteriaBuilder builder = getSession().getCriteriaBuilder();

        CriteriaQuery<T> criteria = builder.createQuery(getPersistentClass());
        Root<T> root = criteria.from(getPersistentClass());
        criteria.select(root);

        List<T> list = getSession().createQuery(criteria).getResultList();

        Set<T> set = new HashSet<T>();
        set.addAll(list);

        return set;
    }

    public void flush() {
        getSession().flush();
    }

    public void clear() {
        getSession().clear();
    }
}
