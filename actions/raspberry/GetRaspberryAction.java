package actions.raspberry;

import domain.facade.EducationFacade;
import dto.RaspberryDto;
import org.apache.struts2.ActionSupport;
import org.apache.struts2.inject.Inject;
import service.RaspberryService;
import service.UserService;

import java.util.Set;

public class GetRaspberryAction extends ActionSupport  {
    private RaspberryService raspberryService;
    private EducationFacade educationFacade;
    private Set<RaspberryDto> raspberries;

    public String index() {
        raspberries = raspberryService.getRaspberryList(educationFacade.getCurrentEducation().getId());
        return SUCCESS;
    }

    public Set<RaspberryDto> getRaspberries() {
        return raspberries;
    }

    public void setRaspberries(Set<RaspberryDto> raspberries) {
        this.raspberries = raspberries;
    }

    @Inject
    public void setRaspberryService(RaspberryService raspberryService) {
        this.raspberryService = raspberryService;
    }

    @Inject
    public void setEducationFacade(EducationFacade educationFacade) {
        this.educationFacade = educationFacade;
    }
}
