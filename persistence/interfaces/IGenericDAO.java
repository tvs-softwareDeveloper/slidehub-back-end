package persistence.interfaces;

import java.io.Serializable;
import java.util.*;

public interface IGenericDAO<T, ID extends Serializable> {

    T persist(T entity);
    void merge(T entity);
    void remove(T entity);
    T findById(ID id);
    Set<T> findAll();

}
