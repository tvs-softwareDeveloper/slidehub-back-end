package persistence.dao.dummy;

import domain.Screen;
import persistence.interfaces.IScreenDAO;

public class DummyScreenDAO extends DummyGenericDAO<Screen, Integer> implements IScreenDAO {
    public DummyScreenDAO() {
        super(Screen::getId);
    }
}
