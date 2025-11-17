package persistence.dao.dummy;

import java.io.Serializable;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;

import persistence.interfaces.IGenericDAO;

public abstract class DummyGenericDAO<T, ID extends Serializable> implements IGenericDAO<T, ID> {
    protected final Map<ID, T> entities = new HashMap<>();
    private final Function<T, ID> getId;

    protected DummyGenericDAO(Function<T, ID> getId) {
        this.getId = getId;
    }

    @Override
    public T persist(T entity) {
        entities.put(getId.apply(entity), entity);
        return entity;
    }

    @Override
    public void remove(T entity) {
        entities.remove(getId.apply(entity));
    }

    @Override
    public void merge(T entity) {
        persist(entity);
    }

    @Override
    public T findById(ID id) {
        return entities.get(id);
    }

    @Override
    public Set<T> findAll() {
        return new HashSet<>(entities.values());
    }
}
