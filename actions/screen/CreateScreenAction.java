package actions.screen;

import domain.Screen;
import domain.Slide;
import domain.facade.EducationFacade;
import org.apache.struts2.inject.Inject;
import org.apache.struts2.ActionSupport;
import service.ScreenService;
import service.UserService;

import java.util.Set;

public class CreateScreenAction extends ActionSupport {
    private EducationFacade educationFacade;
    private ScreenService screenService;
    private Screen screen;
    private Set<Slide> slides;

    public String create() {
        try {
            screenService.createScreen(screen, educationFacade.getCurrentEducation().getId(), slides);
            return SUCCESS;
        } catch (Exception error) {
            return ERROR;
        }
    }

    public Screen getScreen() {
        return screen;
    }

    public void setScreen(Screen screen) {
        this.screen = screen;
    }

    public Set<Slide> getSlides() {
        return slides;
    }

    public void setSlides(Set<Slide> slides) {
        this.slides = slides;
    }

    public ScreenService getScreenService() {
        return screenService;
    }

    @Inject
    public void setScreenService(ScreenService screenService) {
        this.screenService = screenService;
    }

    @Inject
    public void setEducationFacade(EducationFacade educationFacade) {
        this.educationFacade = educationFacade;
    }
}

