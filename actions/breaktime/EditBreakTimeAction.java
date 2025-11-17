package actions.breaktime;

import domain.BreakTime;
import domain.Education;
import dto.BreakTimeDTO;
import org.apache.struts2.ActionSupport;
import org.apache.struts2.inject.Inject;
import persistence.factories.DAOFactory;
import service.BreakTimeService;

import java.time.LocalTime;

public class EditBreakTimeAction extends ActionSupport {
    private BreakTimeDTO newBreakTimeDto;
    private BreakTimeService service;

    public String edit() {
        try{
            BreakTime newBreakTime = new BreakTime();
            Integer breakTimeId = newBreakTimeDto.getId();

            newBreakTime.setId(breakTimeId);
            newBreakTime.setStartsAt(LocalTime.parse(newBreakTimeDto.getStartsAt()));
            newBreakTime.setEndsAt(LocalTime.parse(newBreakTimeDto.getEndsAt()));

            Education edu = DAOFactory.getFactory().getEducationDAO().findById(newBreakTimeDto.getParentEducationId());
            newBreakTime.setParentEducation(edu);

            service.editBreakTime(breakTimeId, newBreakTime);
            return SUCCESS;
        } catch (Exception e){
            e.printStackTrace();
            return ERROR;
        }
    }

    public BreakTimeDTO getNewBreakTimeDto() {
        return newBreakTimeDto;
    }

    public void setNewBreakTimeDto(BreakTimeDTO newBreakTimeDto) {
        this.newBreakTimeDto = newBreakTimeDto;
    }

    @Inject
    public void setService(BreakTimeService service) {
        this.service = service;
    }
}
