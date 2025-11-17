package persistence.dao.dummy;

import domain.Slide;
import persistence.interfaces.ISlideDAO;

public class DummySlideDAO extends DummyGenericDAO<Slide, Integer> implements ISlideDAO {
    public DummySlideDAO() {
        super(Slide::getId);
    }
}
