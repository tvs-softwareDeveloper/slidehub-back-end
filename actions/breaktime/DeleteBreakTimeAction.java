package actions.breaktime;

import org.apache.struts2.ActionSupport;
import org.apache.struts2.inject.Inject;
import service.BreakTimeService;

public class DeleteBreakTimeAction extends ActionSupport {
    private Integer breakTimeId;
    private BreakTimeService service;

    public String delete(){
        try {
            service.deleteBreakTime(breakTimeId);
        } catch(Exception e) {
            e.printStackTrace();
            return ERROR;
        }

        return SUCCESS;
    }

    public Integer getBreakTimeId() {
        return breakTimeId;
    }

    public void setBreakTimeId(Integer breakTimeId) {
        this.breakTimeId = breakTimeId;
    }

    @Inject
    public void setService(BreakTimeService service) {
        this.service = service;
    }
}
