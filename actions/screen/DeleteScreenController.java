package actions.screen;

import domain.facade.EducationFacade;
import org.apache.struts2.ActionSupport;
import org.apache.struts2.inject.Inject;
import service.ScreenService;

public class DeleteScreenController extends ActionSupport {
    private EducationFacade educationFacade;
    private ScreenService screenService;
    private Integer screenId;

    public String delete() {
        try {
            var screen = screenService.getScreenById(screenId);

            if (!educationFacade.getCurrentEducation().getId().equals(screen.getParentEducation().getId())) {
                return ERROR;
            }

            screenService.deleteScreen(screen);
            return SUCCESS;
        } catch (Exception e) {
            e.printStackTrace();
            return ERROR;
        }
    }

    public void setScreenId(Integer screenId) {
        this.screenId = screenId;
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
