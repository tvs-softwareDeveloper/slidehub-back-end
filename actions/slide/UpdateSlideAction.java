package actions.slide;
import coupling.SlideImage;
import domain.Slide;
import org.apache.struts2.ActionSupport;
import org.apache.struts2.inject.Inject;
import service.SlideService;
import java.util.List;

public class UpdateSlideAction extends ActionSupport {
    private Slide slide;
    private List<SlideImage> slideImages;
    private SlideService slideService;

    public String update() {
        slideService.updateSlide(slide, slideImages);
        return SUCCESS;
    };

    public Slide getSlide() {
        return slide;
    }

    public void setSlide(Slide slide) {
        this.slide = slide;
    }

    public SlideService getSlideService() {
        return slideService;
    }

    @Inject
    public void setSlideService(SlideService slideService) {
        this.slideService = slideService;
    }

    public List<SlideImage> getSlideImages() {
        return slideImages;
    }

    public void setSlideImages(List<SlideImage> slideImages) {
        this.slideImages = slideImages;
    }
}