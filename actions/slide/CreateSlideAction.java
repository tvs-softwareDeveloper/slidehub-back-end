package actions.slide;

import coupling.SlideImage;
import domain.Slide;
import domain.facade.EducationFacade;
import org.apache.struts2.ActionSupport;
import org.apache.struts2.inject.Inject;
import service.SlideService;

import java.util.List;

public class CreateSlideAction extends ActionSupport {
    private EducationFacade educationFacade;
    private SlideService slideService;
    private Slide slide;
    private List<SlideImage> slideImages;

    public String create() {
        slideService.createSlide(slide,slideImages, educationFacade.getCurrentEducation().getId());
        return SUCCESS;
    }

    public Slide getSlide() {
        return slide;
    }

    public void setSlide(Slide slide) {
        this.slide = slide;
    }

    public List<SlideImage> getSlideImages() {
        return slideImages;
    }

    public void setSlideImages(List<SlideImage> slideImages) {
        this.slideImages = slideImages;
    }

    @Inject
    public void setSlideService(SlideService slideService) {
        this.slideService = slideService;
    }

    @Inject
    public void setEducationFacade(EducationFacade educationFacade) {
        this.educationFacade = educationFacade;
    }
}