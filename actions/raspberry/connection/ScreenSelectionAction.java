package actions.raspberry.connection;

import domain.facade.EducationFacade;
import dto.screen.ScreenListForRaspberry;
import org.apache.struts2.ActionSupport;
import org.apache.struts2.inject.Inject;
import service.RaspberryService;

import java.util.Set;

public class ScreenSelectionAction extends ActionSupport {
    private EducationFacade educationFacade;
    private RaspberryService raspberryService;
    private Set<ScreenListForRaspberry> rightScreens;

    public String index() {
        try {
            rightScreens = raspberryService.getScreenList(educationFacade.getCurrentEducation().getId());
            return SUCCESS;
        } catch (Exception e) {
            return ERROR;
        }
    }

    @Inject
    public void setRaspberryService(RaspberryService raspberryService) {
        this.raspberryService = raspberryService;
    }

    @Inject
    public void setEducationFacade(EducationFacade educationFacade) {
        this.educationFacade = educationFacade;
    }

    public Set<ScreenListForRaspberry> getRightScreens() {
        return rightScreens;
    }

    public void setRightScreens(Set<ScreenListForRaspberry> rightScreens) {
        this.rightScreens = rightScreens;
    }
}
