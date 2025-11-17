package actions.breaktime;

import domain.facade.EducationFacade;
import dto.BreakTimeDTO;
import org.apache.struts2.ActionSupport;
import org.apache.struts2.inject.Inject;
import service.BreakTimeService;

import java.util.Set;

public class GetAllBreakTimes extends ActionSupport {
    private EducationFacade educationFacade;
    private BreakTimeService service;
    private Set<BreakTimeDTO> breaks;

    public String index(){
        try {
            breaks = service.getAllBreakTimes(educationFacade.getCurrentEducation().getId());
            return SUCCESS;
        } catch (Exception e){
            e.printStackTrace();
            return ERROR;
        }
    }

    public Set<BreakTimeDTO> getBreaks() {
        return breaks;
    }

    public void setBreaks(Set<BreakTimeDTO> breaks) {
        this.breaks = breaks;
    }

    @Inject
    public void setService (BreakTimeService service){
        this.service = service;
    }

    @Inject
    public void setFacade(EducationFacade educationFacade) {
        this.educationFacade = educationFacade;
    }
}
