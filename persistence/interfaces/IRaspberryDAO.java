package persistence.interfaces;

import domain.Raspberry;

public interface IRaspberryDAO extends IGenericDAO<Raspberry, Integer>{
    Raspberry findBySerialID(String id);
    Raspberry findByConnectionCode(String connectionCode);
}
