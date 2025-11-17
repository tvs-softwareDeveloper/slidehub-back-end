package persistence.dao.dummy;

import domain.Vacation;
import persistence.interfaces.IVacationDAO;

public class DummyVacationDAO extends DummyGenericDAO<Vacation, Integer> implements IVacationDAO {
    public DummyVacationDAO() {
        super(Vacation::getId);
    }
}
