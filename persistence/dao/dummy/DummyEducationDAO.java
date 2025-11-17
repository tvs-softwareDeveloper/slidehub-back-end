package persistence.dao.dummy;

import domain.Education;
import persistence.interfaces.IEducationDAO;

public class DummyEducationDAO extends DummyGenericDAO<Education, Integer> implements IEducationDAO {
    public DummyEducationDAO() {
        super(Education::getId);
    }
}
