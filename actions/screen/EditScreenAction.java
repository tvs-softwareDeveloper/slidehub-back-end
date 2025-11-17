package actions.screen;

import domain.Slide;
import org.apache.struts2.ActionSupport;
import org.apache.struts2.inject.Inject;
import service.ScreenService;
import domain.Screen;

import java.util.Set;

public class EditScreenAction extends ActionSupport {
    private Screen screen;
    private Set<Slide> slides;
    private ScreenService screenService;


    public String edit() {
        try {
            screenService.editScreen(screen, slides);
            return SUCCESS;
        } catch (Exception e) {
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
}
