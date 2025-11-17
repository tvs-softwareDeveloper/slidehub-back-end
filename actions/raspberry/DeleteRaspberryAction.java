package actions.raspberry;

import com.jcraft.jsch.JSchException;
import org.apache.struts2.ActionSupport;
import org.apache.struts2.action.SessionAware;
import org.apache.struts2.inject.Inject;
import service.RaspberryService;

import java.util.Map;

public class DeleteRaspberryAction extends ActionSupport implements SessionAware {

    private RaspberryService raspberryService;
    private Integer id;

    public String delete() throws JSchException {
        raspberryService.deleteRaspberry(id);
        return SUCCESS;
    }

    public RaspberryService getRaspberryService() {
        return raspberryService;
    }
    @Inject
    public void setRaspberryService(RaspberryService raspberryService) {
        this.raspberryService = raspberryService;
    }
    @Override
    public void withSession(Map<String, Object> map) {
    }
    public Integer getId() {
        return id;
    }
    public void setId(Integer id) {
        this.id = id;
    }
}
