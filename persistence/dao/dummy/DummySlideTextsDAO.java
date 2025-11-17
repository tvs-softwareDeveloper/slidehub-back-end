package persistence.dao.dummy;

import coupling.SlideTexts;
import persistence.interfaces.ISlideTextsDAO;

public class DummySlideTextsDAO extends DummyGenericDAO<SlideTexts, Integer> implements ISlideTextsDAO {
    public DummySlideTextsDAO() {
        super(SlideTexts::getId);
    }
}
