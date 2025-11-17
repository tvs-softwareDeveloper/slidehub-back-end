package persistence.dao.dummy;

import domain.BreakTime;
import persistence.interfaces.IBreakTimeDAO;

public class DummyBreakTimeDAO extends DummyGenericDAO<BreakTime, Integer> implements IBreakTimeDAO {
    public DummyBreakTimeDAO() {
        super(BreakTime::getId);
    }
}
