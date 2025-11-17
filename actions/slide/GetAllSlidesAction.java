package actions.slide;

import domain.facade.EducationFacade;
import dto.slide.SlideDto;
import org.apache.struts2.ActionSupport;
import org.apache.struts2.inject.Inject;
import service.SlideService;

import java.util.Set;

public class GetAllSlidesAction extends ActionSupport {
    private EducationFacade educationFacade;
    private SlideService slideService;
    private Set<SlideDto> slides;

    public String index() {
        try {
            slides = slideService.getAllSlides(educationFacade.getCurrentEducation().getId());
            return SUCCESS;
        } catch(Exception e) {
            System.out.println(e.getMessage());
            return ERROR;
        }
    }

    public Set<SlideDto> getSlides() {
        return slides;
    }

    public void setSlides(Set<SlideDto> slides) {
        this.slides = slides;
    }

    @Inject
    public void setEducationFacade(EducationFacade educationFacade) {
        this.educationFacade = educationFacade;
    }

    @Inject
    public void setSlideService(SlideService slideService) {
        this.slideService = slideService;
    }
}
