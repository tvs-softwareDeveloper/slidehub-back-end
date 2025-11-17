package actions.slide;
import domain.Slide;
import org.apache.struts2.ActionSupport;
import org.apache.struts2.inject.Inject;
import service.SlideService;
public class DeleteSlideAction extends ActionSupport {

    private Slide slide;
    private SlideService slideService;

    public String delete() {
        try {
            slideService.deleteSlide(slide);
            return SUCCESS;
        } catch (Exception e) {
            System.out.println(e.getMessage());
            return ERROR;
        }
    }

    public SlideService getSlideService() {
        return slideService;
    }

    @Inject
    public void setSlideService(SlideService slideService) {
        this.slideService = slideService;
    }

    public Slide getSlide() {
        return slide;
    }

    public void setSlide(Slide slide) {
        this.slide = slide;
    }
}