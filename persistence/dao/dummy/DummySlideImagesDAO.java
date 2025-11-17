package persistence.dao.dummy;

import coupling.SlideImage;
import persistence.interfaces.ISlideImagesDAO;

public class DummySlideImagesDAO extends DummyGenericDAO<SlideImage, Integer> implements ISlideImagesDAO {
    public DummySlideImagesDAO() {
        super(SlideImage::getId);
    }
}
