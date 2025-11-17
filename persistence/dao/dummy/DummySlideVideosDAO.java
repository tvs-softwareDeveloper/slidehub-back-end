package persistence.dao.dummy;

import coupling.SlideVideos;
import persistence.interfaces.ISlideVideosDAO;

public class DummySlideVideosDAO extends DummyGenericDAO<SlideVideos, Integer> implements ISlideVideosDAO {
    public DummySlideVideosDAO() {
        super(SlideVideos::getId);
    }
}
