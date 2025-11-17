package actions.breaktime;

import domain.BreakTime;
import domain.facade.EducationFacade;
import dto.BreakTimeDTO;
import org.apache.struts2.ActionSupport;
import org.apache.struts2.inject.Inject;
import service.BreakTimeService;

import java.time.LocalTime;

public class CreateBreakTimeAction extends ActionSupport {
    private EducationFacade educationFacade;
    private BreakTimeDTO dto;
    private BreakTimeService service;

    public String create(){
        try {
            BreakTime timeObj = new BreakTime();

            timeObj.setStartsAt(LocalTime.parse(dto.getStartsAt()));
            timeObj.setEndsAt(LocalTime.parse(dto.getEndsAt()));
            timeObj.setParentEducation(educationFacade.getCurrentEducation());
            service.createBreakTime(timeObj);

            return SUCCESS;
        } catch (Exception e){
            e.printStackTrace();
            return ERROR;
        }
    }

    public BreakTimeDTO getDto() {
        return dto;
    }

    public void setDto(BreakTimeDTO dto) {
        this.dto = dto;
    }

    @Inject
    public void setService(BreakTimeService service) {
        this.service = service;
    }

    @Inject
    public void setEducationFacade(EducationFacade educationFacade){
        this.educationFacade = educationFacade;
    }
}
