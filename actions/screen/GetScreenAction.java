package actions.screen;
import domain.facade.EducationFacade;
import dto.screen.ScreenDto;
import org.apache.struts2.ActionSupport;
import org.apache.struts2.inject.Inject;
import service.ScreenService;
import service.UserService;

import java.util.Set;

public class GetScreenAction extends ActionSupport {
    private EducationFacade educationFacade;
    private ScreenService screenService;
    private Set<ScreenDto> screens;

    public String index() {
        try {
            screens = screenService.getAllScreens(educationFacade.getCurrentEducation().getId());
            return SUCCESS;
        } catch (Exception e) {
            return ERROR;
        }
    }

    public Set<ScreenDto> getScreens() {
        return screens;
    }

    public void setScreens(Set<ScreenDto> screens) {
        this.screens = screens;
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
