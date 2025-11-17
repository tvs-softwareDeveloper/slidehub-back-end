package actions.raspberry.connection;
import com.jcraft.jsch.JSchException;
import org.apache.struts2.ActionSupport;
import org.apache.struts2.inject.Inject;
import service.RaspberryService;
public class LinkScreenToPiAction extends ActionSupport {
    private RaspberryService raspberryService;
    private Integer raspberryId;
    private Integer screenId;
    public String edit() throws JSchException {
        raspberryService.linkScreenToPi(raspberryId,screenId);
        return SUCCESS;
    }
    public RaspberryService getRaspberryService() {
        return raspberryService;
    }
    @Inject
    public void setRaspberryService(RaspberryService raspberryService) {
        this.raspberryService = raspberryService;
    }
    public Integer getRaspberryId() {
        return raspberryId;
    }
    public void setRaspberryId(Integer raspberryId) {
        this.raspberryId = raspberryId;
    }
    public Integer getScreenId() {
        return screenId;
    }
    public void setScreenId(Integer screenId) {
        this.screenId = screenId;
    }
}