package actions.raspberry;

import domain.facade.EducationFacade;
import org.apache.struts2.ActionSupport;
import org.apache.struts2.ServletActionContext;
import org.apache.struts2.inject.Inject;
import service.RaspberryService;

public class AddRaspberryAction extends ActionSupport {
    private EducationFacade educationFacade;
    private RaspberryService raspberryService;

    public String create() {
        try {
            String serialID = ServletActionContext.getRequest().getParameter("serialID");
            String ip = ServletActionContext.getRequest().getParameter("ip");
            String connectionCode = ServletActionContext.getRequest().getParameter("code");
            raspberryService.createAndSavePi(serialID, connectionCode, ip, educationFacade.getCurrentEducation().getId());
            return SUCCESS;
        } catch (Exception e) {
            e.printStackTrace();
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
}
