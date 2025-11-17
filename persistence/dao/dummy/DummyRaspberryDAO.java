package persistence.dao.dummy;

import domain.Raspberry;
import persistence.interfaces.IRaspberryDAO;

public class DummyRaspberryDAO extends DummyGenericDAO<Raspberry, Integer> implements IRaspberryDAO {
    public DummyRaspberryDAO() {
        super(Raspberry::getId);
    }

    @Override
    public Raspberry findBySerialID(String id) {
        for (var raspberry : entities.values()) {
            if (raspberry.getSerialId().equals(id)) {
                return raspberry;
            }
        }

        return null;
    }

    @Override
    public Raspberry findByConnectionCode(String connectionCode) {
        for (var raspberry : entities.values()) {
            if (raspberry.getConnectionCode().equals(connectionCode)) {
                return raspberry;
            }
        }

        return null;
    }
}
