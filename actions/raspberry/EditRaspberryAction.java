package actions.raspberry;

import org.apache.struts2.ActionSupport;
import org.apache.struts2.action.SessionAware;
import org.apache.struts2.inject.Inject;
import service.RaspberryService;
import java.util.Map;

public class EditRaspberryAction extends ActionSupport implements SessionAware {

    private RaspberryService raspberryService;
    private Integer id;
    private String raspberryName;

    public String edit() {
        raspberryService.editRaspberry(id,raspberryName);
        return SUCCESS;
    }

    public RaspberryService getRaspberryService() {
        return raspberryService;
    }
    @Inject
    public void setRaspberryService(RaspberryService raspberryService) {
        this.raspberryService = raspberryService;
    }
    public Integer getId() {
        return id;
    }
    public void setId(Integer id) {
        this.id = id;
    }
    public String getRaspberryName() {
        return raspberryName;
    }
    public void setRaspberryName(String raspberryName) {
        this.raspberryName = raspberryName;
    }
    @Override
    public void withSession(Map<String, Object> map) {
    }
}
